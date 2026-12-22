package com.vehicle.vehiclerent.repository;
import com.vehicle.vehiclerent.entity.BookingApproval; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.data.jpa.repository.Query; import org.springframework.data.repository.query.Param; import java.util.*;
public interface BookingApprovalRepository extends JpaRepository<BookingApproval,Long> {
 @Query("select a from BookingApproval a where a.companyId=:co order by a.decisionDate desc") List<BookingApproval> listCompany(@Param("co") Long companyId);
}
