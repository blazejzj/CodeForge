package org.blazejzj.codeforge.auth.dto;

public record LoginRequestDto(
        String username,
        String password
) {
}
