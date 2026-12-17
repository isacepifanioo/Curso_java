package com.example.curso_chatgpt_spring.security;

import com.example.curso_chatgpt_spring.entity.AppUser;
import com.example.curso_chatgpt_spring.exception.ResourceNotFoundException;
import com.example.curso_chatgpt_spring.repository.UserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;
    public CustomUserDetailsService(UserRepository userRepository){
        this.userRepository = userRepository;
    }
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        AppUser user = this.userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
        return User.builder().username(user.getEmail()).password(user.getPassword()).roles(user.getRole().name()).build();
    }
}
