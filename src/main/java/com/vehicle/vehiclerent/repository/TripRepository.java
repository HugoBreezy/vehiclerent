package com.vehicle.vehiclerent.repository;
import com.vehicle.vehiclerent.entity.Trip; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.data.jpa.repository.Query; import org.springframework.data.repository.query.Param; import java.util.*;
import com.vehicle.vehiclerent.enums.TripStatus;
public interface TripRepository extends JpaRepository<Trip,Long> {
 @Query("select t from Trip t where t.companyId=:co order by t.id desc") List<Trip> listCompany(@Param("co") Long co);
 @Query("select t from Trip t where t.id=:id and t.companyId=:co") Optional<Trip> findTenant(@Param("id") Long id,@Param("co") Long co);
 Optional<Trip> findByAllocation_Id(Long allocationId);
 long countByCompanyIdAndStatus(Long companyId,TripStatus status);
 long countByStatus(TripStatus status);
}
