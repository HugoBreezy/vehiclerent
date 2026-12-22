package com.vehicle.vehiclerent.entity;

import com.vehicle.vehiclerent.enums.UserStatus;
import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter; import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity @Table(name="users", uniqueConstraints=@UniqueConstraint(name="uq_users_company_user", columnNames={"company_id","user_id"})) @Getter @Setter @NoArgsConstructor
public class User {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="user_id") private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="company_id") private Company company;
    @ManyToOne(fetch=FetchType.EAGER, optional=false) @JoinColumn(name="role_id", nullable=false) private Role role;
    @Column(name="full_name", nullable=false, length=150) private String fullName;
    @Column(nullable=false, unique=true, length=150) private String email;
    @Column(length=20) private String phone;
    @Column(name="password_hash", nullable=false) private String passwordHash;
    @Enumerated(EnumType.STRING) @Column(name="account_status", nullable=false, length=20) private UserStatus status=UserStatus.ACTIVE;
    @Column(name="created_at", insertable=false, updatable=false) private LocalDateTime createdAt;
    @Column(name="updated_at", nullable=false) private LocalDateTime updatedAt;
    @PrePersist @PreUpdate private void touchUpdatedAt(){updatedAt=LocalDateTime.now();}
}
