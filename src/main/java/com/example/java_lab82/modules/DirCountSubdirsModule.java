package com.example.java_lab82.modules;

import org.springframework.stereotype.Component;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

@Component
public class DirCountSubdirsModule implements FileModule {

    @Override
    public boolean supports(File file) {
        return file.isDirectory();
    }

    @Override
    public String name() {
        return "Каталог: количество подпапок";
    }

    @Override
    public String description() {
        return "Считает количество вложенных папок (верхнего уровня и рекурсивно)";
    }

    @Override
    public void process(File dir) throws Exception {
        Path root = dir.toPath();

        // Папки верхнего уровня (только непосредственные дети)
        long topLevel = Files.list(root)
                .filter(Files::isDirectory)
                .count();

        // Все папки рекурсивно (включая сам корень) => вычитаем 1
        long total = Files.walk(root)
                .filter(Files::isDirectory)
                .count();

        System.out.println("Каталог: " + dir.getAbsolutePath());
        System.out.println("Папок верхнего уровня: " + topLevel);
        System.out.println("Папок всего (включая вложенные): " + total);
    }
}