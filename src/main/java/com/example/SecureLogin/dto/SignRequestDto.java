package com.example.SecureLogin.dto;

import com.example.SecureLogin.Enum.UserRoleType;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SignRequestDto {
    private String username;
    private String password;
    private UserRoleType role;
}
