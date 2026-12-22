package com.vehicle.vehiclerent.repository;
import com.vehicle.vehiclerent.entity.AuditLog; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface AuditLogRepository extends JpaRepository<AuditLog,Long> { List<AuditLog> findAllByCompany_IdOrderByCreatedAtDesc(Long companyId); }
