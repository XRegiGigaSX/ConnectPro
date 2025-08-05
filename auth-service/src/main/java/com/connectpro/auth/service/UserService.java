
package com.connectpro.auth.service;

import com.connectpro.auth.dto.RegisterRequest;
import com.connectpro.auth.model.User;
import com.connectpro.auth.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already in use");
        }
        String encodedPwd = passwordEncoder.encode(request.password());
        User user = new User(request.name(), request.email(), encodedPwd);
        return userRepository.save(user);
    }
} 