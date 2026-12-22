package com.vehicle.vehiclerent.repository;
import com.vehicle.vehiclerent.entity.Vehicle; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
import com.vehicle.vehiclerent.enums.VehicleStatus;
public interface VehicleRepository extends JpaRepository<Vehicle,Long> {
    List<Vehicle> findAllByCompany_Id(Long companyId);
    Optional<Vehicle> findByIdAndCompany_Id(Long id, Long companyId);
    boolean existsByCompany_IdAndRegistrationNumberIgnoreCase(Long companyId,String registrationNumber);
    long countByCompany_Id(Long companyId);
    long countByCompany_IdAndStatus(Long companyId,VehicleStatus status);
    long countByStatus(VehicleStatus status);
}
