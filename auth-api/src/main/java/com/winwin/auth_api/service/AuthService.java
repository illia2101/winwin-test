package com.winwin.auth_api.service;


import com.winwin.auth_api.dto.LoginRequest;
import com.winwin.auth_api.dto.RegisterRequest;
import com.winwin.auth_api.entity.User;
import com.winwin.auth_api.repository.UserRepository;
import com.winwin.auth_api.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository,  PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public User registerUser(RegisterRequest registerRequest) {
        if(userRepository.existsByEmail(registerRequest.getEmail())){
            throw new IllegalArgumentException("email already exists");
        }
        String hashedPassword = passwordEncoder.encode(registerRequest.getPassword());
        User user = new User();
        user.setEmail(registerRequest.getEmail());
        user.setUsername(registerRequest.getUsername());
        user.setPasswordHash(hashedPassword);

        return  userRepository.save(user);
    }
    public String loginUser(LoginRequest loginRequest) {
        Optional<User> user = userRepository.findByEmail(loginRequest.getEmail());
        if(user.isEmpty()){
            throw new IllegalArgumentException("wrong email or password");
        }
        if(!passwordEncoder.matches(loginRequest.getPassword(), user.get().getPasswordHash())){
            throw new IllegalArgumentException("wrong email or password");
        }
        return jwtService.generateToken(user.get().getId());
    }
}
