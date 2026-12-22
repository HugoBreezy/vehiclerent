package com.vehicle.vehiclerent;

import com.vehicle.vehiclerent.entity.*;
import com.vehicle.vehiclerent.enums.*;
import com.vehicle.vehiclerent.repository.*;
import com.vehicle.vehiclerent.security.JwtService;
import com.vehicle.vehiclerent.security.TokenRevocationService;
import com.vehicle.vehiclerent.service.*;
import com.vehicle.vehiclerent.dto.Requests;
import com.vehicle.vehiclerent.exception.BadRequestException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VehiclerentApplicationTests {
    @Mock VehicleAllocationRepository allocations;
    @Mock BookingRepository bookings;
    @Mock VehicleRepository vehicles;
    @Mock DriverRepository drivers;
    @Mock CompanyRepository companies;
    @Mock TripRepository trips;
    @Mock CurrentUserService current;
    @Mock AuditLogService audit;
    @Mock NotificationService notifications;

    @InjectMocks VehicleAllocationService allocationService;

    @Test
    void jwtIsSignedAndValidOnlyForItsUser() {
        JwtService jwt = new JwtService("01234567890123456789012345678901", 60_000);
        UserDetails user = org.springframework.security.core.userdetails.User.withUsername("driver@example.test")
                .password("unused").authorities("ROLE_DRIVER").build();
        String token = jwt.generate(user, 12L, 7L, "DRIVER");
        assertTrue(jwt.valid(token, user));
        assertFalse(jwt.valid(token, org.springframework.security.core.userdetails.User.withUsername("other@example.test")
                .password("unused").authorities("ROLE_DRIVER").build()));
    }

    @Test
    void logoutRevokesTokenUntilExpiry() {
        JwtService jwt = new JwtService("01234567890123456789012345678901", 60_000);
        UserDetails user = org.springframework.security.core.userdetails.User.withUsername("driver@example.test")
                .password("unused").authorities("ROLE_DRIVER").build();
        String token = jwt.generate(user, 12L, 7L, "DRIVER");
        TokenRevocationService revocations = new TokenRevocationService(jwt);
        assertFalse(revocations.isRevoked(token));
        revocations.revoke(token);
        assertTrue(revocations.isRevoked(token));
    }

    @Test
    void passwordEncoderStoresOnlyBcryptHash() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hash = encoder.encode("correct horse battery staple");
        assertNotEquals("correct horse battery staple", hash);
        assertTrue(encoder.matches("correct horse battery staple", hash));
        assertFalse(encoder.matches("wrong", hash));
    }

    @Test
    void currentUserScopeRejectsFrontendCompanyMismatch() {
        UserRepository userRepository = mock(UserRepository.class);
        Company company = new Company(); company.setId(7L); company.setActive(true);
        Role role = new Role(); role.setName("EMPLOYEE");
        User user = new User(); user.setId(12L); user.setEmail("employee@example.test");
        user.setCompany(company); user.setRole(role); user.setStatus(UserStatus.ACTIVE);
        when(userRepository.findByEmailIgnoreCase("employee@example.test")).thenReturn(Optional.of(user));
        var auth = new org.springframework.security.authentication.UsernamePasswordAuthenticationToken(
                "employee@example.test", "", java.util.List.of());
        org.springframework.security.core.context.SecurityContextHolder.getContext().setAuthentication(auth);
        try {
            CurrentUserService tenant = new CurrentUserService(userRepository);
            assertEquals(7L, tenant.scopedCompanyId(null));
            assertThrows(com.vehicle.vehiclerent.exception.ForbiddenException.class,
                    () -> tenant.scopedCompanyId(8L));
        } finally {
            org.springframework.security.core.context.SecurityContextHolder.clearContext();
        }
    }

    @Test
    void allocationLocksTenantBeforeCheckingAndSaving() {
        arrangeAllocation(false);
        when(allocations.saveAndFlush(any())).thenAnswer(inv -> {
            VehicleAllocation a = inv.getArgument(0); a.setId(91L); return a;
        });
        var result = allocationService.allocate(7L, new Requests.AllocationCreate(21L, 31L, 41L));
        assertEquals(91L, result.id());
        InOrder order = inOrder(companies, bookings, vehicles, drivers, allocations);
        order.verify(companies).lockById(7L);
        order.verify(bookings).findTenantBooking(21L, 7L);
        order.verify(allocations).vehicleOverlaps(eq(7L), eq(31L), any(), any());
        order.verify(allocations).driverOverlaps(eq(7L), eq(41L), any(), any());
        order.verify(allocations).saveAndFlush(any());
        verify(allocations, never()).delete(any());
    }

    @Test
    void allocationRejectsVehicleConflictBeforeWriting() {
        arrangeAllocation(true);
        assertThrows(BadRequestException.class, () -> allocationService.allocate(7L,
                new Requests.AllocationCreate(21L, 31L, 41L)));
        verify(companies).lockById(7L);
        verify(allocations, never()).saveAndFlush(any());
        verify(allocations, never()).delete(any());
    }

    private void arrangeAllocation(boolean vehicleConflict) {
        Company company = new Company(); company.setId(7L);
        Role role = new Role(); role.setName("FLEET_OFFICER");
        User actor = new User(); actor.setId(51L); actor.setCompany(company); actor.setRole(role);
        User employee = new User(); employee.setId(52L); employee.setCompany(company);
        Booking booking = new Booking(); booking.setId(21L); booking.setCompany(company); booking.setEmployee(employee);
        booking.setStatus(BookingStatus.APPROVED); booking.setDepartureDate(LocalDateTime.now().plusDays(2));
        booking.setReturnDate(LocalDateTime.now().plusDays(2).plusHours(3));
        Vehicle vehicle = new Vehicle(); vehicle.setId(31L); vehicle.setCompany(company); vehicle.setStatus(VehicleStatus.AVAILABLE);
        Driver driver = new Driver(); driver.setId(41L); driver.setCompany(company); driver.setStatus(DriverStatus.ACTIVE);
        when(current.user()).thenReturn(actor); when(current.scopedCompanyId(7L)).thenReturn(7L);
        when(companies.lockById(7L)).thenReturn(Optional.of(company));
        when(bookings.findTenantBooking(21L, 7L)).thenReturn(Optional.of(booking));
        when(vehicles.findByIdAndCompany_Id(31L, 7L)).thenReturn(Optional.of(vehicle));
        when(drivers.findByIdAndCompany_Id(41L, 7L)).thenReturn(Optional.of(driver));
        when(allocations.vehicleOverlaps(eq(7L), eq(31L), any(), any())).thenReturn(vehicleConflict);
        lenient().when(allocations.driverOverlaps(eq(7L), eq(41L), any(), any())).thenReturn(false);
    }
}
