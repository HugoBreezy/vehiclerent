package com.vehicle.vehiclerent.entity;
import com.vehicle.vehiclerent.enums.BookingStatus;
import jakarta.persistence.*; import lombok.Getter; import lombok.Setter; import lombok.NoArgsConstructor; import java.time.LocalDateTime;
@Entity @Table(name="bookings", uniqueConstraints=@UniqueConstraint(name="uq_booking_company_id",columnNames={"company_id","booking_id"})) @Getter @Setter @NoArgsConstructor
public class Booking {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="booking_id") private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="company_id", nullable=false) private Company company;
    @Column(name="employee_id", nullable=false) private Long employeeId;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumns({@JoinColumn(name="company_id", referencedColumnName="company_id", insertable=false, updatable=false), @JoinColumn(name="employee_id", referencedColumnName="user_id", insertable=false, updatable=false)}) private User employee;
    @Column(nullable=false, length=200) private String destination;
    @Column(name="trip_purpose", nullable=false, columnDefinition="text") private String tripPurpose;
    @Column(name="departure_date", nullable=false) private LocalDateTime departureDate;
    @Column(name="return_date", nullable=false) private LocalDateTime returnDate;
    @Column(name="passenger_count", nullable=false) private Integer passengerCount=1;
    @Enumerated(EnumType.STRING) @Column(name="booking_status", nullable=false, length=30) private BookingStatus status=BookingStatus.PENDING;
    @Column(name="created_at", insertable=false, updatable=false) private LocalDateTime createdAt;
    @PrePersist private void setEmployeeForeignKey(){if(employeeId==null&&employee!=null)employeeId=employee.getId();}
}
