package com.example.spring_app3.config;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

import java.io.File;

@Configuration
public class UploadDirectoryConfig {

    @PostConstruct
    public void init() {
        // Создаем директорию для загрузок при запуске приложения
        File uploadDir = new File(System.getProperty("user.dir") + "/uploads");
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }
    }
}