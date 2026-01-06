package org.blazejzj.codeforge.auth.service;

import org.blazejzj.codeforge.auth.dto.RegistrationRequestDto;
import org.blazejzj.codeforge.auth.repository.AuthRepository;
import org.blazejzj.codeforge.users.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

@Service
public class AuthService {

    AuthRepository repository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AuthRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(User user) {
        System.out.println("HERE SERVICE");
        // check if user already exists
        if (repository.findByEmail(user.getEmail()).isEmpty()) {
            return null; // email taken
        }

        if (repository.findByUsername(user.getUsername()).isEmpty()) {
            return null; // username taken
        }

        // hash password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // save user
        repository.save(user);

        return user;
    }
}
