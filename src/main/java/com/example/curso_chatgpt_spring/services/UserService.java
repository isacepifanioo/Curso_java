package com.example.curso_chatgpt_spring.services;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final NotificationService notificationService;

    public UserService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
    
    public void registerUser() {
        this.notificationService.sendNotification();
    }
}
