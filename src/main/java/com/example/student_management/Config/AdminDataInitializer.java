
package com.example.student_management.Config;

import com.example.student_management.entity.Admin;
import com.example.student_management.repository.AdminRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminDataInitializer implements CommandLineRunner {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminDataInitializer(
            AdminRepository adminRepository,
            PasswordEncoder passwordEncoder) {

        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        if (adminRepository.findByUsername("admin").isEmpty()) {

            Admin admin = new Admin();

            admin.setUsername("admin");
            admin.setPassword(
                    passwordEncoder.encode("Admin@123")
            );

            adminRepository.save(admin);

            System.out.println("Default admin created successfully!");
        }
    }
}
