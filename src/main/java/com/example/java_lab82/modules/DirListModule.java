package com.example.java_lab82.modules;

import org.springframework.stereotype.Component;

import java.io.File;
import java.text.DecimalFormat;

@Component
public class DirListModule implements FileModule {

    @Override
    public boolean supports(File file) {
        // Поддерживаем только каталоги
        return file.isDirectory();
    }

    @Override
    public String name() {
        return "Каталог: список файлов";
    }

    @Override
    public String description() {
        return "Выводит имена и размеры элементов каталога (файлы и подпапки)";
    }

    @Override
    public void process(File dir) {
        File[] items = dir.listFiles();
        if (items == null || items.length == 0) {
            System.out.println("Каталог пуст или недоступен: " + dir.getAbsolutePath());
            return;
        }

        System.out.println("Содержимое каталога: " + dir.getAbsolutePath());
        DecimalFormat df = new DecimalFormat("#,##0.0"); // для красивого вывода КБ

        for (File f : items) {
            if (f.isDirectory()) {
                System.out.printf("[DIR]  %s%n", f.getName());
            } else {
                long sizeBytes = f.length();
                double sizeKb = sizeBytes / 1024.0;
                System.out.printf("       %-40s %8s KB%n", f.getName(), df.format(sizeKb));
            }
        }
    }
}