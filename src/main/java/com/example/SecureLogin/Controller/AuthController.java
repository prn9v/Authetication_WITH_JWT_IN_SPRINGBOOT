package com.example.SecureLogin.Controller;

import com.example.SecureLogin.dto.LoginRequestDto;
import com.example.SecureLogin.dto.SignRequestDto;
import com.example.SecureLogin.security.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public String signup(@RequestBody SignRequestDto dto) {

        return authService.signup(dto);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequestDto dto) {

        return authService.login(dto);
    }
}