package org.blazejzj.codeforge.auth.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.blazejzj.codeforge.common.utils.Role;

import java.time.LocalDateTime;

public record RegistrationRequestDto (
    @NotBlank(message = "Username can't be empty")
    String username,

    @Email(message = "Use a valid email format") @NotBlank(message = "Email can't be empty")
    String email,

    @Size(min = 8, message = "Password must be at least 8 characters")
    String password,

    @NotBlank(message = "Display name can't be empty")
    String displayName
) {
}
