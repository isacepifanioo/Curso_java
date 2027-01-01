package com.example.curso_chatgpt_spring.controllers;

import com.example.curso_chatgpt_spring.services.FileStorageService;
import jakarta.websocket.server.PathParam;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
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

            return ResponseEntity.ok("Arquivo criado: " + filename);
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Falha ao tenta adiciona uma imagem");
        }
    }

    @PostMapping("/download/{filename}")
    public ResponseEntity<Resource> download(@PathVariable("filename") String filename) {
        try {
            Resource resource = this.fileStorageService.load(filename);

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
                    .contentType(
                            MediaType.APPLICATION_OCTET_STREAM).body(resource);
        } catch (IOException e) {
            return ResponseEntity.notFound().build();
        }
    }

}
