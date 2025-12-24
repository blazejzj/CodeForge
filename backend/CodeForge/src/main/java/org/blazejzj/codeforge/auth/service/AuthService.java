package org.blazejzj.codeforge.auth.service;

import org.blazejzj.codeforge.auth.repository.AuthRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    AuthRepository repository;

    public AuthService(AuthRepository repository) {
        this.repository = repository;
    }
}
