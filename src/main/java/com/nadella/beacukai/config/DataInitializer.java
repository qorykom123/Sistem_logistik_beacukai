package com.nadella.beacukai.config;

import com.nadella.beacukai.model.User;
import com.nadella.beacukai.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUser(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {

            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole("ADMIN_NADELLA");

                userRepository.save(admin);
                System.out.println("✅ Admin Nadella dibuat");
            }

            if (userRepository.findByUsername("petugas").isEmpty()) {
                User petugas = new User();
                petugas.setUsername("petugas");
                petugas.setPassword(passwordEncoder.encode("petugas123"));
                petugas.setRole("PETUGAS_BEACUKAI");

                userRepository.save(petugas);
                System.out.println("✅ Petugas Bea Cukai dibuat");
            }
        };
    }
}
