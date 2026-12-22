package com.vehicle.vehiclerent.entity;
import com.vehicle.vehiclerent.enums.VehicleStatus;
import jakarta.persistence.*; import lombok.Getter; import lombok.Setter; import lombok.NoArgsConstructor; import java.time.LocalDateTime;
@Entity @Table(name="vehicles", uniqueConstraints={@UniqueConstraint(name="uq_vehicle_registration", columnNames={"company_id","registration_number"}),@UniqueConstraint(name="uq_vehicle_company_id",columnNames={"company_id","vehicle_id"})}) @Getter @Setter @NoArgsConstructor
public class Vehicle {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="vehicle_id") private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="company_id", nullable=false) private Company company;
    @Column(name="registration_number", nullable=false, length=30) private String registrationNumber;
    @Column(nullable=false, length=80) private String make;
    @Column(nullable=false, length=80) private String model;
    @Column(name="manufacture_year") private Integer manufactureYear;
    @Column(length=40) private String color;
    @Column(name="seating_capacity", nullable=false) private Integer seatingCapacity;
    @Column(name="fuel_type", length=30) private String fuelType;
    @Enumerated(EnumType.STRING) @Column(name="vehicle_status", nullable=false, length=30) private VehicleStatus status=VehicleStatus.AVAILABLE;
    @Column(name="created_at", insertable=false, updatable=false) private LocalDateTime createdAt;
}
