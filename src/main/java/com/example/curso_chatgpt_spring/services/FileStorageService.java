package com.example.curso_chatgpt_spring.services;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileStorageService {

    private final Path fileStorage = Paths.get("upload").toAbsolutePath().normalize();

    public FileStorageService() throws IOException {
        Files.createDirectories(fileStorage);
    }

    public String save(MultipartFile file) throws IOException {
        String filename = UUID.randomUUID() + "_" + StringUtils.cleanPath(file.getOriginalFilename());

        Path resolve = fileStorage.resolve(filename);

        file.transferTo(resolve);

        return filename;
    }

    public Resource load(String filename) throws IOException {
        Path pathName = fileStorage.resolve(filename);

        if(!pathName.startsWith(fileStorage)) {
            throw new IOException();
        }

        Resource resource = new UrlResource(pathName.toUri());

        if(!resource.exists() || !resource.isReadable()) {
            throw new FileNotFoundException();
        }

        return resource;
    }
}
