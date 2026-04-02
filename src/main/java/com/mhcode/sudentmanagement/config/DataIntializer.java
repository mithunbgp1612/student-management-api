package com.mhcode.sudentmanagement.config;

import com.mhcode.sudentmanagement.model.User;
import com.mhcode.sudentmanagement.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataIntializer {

//    CommandLineRunner loadSampleData(UserRepository userRepository, PasswordEncoder passwordEncoder){
//        return args->{
//            if (userRepository.existByUsername("Admin")) {
//                User users = new User();
//                users.setUsername("Admin");
//                users.setPassword(passwordEncoder.encode("admin@123"));
//                users.setActive(true);
//                userRepository.save(users);
//            }
//        };
//    }
}
