package com.vehicle.vehiclerent.repository;
import com.vehicle.vehiclerent.entity.Booking; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.data.jpa.repository.Query; import org.springframework.data.repository.query.Param; import java.util.*;
import com.vehicle.vehiclerent.enums.BookingStatus;
public interface BookingRepository extends JpaRepository<Booking,Long> {
    @Query("select b from Booking b where b.company.id=:companyId order by b.createdAt desc") List<Booking> listCompany(@Param("companyId") Long companyId);
    @Query("select b from Booking b where b.id=:id and b.company.id=:companyId") Optional<Booking> findTenantBooking(@Param("id") Long id,@Param("companyId") Long companyId);
    @Query("select b from Booking b where b.employee.id=:userId and b.company.id=:companyId order by b.createdAt desc") List<Booking> listEmployee(@Param("userId") Long userId,@Param("companyId") Long companyId);
    long countByCompany_Id(Long companyId);
    long countByCompany_IdAndStatus(Long companyId,BookingStatus status);
    long countByStatus(BookingStatus status);
}
