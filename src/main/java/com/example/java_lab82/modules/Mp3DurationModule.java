package com.example.java_lab82.modules;

import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class Mp3DurationModule implements FileModule {

    @Override
    public boolean supports(File file) {
        return file.isFile() && file.getName().toLowerCase().endsWith(".mp3");
    }

    @Override
    public String name() {
        return "MP3: длительность";
    }

    @Override
    public String description() {
        return "Выводит длительность трека в секундах";
    }

    @Override
    public void process(File file) throws Exception {
        // Запросим только поле duration в секундах (с плавающей точкой)
        ProcessBuilder pb = new ProcessBuilder(
                "ffprobe", "-v", "error",
                "-show_entries", "format=duration",
                "-of", "default=noprint_wrappers=1:nokey=1",
                file.getAbsolutePath()
        );
        pb.redirectErrorStream(true);
        Process proc = pb.start();

        String durationStr;
        try (BufferedReader br = new BufferedReader(new InputStreamReader(proc.getInputStream()))) {
            durationStr = br.readLine(); // одна строка с числом секунд
        }
        proc.waitFor();

        if (durationStr == null || durationStr.isBlank()) {
            System.out.println("Не удалось получить длительность.");
            return;
        }

        BigDecimal seconds = new BigDecimal(durationStr).setScale(1, RoundingMode.HALF_UP);
        System.out.println("Файл: " + file.getName());
        System.out.println("Длительность: " + seconds + " сек");
    }
}