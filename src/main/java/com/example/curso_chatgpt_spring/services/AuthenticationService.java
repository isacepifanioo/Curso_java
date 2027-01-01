package com.example.curso_chatgpt_spring.services;

import com.example.curso_chatgpt_spring.dtos.*;
import com.example.curso_chatgpt_spring.entity.AppUser;
import com.example.curso_chatgpt_spring.exception.ResourceNotFoundException;
import com.example.curso_chatgpt_spring.repository.UserRepository;
import com.example.curso_chatgpt_spring.security.JwtService;
import jakarta.transaction.Transactional;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthenticationService {
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    public AuthenticationService(UserRepository userRepository, AuthenticationManager authenticationManager,
                                 JwtService jwtService, PasswordEncoder passwordEncoder,
                                 EmailService emailService) {
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    @Transactional
    public AuthResponseDto register(RegisterRequestDto requestDto) {
        if (this.userRepository.existsByEmail(requestDto.email())) {
            throw new IllegalArgumentException("Email já cadastrado");
        }

        AppUser user = new AppUser();
        user.setEmail(requestDto.email());
        user.setUsername(requestDto.username());
        user.setPassword(this.passwordEncoder.encode(requestDto.password()));
        user.setRole(Role.USER);
        AppUser save = userRepository.save(user);

        this.emailService.send(save.getEmail(), "sucesso", "O cadastro foi realizado com sucesso");

        return this.authResponseDto(requestDto.email());
    }

    public AuthResponseDto login(LoginRequestDto requestDto) {
        this.authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(requestDto.email(), requestDto.password()));

        return this.authResponseDto(requestDto.email());
    }

    public AuthResponseDto refresh(RefreshTokenDto refresh) {
        if (!this.jwtService.isRefreshTokenValid(refresh.refresh())) {
            throw new IllegalArgumentException("refresh token invalido");
        }

        String email = this.jwtService.extractUsername(refresh.refresh());

        AppUser user = this.userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("usuario not found"));

        String acessToken = this.jwtService.generateAccessToken(user.getEmail());

        return new AuthResponseDto(acessToken, refresh.refresh());
    }

    private AuthResponseDto authResponseDto(String email) {
        String access = this.jwtService.generateAccessToken(email);
        String refresh = this.jwtService.generateRefreshToken(email);
        return new AuthResponseDto(access, refresh);
    }
}
