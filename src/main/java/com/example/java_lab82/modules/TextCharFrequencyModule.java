package com.example.java_lab82.modules;

import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.*;

@Component
public class TextCharFrequencyModule implements FileModule {

    @Override
    public boolean supports(File file) {
        String name = file.getName().toLowerCase();
        return file.isFile() && (name.endsWith(".txt") || name.endsWith(".log") || name.endsWith(".csv"));
    }

    @Override
    public String name() {
        return "Текст: частота символов";
    }

    @Override
    public String description() {
        return "Считает, сколько раз встречается каждый символ, и выводит самые частые";
    }

    @Override
    public void process(File file) throws Exception {
        Map<Character, Integer> freq = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            int ch;
            while ((ch = br.read()) != -1) {
                char c = (char) ch;
                freq.put(c, freq.getOrDefault(c, 0) + 1);
            }
        }

        // Сортируем по убыванию частоты
        List<Map.Entry<Character, Integer>> list = new ArrayList<>(freq.entrySet());
        list.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));

        // Выводим топ-20 (чтобы не захламлять)
        int limit = Math.min(20, list.size());
        System.out.println("Топ " + limit + " символов:");
        for (int i = 0; i < limit; i++) {
            var e = list.get(i);
            String shown = (e.getKey() == '\n') ? "\\n" : (e.getKey() == '\r') ? "\\r" : (e.getKey() == '\t') ? "\\t" : String.valueOf(e.getKey());
            System.out.printf("%-4s -> %d%n", shown, e.getValue());
        }
    }
}