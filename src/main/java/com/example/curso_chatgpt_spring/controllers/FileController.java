package com.example.curso_chatgpt_spring.controllers;

import com.example.curso_chatgpt_spring.services.FileStorageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/file")
public class FileController {

    private final FileStorageService fileStorageService;

    public FileController(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> save(@RequestParam MultipartFile file) {
        try {
            String filename = this.fileStorageService.save(file);

            return ResponseEntity.ok("Arquivo criado: "+filename);
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Falha ao tenta adiciona uma imagem");
        }
    }

}
