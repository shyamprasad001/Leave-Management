package com.aditya.leave.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.aditya.leave.model.User;
import com.aditya.leave.repository.UserRepository;

@Service
public class UserService {
	@Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Fetch a user by their email (used for login)
    public User findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // Register a new user
    public void saveUser(User user) {
        // Encrypt the password before saving to the database
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        // Default new registrations to the FACULTY role if not specified
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("ROLE_FACULTY"); 
        }
        
        userRepository.save(user);
    }
}
