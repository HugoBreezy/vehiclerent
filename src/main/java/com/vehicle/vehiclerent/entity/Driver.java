package com.vehicle.vehiclerent.entity;
import com.vehicle.vehiclerent.enums.DriverStatus;
import jakarta.persistence.*; import lombok.Getter; import lombok.Setter; import lombok.NoArgsConstructor; import java.time.LocalDate;
@Entity @Table(name="drivers", uniqueConstraints={@UniqueConstraint(name="uq_driver_license",columnNames={"company_id","license_number"}),@UniqueConstraint(name="uq_driver_company_id",columnNames={"company_id","driver_id"})}) @Getter @Setter @NoArgsConstructor
public class Driver {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="driver_id") private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="company_id", nullable=false) private Company company;
    @Column(name="user_id") private Long userId;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumns({@JoinColumn(name="company_id", referencedColumnName="company_id", insertable=false, updatable=false), @JoinColumn(name="user_id", referencedColumnName="user_id", insertable=false, updatable=false)}) private User user;
    @Column(name="full_name", nullable=false, length=150) private String fullName;
    @Column(name="license_number", nullable=false, length=100) private String licenseNumber;
    @Column(nullable=false, length=20) private String phone;
    @Column(name="license_expiry_date") private LocalDate licenseExpiryDate;
    @Enumerated(EnumType.STRING) @Column(name="driver_status", nullable=false, length=20) private DriverStatus status=DriverStatus.ACTIVE;
    @PrePersist private void setUserForeignKey(){if(userId==null&&user!=null)userId=user.getId();}
}
