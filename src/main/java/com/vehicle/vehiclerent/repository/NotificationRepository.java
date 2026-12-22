package com.vehicle.vehiclerent.repository;
import com.vehicle.vehiclerent.entity.Notification; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface NotificationRepository extends JpaRepository<Notification,Long> {
 List<Notification> findAllByCompanyIdAndUser_IdOrderByCreatedAtDesc(Long companyId,Long userId);
 List<Notification> findAllByCompanyIdAndUser_IdAndReadFalseOrderByCreatedAtDesc(Long companyId,Long userId);
 Optional<Notification> findByIdAndCompanyIdAndUser_Id(Long id,Long companyId,Long userId);
}
