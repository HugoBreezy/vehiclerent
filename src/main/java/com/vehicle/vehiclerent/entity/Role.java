package com.vehicle.vehiclerent.entity;
import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter; import lombok.NoArgsConstructor;
@Entity @Table(name="roles") @Getter @Setter @NoArgsConstructor
public class Role {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="role_id") private Long id;
    @Column(name="role_name", nullable=false, unique=true, length=50) private String name;
    @Column(columnDefinition="text") private String description;
}
