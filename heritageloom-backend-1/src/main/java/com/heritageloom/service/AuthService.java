package com.heritageloom.service;

import com.heritageloom.dto.AuthRequest;
import com.heritageloom.dto.AuthResponse;
import com.heritageloom.dto.SignupRequest;
import com.heritageloom.model.User;
import com.heritageloom.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    /**
     * Login: check email + password, return user info.
     * NOTE: Password stored as plain text here for simplicity.
     * In production, use BCrypt hashing.
     */
    public AuthResponse login(AuthRequest request) {
        User user = userRepository.findByEmail(request.getEmail().toLowerCase())
                .orElseThrow(() -> new RuntimeException("No account found with that email."));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Incorrect password. Try again.");
        }

        return AuthResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .message("Login successful")
                .build();
    }

    /**
     * Signup: create a new user account.
     */
    public AuthResponse signup(SignupRequest request) {
        String email = request.getEmail().toLowerCase();

        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("An account with this email already exists.");
        }

        User newUser = User.builder()
                .name(request.getName())
                .email(email)
                .password(request.getPassword())
                .role(request.getRole())
                .build();

        User saved = userRepository.save(newUser);

        return AuthResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .email(saved.getEmail())
                .role(saved.getRole())
                .message("Account created successfully")
                .build();
    }
}
