package org.blazejzj.codeforge.auth.controllers;

import jakarta.validation.Valid;
import org.blazejzj.codeforge.auth.dto.LoginRequestDto;
import org.blazejzj.codeforge.auth.dto.RegistrationRequestDto;
import org.blazejzj.codeforge.auth.dto.RegistrationResponseDto;
import org.blazejzj.codeforge.auth.service.AuthService;
import org.blazejzj.codeforge.auth.utils.UserRegistrationMapper;
import org.blazejzj.codeforge.users.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
        System.out.println("Here!");
        User registeredUser = service.registerUser(mapper.toEntity(request));
        return ResponseEntity.ok(mapper.toRegistrationResponseDto(registeredUser));
    }


    @PostMapping("/login")
    public void login(@Valid @RequestBody LoginRequestDto request) {
        // probably return a status with a cookie JW
    }

    @GetMapping("/hello")
    public String helloWorld() {
        return "Hello World";
    }

}
