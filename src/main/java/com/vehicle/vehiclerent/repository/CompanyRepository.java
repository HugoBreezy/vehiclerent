package com.vehicle.vehiclerent.repository;
import com.vehicle.vehiclerent.entity.Company; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.data.jpa.repository.Lock; import org.springframework.data.jpa.repository.Query; import org.springframework.data.repository.query.Param; import jakarta.persistence.LockModeType; import java.util.Optional;
public interface CompanyRepository extends JpaRepository<Company,Long> {
    boolean existsByEmailIgnoreCase(String email);
    boolean existsByRegistrationNumberIgnoreCase(String registrationNumber);
    @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select c from Company c where c.id=:id") Optional<Company> lockById(@Param("id") Long id);
}
