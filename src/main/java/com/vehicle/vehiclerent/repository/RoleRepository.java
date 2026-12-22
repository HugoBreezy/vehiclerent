package com.vehicle.vehiclerent.repository;
import com.vehicle.vehiclerent.entity.Role; import org.springframework.data.jpa.repository.JpaRepository; import java.util.Optional;
public interface RoleRepository extends JpaRepository<Role,Long> { Optional<Role> findByName(String name); }
