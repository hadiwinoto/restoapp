package com.example.demo.config;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserService userService;
    private final UserRepository userRepository;

    public DataInitializer(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Clear existing users to avoid duplicates
        userRepository.deleteAll();

        // Create default users
        User user = new User();
        user.setUsername("user");
        user.setPassword("password");
        user.setRole("USER");
        userService.saveUser(user);

        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword("admin");
        admin.setRole("ADMIN");
        userService.saveUser(admin);
    }
}
