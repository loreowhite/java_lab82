package com.example.java_lab82.modules;

import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

@Component
public class TextLineCountModule implements FileModule {

    @Override
    public boolean supports(File file) {
        String name = file.getName().toLowerCase();
        return file.isFile() && (name.endsWith(".txt") || name.endsWith(".log") || name.endsWith(".csv"));
    }

    @Override
    public String name() {
        return "Текст: подсчёт строк";
    }

    @Override
    public String description() {
        return "Считает и выводит количество строк в текстовом файле";
    }

    @Override
    public void process(File file) throws Exception {
        long count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            while (br.readLine() != null) count++;
        }
        System.out.println("Строк: " + count);
    }
}