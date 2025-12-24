package org.blazejzj.codeforge.auth.utils;

import org.blazejzj.codeforge.auth.dto.RegistrationRequestDto;
import org.blazejzj.codeforge.auth.dto.RegistrationResponseDto;
import org.blazejzj.codeforge.users.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserRegistrationMapper {

    public User toEntity(RegistrationRequestDto dto) {
        User user = new User();
        user.setUsername(dto.username());
        user.setEmail(dto.email());
        user.setDisplayName(dto.displayName());
        user.setPassword_hash(dto.password());
        return user;
    }

    public RegistrationResponseDto toRegistrationResponseDto(User user) {
        return new RegistrationResponseDto(
                user.getUsername(),
                user.getEmail(),
                user.getDisplayName(),
                user.getCreated_at());
    }
}
