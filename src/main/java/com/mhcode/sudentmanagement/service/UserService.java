package com.mhcode.sudentmanagement.service;

import com.mhcode.sudentmanagement.config.SpringConfig;
import com.mhcode.sudentmanagement.dto.LoginRequest;
import com.mhcode.sudentmanagement.model.User;
import com.mhcode.sudentmanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SpringConfig springConfig;

    public User insertUserData(User user) {

        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        user.setPassword(springConfig.passwordEncoder().encode(user.getPassword()));
        return userRepository.save(user);
    }

    public String login(LoginRequest loginRequest) {

        User user = userRepository.findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!springConfig.passwordEncoder().matches(loginRequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return "Login Successful";
    }
}