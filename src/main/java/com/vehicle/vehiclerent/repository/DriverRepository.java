package com.vehicle.vehiclerent.repository;
import com.vehicle.vehiclerent.entity.Driver; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
import com.vehicle.vehiclerent.enums.DriverStatus;
public interface DriverRepository extends JpaRepository<Driver,Long> {
    List<Driver> findAllByCompany_Id(Long companyId);
    Optional<Driver> findByIdAndCompany_Id(Long id, Long companyId);
    boolean existsByCompany_IdAndLicenseNumberIgnoreCase(Long companyId,String licenseNumber);
    long countByCompany_Id(Long companyId);
    long countByCompany_IdAndStatus(Long companyId,DriverStatus status);
    long countByStatus(DriverStatus status);
}
