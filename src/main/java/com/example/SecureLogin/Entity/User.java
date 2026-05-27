package com.example.SecureLogin.Entity;

import com.example.SecureLogin.Enum.UserRoleType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;

    @ToString.Exclude
    private String password;

    @Enumerated(EnumType.STRING)
    private UserRoleType role;
}
