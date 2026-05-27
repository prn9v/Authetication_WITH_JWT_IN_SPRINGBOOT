package com.example.SecureLogin.security;

import com.example.SecureLogin.Entity.User;
import com.example.SecureLogin.Repository.UserRepository;
import com.example.SecureLogin.dto.LoginRequestDto;
import com.example.SecureLogin.dto.SignRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthUtil authUtil;

    public String signup(SignRequestDto dto) {

        User user = new User();

        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(dto.getRole());

        userRepository.save(user);

        return "User Registered Successfully";
    }

    public String login(LoginRequestDto dto) {

        User user = userRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        return authUtil.generateToken(user.getUsername());
    }
}