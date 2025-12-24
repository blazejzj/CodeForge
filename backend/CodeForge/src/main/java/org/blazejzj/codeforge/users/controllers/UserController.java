package org.blazejzj.codeforge.users.controllers;

import org.blazejzj.codeforge.users.service.UserService;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    private String createPasswordHash(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt());
    }
}
