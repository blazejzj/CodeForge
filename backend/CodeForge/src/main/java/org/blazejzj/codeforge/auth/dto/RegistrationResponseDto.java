package org.blazejzj.codeforge.auth.dto;

import java.time.LocalDateTime;

public record RegistrationResponseDto (
        String username,
        String email,
        String displayName,
        LocalDateTime created_at
){
}
