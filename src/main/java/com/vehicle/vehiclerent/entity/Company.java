package com.vehicle.vehiclerent.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity @Table(name="companies") @Getter @Setter @NoArgsConstructor
public class Company {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="company_id") private Long id;
    @Column(name="company_name", nullable=false, length=150) private String name;
    @Column(name="registration_number", length=100, unique=true) private String registrationNumber;
    @Column(nullable=false, length=150, unique=true) private String email;
    @Column(length=20) private String phone;
    @Column(columnDefinition="text") private String address;
    @Column(name="is_active", nullable=false) private boolean active=true;
    @Column(name="created_at", insertable=false, updatable=false) private LocalDateTime createdAt;
}
