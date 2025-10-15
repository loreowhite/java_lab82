package com.example.java_lab82.modules;

import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class Mp3FileSizeModule implements FileModule {

    @Override
    public boolean supports(File file) {
        return file.isFile() && file.getName().toLowerCase().endsWith(".mp3");
    }

    @Override
    public String name() {
        return "MP3: размер файла";
    }

    @Override
    public String description() {
        return "Показывает размер MP3-файла в мегабайтах";
    }

    @Override
    public void process(File file) {
        long bytes = file.length();
        double mb = bytes / (1024.0 * 1024.0);

        System.out.printf("Файл: %s%n", file.getName());
        System.out.printf("Размер: %.2f МБ%n", mb);
    }
}