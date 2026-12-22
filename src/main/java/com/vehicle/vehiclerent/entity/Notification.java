package com.vehicle.vehiclerent.entity;
import jakarta.persistence.*; import lombok.Getter; import lombok.Setter; import lombok.NoArgsConstructor; import java.time.LocalDateTime;
@Entity @Table(name="notifications") @Getter @Setter @NoArgsConstructor
public class Notification {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="notification_id") private Long id;
    @Column(name="company_id", nullable=false) private Long companyId;
    @Column(name="user_id", nullable=false) private Long userId;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumns({@JoinColumn(name="company_id", referencedColumnName="company_id", insertable=false, updatable=false), @JoinColumn(name="user_id", referencedColumnName="user_id", insertable=false, updatable=false)}) private User user;
    @Column(nullable=false, columnDefinition="text") private String message;
    @Column(name="is_read", nullable=false) private boolean read=false;
    @Column(name="created_at", insertable=false, updatable=false) private LocalDateTime createdAt;
    @PrePersist private void setUserForeignKey(){if(userId==null&&user!=null)userId=user.getId();}
}
