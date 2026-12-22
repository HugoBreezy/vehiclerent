package com.vehicle.vehiclerent.entity;
import com.vehicle.vehiclerent.enums.TripStatus;
import jakarta.persistence.*; import lombok.Getter; import lombok.Setter; import lombok.NoArgsConstructor; import java.time.LocalDateTime; import java.math.BigDecimal;
@Entity @Table(name="trips", uniqueConstraints=@UniqueConstraint(name="uq_trip_allocation",columnNames={"company_id","allocation_id"})) @Getter @Setter @NoArgsConstructor
public class Trip {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="trip_id") private Long id;
    @Column(name="company_id", nullable=false) private Long companyId;
    @Column(name="allocation_id", nullable=false) private Long allocationId;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumns({@JoinColumn(name="company_id", referencedColumnName="company_id", insertable=false, updatable=false), @JoinColumn(name="allocation_id", referencedColumnName="allocation_id", insertable=false, updatable=false)}) private VehicleAllocation allocation;
    @Column(name="actual_departure") private LocalDateTime actualDeparture;
    @Column(name="actual_return") private LocalDateTime actualReturn;
    @Column(name="starting_mileage", precision=12, scale=2) private BigDecimal startingMileage;
    @Column(name="ending_mileage", precision=12, scale=2) private BigDecimal endingMileage;
    @Column(name="distance_covered", precision=12, scale=2, insertable=false, updatable=false) private BigDecimal distanceCovered;
    @Enumerated(EnumType.STRING) @Column(name="trip_status", nullable=false, length=20) private TripStatus status=TripStatus.NOT_STARTED;
    @PrePersist private void setAllocationForeignKey(){if(allocationId==null&&allocation!=null)allocationId=allocation.getId();}
}
