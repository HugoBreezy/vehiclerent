package com.vehicle.vehiclerent.entity;
import jakarta.persistence.*; import lombok.Getter; import lombok.Setter; import lombok.NoArgsConstructor; import java.time.LocalDateTime;
@Entity @Table(name="audit_logs") @Getter @Setter @NoArgsConstructor
public class AuditLog {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="log_id") private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="company_id") private Company company;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="user_id") private User user;
    @Column(nullable=false, length=100) private String action;
    @Column(name="table_name", length=100) private String tableName;
    @Column(name="record_id") private Long recordId;
    @Column(columnDefinition="text") private String details;
    @Column(name="created_at", insertable=false, updatable=false) private LocalDateTime createdAt;
}
