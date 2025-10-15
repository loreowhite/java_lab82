package com.example.java_lab82.modules;

import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.HashSet;
import java.util.Set;

@Component
public class TextUniqueWordsModule implements FileModule {

    @Override
    public boolean supports(File file) {
        String name = file.getName().toLowerCase();
        return file.isFile() && (name.endsWith(".txt") || name.endsWith(".log") || name.endsWith(".csv"));
    }

    @Override
    public String name() {
        return "Текст: количество уникальных слов";
    }

    @Override
    public String description() {
        return "Считает число уникальных слов (без учёта регистра)";
    }

    @Override
    public void process(File file) throws Exception {
        Set<String> unique = new HashSet<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            // Разделяем по любым НЕ-буквенным символам (цифры/знаки препинания — разделители)
            while ((line = br.readLine()) != null) {
                String[] words = line.toLowerCase().split("\\P{L}+");
                for (String w : words) {
                    if (!w.isEmpty()) unique.add(w);
                }
            }
        }
        System.out.println("Уникальных слов: " + unique.size());
    }
}