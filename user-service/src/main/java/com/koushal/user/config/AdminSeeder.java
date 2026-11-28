package com.koushal.user.config;

import com.koushal.user.entity.Role;
import com.koushal.user.entity.User;
import com.koushal.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${ADMIN_EMAIL:}")
    private String adminEmail;

    @Value("${ADMIN_PASSWORD:}")
    private String adminPassword;

    @Value("${ADMIN_FULL_NAME:}")
    private String adminFullName;

    public AdminSeeder(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        // Skip seeding if no admin email is configured
        if (adminEmail == null || adminEmail.isBlank()) {
            return;
        }

        if (adminPassword == null || adminPassword.isBlank()
                || adminFullName == null || adminFullName.isBlank()) {
            throw new IllegalStateException(
                    "Admin email, password and full name must be configured.");
        }

        // Check whether the admin already exists
        if (userRepository.existsByEmail(adminEmail)) {

            User existingUser =
                    userRepository.findByEmail(adminEmail).orElseThrow();

            if (existingUser.getRole() != Role.ADMIN) {
                throw new IllegalStateException(
                        "Configured admin email already belongs to a non-admin user.");
            }

            System.out.println("Initial ADMIN account already exists.");
            return;
        }

        // Create the initial admin
        User admin = new User();

        admin.setFullName(adminFullName);
        admin.setEmail(adminEmail);
        admin.setPassword(passwordEncoder.encode(adminPassword));
        admin.setRole(Role.ADMIN);
        admin.setEnabled(true);

        userRepository.save(admin);

        System.out.println("Initial ADMIN account created successfully.");
    }
}
