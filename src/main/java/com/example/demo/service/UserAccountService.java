package com.example.demo.service;

import com.example.demo.entity.Role;
import com.example.demo.entity.UserAccount;
import com.example.demo.repository.UserAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserAccountService {

    private final UserAccountRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserAccount register(String username, String rawPassword, String displayName) {
        if (userRepo.existsByUsername(username)) {
            throw new IllegalArgumentException("이미 사용 중인 아이디입니다.");
        }
        UserAccount user = UserAccount.builder()
                .username(username)
                .password(passwordEncoder.encode(rawPassword))
                .displayName(displayName)
                .role(Role.STUDENT)
                .enabled(true)
                .build();
        return userRepo.save(user);
    }
}