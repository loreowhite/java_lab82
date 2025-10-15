package com.example.java_lab82.modules;

import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class DirTotalSizeModule implements FileModule {

    @Override
    public boolean supports(File file) {
        return file.isDirectory();
    }

    @Override
    public String name() {
        return "Каталог: общий размер (рекурсивно)";
    }

    @Override
    public String description() {
        return "Считает суммарный размер всех файлов в каталоге и подкаталогах";
    }

    @Override
    public void process(File dir) {
        Result r = compute(dir);
        System.out.println("Каталог: " + dir.getAbsolutePath());
        System.out.println("Файлов:  " + r.files);
        System.out.println("Размер:  " + r.bytes + " байт (" + human(r.bytes) + ")");
    }

    // --- Вспомогательные вещи ниже ---

    private static class Result {
        long bytes;
        long files;
    }

    /** Рекурсивный обход каталога. Не заходим в недоступные места (listFiles() может вернуть null). */
    private Result compute(File f) {
        Result r = new Result();
        if (f == null || !f.exists()) return r;

        if (f.isFile()) {
            r.bytes = f.length();
            r.files = 1;
            return r;
        }

        File[] children = f.listFiles();
        if (children == null) return r;

        for (File c : children) {
            Result cr = compute(c);
            r.bytes += cr.bytes;
            r.files += cr.files;
        }
        return r;
    }

    /** Человекочитаемый размер: КБ/МБ/ГБ (грубо, но наглядно). */
    private String human(long bytes) {
        double b = bytes;
        if (b < 1024) return String.format("%.0f B", b);
        b /= 1024.0;
        if (b < 1024) return String.format("%.1f KB", b);
        b /= 1024.0;
        if (b < 1024) return String.format("%.1f MB", b);
        b /= 1024.0;
        return String.format("%.1f GB", b);
    }
}