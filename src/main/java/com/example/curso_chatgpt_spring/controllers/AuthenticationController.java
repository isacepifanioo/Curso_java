package com.example.curso_chatgpt_spring.controllers;

import com.example.curso_chatgpt_spring.dtos.AuthResponseDto;
import com.example.curso_chatgpt_spring.dtos.LoginRequestDto;
import com.example.curso_chatgpt_spring.dtos.RefreshTokenDto;
import com.example.curso_chatgpt_spring.dtos.RegisterRequestDto;
import com.example.curso_chatgpt_spring.services.AuthenticationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {
    private final AuthenticationService userService;

    public AuthenticationController(AuthenticationService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public AuthResponseDto login(@Valid @RequestBody LoginRequestDto requestDto) {
        return this.userService.login(requestDto);
    }

    @PostMapping("/register")
    public AuthResponseDto register(@Valid @RequestBody RegisterRequestDto requestDto) {
        return this.userService.register(requestDto);
    }

    @PostMapping("/refresh")
    public AuthResponseDto refresh(@Valid @RequestBody RefreshTokenDto refresh) {
        return this.userService.refresh(refresh);
    }
}
