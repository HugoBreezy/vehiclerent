package com.vehicle.vehiclerent.service;
import com.vehicle.vehiclerent.entity.*; import com.vehicle.vehiclerent.dto.Views; import com.vehicle.vehiclerent.repository.AuditLogRepository; import com.vehicle.vehiclerent.exception.ForbiddenException; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List; import java.util.Set;
@Service
public class AuditLogService {
 private final AuditLogRepository logs; private final CurrentUserService current; public AuditLogService(AuditLogRepository logs,CurrentUserService current){this.logs=logs;this.current=current;}
 public void record(User actor,String action,String table,Long id,String details){AuditLog l=new AuditLog();l.setUser(actor);l.setCompany(actor==null?null:actor.getCompany());l.setAction(action);l.setTableName(table);l.setRecordId(id);l.setDetails(details);logs.save(l);}
 @Transactional(readOnly=true) public List<Views.AuditLogView> companyLogs(Long requested){if(!Set.of("SYSTEM_ADMIN","COMPANY_ADMIN").contains(current.user().getRole().getName()))throw new ForbiddenException("Audit history is restricted to administrators");Long companyId=current.scopedCompanyId(requested);return logs.findAllByCompany_IdOrderByCreatedAtDesc(companyId).stream().map(l->new Views.AuditLogView(l.getId(),l.getCompany()==null?null:l.getCompany().getId(),l.getUser()==null?null:l.getUser().getId(),l.getAction(),l.getTableName(),l.getRecordId(),l.getDetails(),l.getCreatedAt())).toList();}
}
