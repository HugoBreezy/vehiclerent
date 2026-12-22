package com.vehicle.vehiclerent.repository;
import com.vehicle.vehiclerent.entity.VehicleAllocation; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.data.jpa.repository.Query; import org.springframework.data.repository.query.Param; import java.time.LocalDateTime; import java.util.*;
public interface VehicleAllocationRepository extends JpaRepository<VehicleAllocation,Long> {
 @Override default void delete(VehicleAllocation entity){throw new UnsupportedOperationException("Allocations are history records and must never be deleted");}
 @Override default void deleteById(Long id){throw new UnsupportedOperationException("Allocations are history records and must never be deleted");}
 @Override default void deleteAll(){throw new UnsupportedOperationException("Allocations are history records and must never be deleted");}
 @Override default void deleteAll(Iterable<? extends VehicleAllocation> entities){throw new UnsupportedOperationException("Allocations are history records and must never be deleted");}
 @Override default void deleteAllById(Iterable<? extends Long> ids){throw new UnsupportedOperationException("Allocations are history records and must never be deleted");}
 @Override default void deleteAllInBatch(){throw new UnsupportedOperationException("Allocations are history records and must never be deleted");}
 @Override default void deleteAllInBatch(Iterable<VehicleAllocation> entities){throw new UnsupportedOperationException("Allocations are history records and must never be deleted");}
 @Override default void deleteAllByIdInBatch(Iterable<Long> ids){throw new UnsupportedOperationException("Allocations are history records and must never be deleted");}
 @Query("select a from VehicleAllocation a where a.companyId=:co order by a.allocatedAt desc") List<VehicleAllocation> listCompany(@Param("co") Long companyId);
 @Query("select a from VehicleAllocation a where a.id=:id and a.companyId=:co") Optional<VehicleAllocation> findTenant(@Param("id") Long id,@Param("co") Long companyId);
 @Query("select count(a)>0 from VehicleAllocation a join a.booking b where a.companyId=:co and a.vehicle.id=:vehicle and a.status<>com.vehicle.vehiclerent.enums.AllocationStatus.CANCELLED and b.departureDate < :end and b.returnDate > :start") boolean vehicleOverlaps(@Param("co") Long co,@Param("vehicle") Long vehicle,@Param("start") LocalDateTime start,@Param("end") LocalDateTime end);
 @Query("select count(a)>0 from VehicleAllocation a join a.booking b where a.companyId=:co and a.driver.id=:driver and a.status<>com.vehicle.vehiclerent.enums.AllocationStatus.CANCELLED and b.departureDate < :end and b.returnDate > :start") boolean driverOverlaps(@Param("co") Long co,@Param("driver") Long driver,@Param("start") LocalDateTime start,@Param("end") LocalDateTime end);
}
