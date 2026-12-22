package com.vehicle.vehiclerent.repository;
import com.vehicle.vehiclerent.entity.User; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.data.jpa.repository.EntityGraph; import java.util.*;
public interface UserRepository extends JpaRepository<User,Long> {
    @EntityGraph(attributePaths={"company","role"})
    Optional<User> findByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCase(String email);
    boolean existsByRole_Name(String roleName);
    List<User> findAllByCompany_Id(Long companyId);
    Optional<User> findByIdAndCompany_Id(Long id, Long companyId);
}
