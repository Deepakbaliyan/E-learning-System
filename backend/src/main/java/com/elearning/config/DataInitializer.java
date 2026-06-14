package com.elearning.config;

import com.elearning.model.Role;
import com.elearning.model.User;
import com.elearning.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            log.info("No users found. Creating default users...");

            userRepository.save(User.builder()
                    .email("admin@elearning.com")
                    .username("admin")
                    .password(passwordEncoder.encode("admin123"))
                    .fullName("System Administrator")
                    .role(Role.ADMIN)
                    .build());

            userRepository.save(User.builder()
                    .email("ashok@elearning.com")
                    .username("ashok")
                    .password(passwordEncoder.encode("ashok@123"))
                    .fullName("Ashok Kumar")
                    .role(Role.TEACHER)
                    .build());

            userRepository.save(User.builder()
                    .email("ketan@elearning.com")
                    .username("ketan")
                    .password(passwordEncoder.encode("ketan@123"))
                    .fullName("Ketan Shah")
                    .role(Role.STUDENT)
                    .build());

            log.info("Default users created successfully.");
        }
    }
}
