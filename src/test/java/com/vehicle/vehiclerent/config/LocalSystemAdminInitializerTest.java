package com.vehicle.vehiclerent.config;

import com.vehicle.vehiclerent.entity.Role;
import com.vehicle.vehiclerent.entity.User;
import com.vehicle.vehiclerent.repository.RoleRepository;
import com.vehicle.vehiclerent.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class LocalSystemAdminInitializerTest {
    @Test
    void createsOnlyMissingSystemAdminAndPersistsEncodedPassword() {
        UserRepository users = mock(UserRepository.class);
        RoleRepository roles = mock(RoleRepository.class);
        PasswordEncoder encoder = mock(PasswordEncoder.class);
        Role role = new Role(); role.setName("SYSTEM_ADMIN");
        when(users.existsByRole_Name("SYSTEM_ADMIN")).thenReturn(false);
        when(users.existsByEmailIgnoreCase("admin@vehiclerent.com")).thenReturn(false);
        when(roles.findByName("SYSTEM_ADMIN")).thenReturn(Optional.of(role));
        when(encoder.encode("Admin@12345")).thenReturn("bcrypt-hash");
        when(users.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        new LocalSystemAdminInitializer().initialize(users, roles, encoder,
                "admin@vehiclerent.com", "Admin@12345");

        var captor = org.mockito.ArgumentCaptor.forClass(User.class);
        verify(users).save(captor.capture());
        assertEquals("bcrypt-hash", captor.getValue().getPasswordHash());
        assertNull(captor.getValue().getCompany());
        assertEquals("SYSTEM_ADMIN", captor.getValue().getRole().getName());
        verify(encoder).encode("Admin@12345");
        assertTrue(LocalSystemAdminInitializer.class.isAnnotationPresent(Configuration.class));
        assertEquals("local", LocalSystemAdminInitializer.class.getAnnotation(Profile.class).value()[0]);
    }

    @Test
    void skipsBootstrapWhenSystemAdminAlreadyExists() {
        UserRepository users = mock(UserRepository.class);
        RoleRepository roles = mock(RoleRepository.class);
        PasswordEncoder encoder = mock(PasswordEncoder.class);
        when(users.existsByRole_Name("SYSTEM_ADMIN")).thenReturn(true);

        new LocalSystemAdminInitializer().initialize(users, roles, encoder,
                "admin@vehiclerent.com", "Admin@12345");

        verify(users, never()).save(any());
        verifyNoInteractions(roles, encoder);
    }
}
