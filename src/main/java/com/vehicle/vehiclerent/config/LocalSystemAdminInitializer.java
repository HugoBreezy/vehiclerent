package com.vehicle.vehiclerent.config;

import com.vehicle.vehiclerent.entity.Role;
import com.vehicle.vehiclerent.entity.User;
import com.vehicle.vehiclerent.enums.UserStatus;
import com.vehicle.vehiclerent.exception.ResourceNotFoundException;
import com.vehicle.vehiclerent.repository.RoleRepository;
import com.vehicle.vehiclerent.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.support.TransactionTemplate;

@Configuration
@Profile("local")
public class LocalSystemAdminInitializer {
    private static final Logger log = LoggerFactory.getLogger(LocalSystemAdminInitializer.class);

    @Bean
    ApplicationRunner initializeLocalSystemAdmin(
            UserRepository users,
            RoleRepository roles,
            PasswordEncoder passwordEncoder,
            TransactionTemplate transactions,
            @Value("${app.bootstrap.system-admin.email}") String email,
            @Value("${app.bootstrap.system-admin.password}") String password) {
        return args -> transactions.executeWithoutResult(status -> initialize(users, roles, passwordEncoder, email, password));
    }

    void initialize(UserRepository users, RoleRepository roles, PasswordEncoder passwordEncoder,
                    String email, String password) {
        if (users.existsByRole_Name("SYSTEM_ADMIN")) {
            log.info("A SYSTEM_ADMIN already exists; skipping local bootstrap account creation.");
            return;
        }
        if (users.existsByEmailIgnoreCase(email)) {
            throw new IllegalStateException("The configured local bootstrap email is already assigned to another account.");
        }

        Role role = roles.findByName("SYSTEM_ADMIN")
                .orElseThrow(() -> new ResourceNotFoundException("SYSTEM_ADMIN role is missing"));
        User admin = new User();
        admin.setRole(role);
        admin.setFullName("VehicleRent System Administrator");
        admin.setEmail(email);
        admin.setPasswordHash(passwordEncoder.encode(password));
        admin.setStatus(UserStatus.ACTIVE);
        users.save(admin);
        log.info("Created the local SYSTEM_ADMIN bootstrap account.");
    }
}
