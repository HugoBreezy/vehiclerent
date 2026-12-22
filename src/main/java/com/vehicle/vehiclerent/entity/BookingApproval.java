package com.vehicle.vehiclerent.entity;
import com.vehicle.vehiclerent.enums.ApprovalDecision;
import jakarta.persistence.*; import lombok.Getter; import lombok.Setter; import lombok.NoArgsConstructor; import java.time.LocalDateTime;
@Entity @Table(name="booking_approvals") @Getter @Setter @NoArgsConstructor
public class BookingApproval {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="approval_id") private Long id;
    @Column(name="company_id", nullable=false) private Long companyId;
    @Column(name="booking_id", nullable=false) private Long bookingId;
    @Column(name="manager_id", nullable=false) private Long managerId;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumns({@JoinColumn(name="company_id", referencedColumnName="company_id", insertable=false, updatable=false), @JoinColumn(name="booking_id", referencedColumnName="booking_id", insertable=false, updatable=false)}) private Booking booking;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumns({@JoinColumn(name="company_id", referencedColumnName="company_id", insertable=false, updatable=false), @JoinColumn(name="manager_id", referencedColumnName="user_id", insertable=false, updatable=false)}) private User manager;
    @Enumerated(EnumType.STRING) @Column(nullable=false, length=20) private ApprovalDecision decision;
    @Column(columnDefinition="text") private String comments;
    @Column(name="decision_date", insertable=false, updatable=false) private LocalDateTime decisionDate;
    @PrePersist private void setForeignKeys(){if(bookingId==null&&booking!=null)bookingId=booking.getId();if(managerId==null&&manager!=null)managerId=manager.getId();}
}
