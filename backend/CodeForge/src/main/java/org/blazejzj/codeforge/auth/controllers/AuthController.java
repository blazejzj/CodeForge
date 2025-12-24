package org.blazejzj.codeforge.auth.controllers;

import jakarta.validation.Valid;
import org.blazejzj.codeforge.auth.dto.RegistrationRequestDto;
import org.blazejzj.codeforge.auth.dto.RegistrationResponseDto;
import org.blazejzj.codeforge.auth.service.AuthService;
import org.blazejzj.codeforge.auth.utils.UserRegistrationMapper;
import org.blazejzj.codeforge.users.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService service;
    private final UserRegistrationMapper mapper = new UserRegistrationMapper();

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<RegistrationResponseDto> register(@Valid @RequestBody RegistrationRequestDto request) {
        User registeredUser = service.registerUser(mapper.toEntity(request));
        return ResponseEntity.ok(mapper.toRegistrationResponseDto(registeredUser));
    }


}
