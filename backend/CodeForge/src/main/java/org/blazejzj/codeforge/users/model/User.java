package org.blazejzj.codeforge.users.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.blazejzj.codeforge.common.utils.Role;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Table(name = "users")
@Component
@Entity
public class User {
    @Getter @Setter @Id
    private UUID id;
    @Getter @Setter
    private String username;
    @Getter @Setter
    private String email;
    @Getter @Setter
    private String password;
    @Getter @Setter
    private String displayName;
    @Getter @Setter
    private Role role;
    @Getter @Setter
    private LocalDateTime created_at;
    @Getter @Setter
    private LocalDateTime updated_at;
    @Getter @Setter
    private Boolean isActive;

    public User() {}
}
