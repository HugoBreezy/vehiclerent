package com.vehicle.vehiclerent.entity;
import com.vehicle.vehiclerent.enums.AllocationStatus;
import jakarta.persistence.*; import lombok.Getter; import lombok.Setter; import lombok.NoArgsConstructor; import java.time.LocalDateTime;
@Entity @Table(name="vehicle_allocations", uniqueConstraints=@UniqueConstraint(name="uq_allocation_company_id",columnNames={"company_id","allocation_id"})) @Getter @Setter @NoArgsConstructor
public class VehicleAllocation {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="allocation_id") private Long id;
    @Column(name="company_id", nullable=false) private Long companyId;
    @Column(name="booking_id", nullable=false) private Long bookingId;
    @Column(name="vehicle_id", nullable=false) private Long vehicleId;
    @Column(name="driver_id", nullable=false) private Long driverId;
    @Column(name="allocated_by", nullable=false) private Long allocatedById;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumns({@JoinColumn(name="company_id", referencedColumnName="company_id", insertable=false, updatable=false), @JoinColumn(name="booking_id", referencedColumnName="booking_id", insertable=false, updatable=false)}) private Booking booking;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumns({@JoinColumn(name="company_id", referencedColumnName="company_id", insertable=false, updatable=false), @JoinColumn(name="vehicle_id", referencedColumnName="vehicle_id", insertable=false, updatable=false)}) private Vehicle vehicle;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumns({@JoinColumn(name="company_id", referencedColumnName="company_id", insertable=false, updatable=false), @JoinColumn(name="driver_id", referencedColumnName="driver_id", insertable=false, updatable=false)}) private Driver driver;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumns({@JoinColumn(name="company_id", referencedColumnName="company_id", insertable=false, updatable=false), @JoinColumn(name="allocated_by", referencedColumnName="user_id", insertable=false, updatable=false)}) private User allocatedBy;
    @Enumerated(EnumType.STRING) @Column(name="allocation_status", nullable=false, length=20) private AllocationStatus status=AllocationStatus.ASSIGNED;
    @Column(name="allocated_at", insertable=false, updatable=false) private LocalDateTime allocatedAt;
    @PrePersist private void setForeignKeys(){if(bookingId==null&&booking!=null)bookingId=booking.getId();if(vehicleId==null&&vehicle!=null)vehicleId=vehicle.getId();if(driverId==null&&driver!=null)driverId=driver.getId();if(allocatedById==null&&allocatedBy!=null)allocatedById=allocatedBy.getId();}
}
