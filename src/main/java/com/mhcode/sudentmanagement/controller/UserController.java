package com.mhcode.sudentmanagement.controller;

import com.mhcode.sudentmanagement.dto.LoginRequest;
import com.mhcode.sudentmanagement.model.User;
import com.mhcode.sudentmanagement.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth/sms/users")
public class UserController {

    @Autowired
    UserService userService;
    @PostMapping("/save")
    public ResponseEntity<String> insertUserData(@RequestBody User user) {
        userService.insertUserData(user);
        return ResponseEntity.ok("User saved successfully");
    }
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        userService.login(request);
        return ResponseEntity.ok("Login Successful");
    }


}
