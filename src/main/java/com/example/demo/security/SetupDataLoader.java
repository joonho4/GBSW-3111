package com.example.demo.security;

import com.example.demo.entity.Role;
import com.example.demo.entity.UserAccount;
import com.example.demo.repository.UserAccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SetupDataLoader {
    @Bean
    CommandLineRunner initUsers(UserAccountRepository users, PasswordEncoder encoder) {
        return args -> {
            if (users.findByUsername("admin").isEmpty()) {
                UserAccount admin = new UserAccount();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin1234"));
                admin.setRole(Role.ADMIN);
                admin.setDisplayName("관리자");
                users.save(admin);
            }
        };
    }
}