
package com.civicwatch.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.civicwatch.entity.UserEntity;
import com.civicwatch.repository.UserRepository;

@Component
public class AdminAccountInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${ADMIN_NAME}")
    private String adminName;

    @Value("${ADMIN_EMAIL}")
    private String adminEmail;

    @Value("${ADMIN_PASSWORD}")
    private String adminPassword;

    public AdminAccountInitializer(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
   
@Override
    public void run(String... args) {
    UserEntity admin = userRepository.findByEmail(
            adminEmail.trim().toLowerCase()
    ).orElseGet(UserEntity::new);

    admin.setId(
            admin.getId() == null ? "ADMIN-001" : admin.getId()
    );
    admin.setNama(adminName);
    admin.setEmail(adminEmail.trim().toLowerCase());
    admin.setPassword(passwordEncoder.encode(adminPassword));
    admin.setRole("ADMIN");

    userRepository.save(admin);

    System.out.println("Akun Admin berhasil dibuat atau diperbarui.");
}

}
