package org.blazejzj.codeforge.auth.dto;


import org.blazejzj.codeforge.common.utils.Role;

import java.time.LocalDateTime;

public record RegistrationRequestDto (
    String username,
    String email,
    String password,
    String displayName,
    Role role,
    LocalDateTime created_at,
    LocalDateTime updated_at
) {
}
