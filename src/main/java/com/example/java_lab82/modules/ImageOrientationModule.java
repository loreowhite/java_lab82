package com.example.java_lab82.modules;

import org.springframework.stereotype.Component;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

@Component
public class ImageOrientationModule implements FileModule {

    @Override
    public boolean supports(File file) {
        if (!file.isFile()) return false;
        String name = file.getName().toLowerCase();
        return name.endsWith(".jpg") || name.endsWith(".jpeg")
                || name.endsWith(".png") || name.endsWith(".gif")
                || name.endsWith(".bmp");
    }

    @Override
    public String name() {
        return "Изображение: ориентация/формат/размер";
    }

    @Override
    public String description() {
        return "Определяет ориентацию (портрет/альбом/квадрат), формат и размер файла";
    }

    @Override
    public void process(File file) throws Exception {
        // 1) Пытаемся загрузить изображение (для ширины/высоты)
        BufferedImage img = ImageIO.read(file);
        if (img == null) {
            System.out.println("Не удалось прочитать изображение.");
            return;
        }

        int w = img.getWidth();
        int h = img.getHeight();

        String orientation;
        if (w > h) {
            orientation = "альбомная (landscape)";
        } else if (h > w) {
            orientation = "портретная (portrait)";
        } else {
            orientation = "квадрат";
        }

        // 2) Формат по расширению
        String name = file.getName();
        String ext = "";
        int dot = name.lastIndexOf('.');
        if (dot >= 0 && dot < name.length() - 1) {
            ext = name.substring(dot + 1).toLowerCase();
        }

        // 3) Размер в КБ (округлим)
        long sizeBytes = file.length();
        long sizeKb = (sizeBytes + 1023) / 1024;

        System.out.println("Ориентация: " + orientation);
        System.out.println("Размеры: " + w + "×" + h + " px");
        System.out.println("Формат (по расширению): " + (ext.isEmpty() ? "неизвестен" : ext));
        System.out.println("Размер файла: " + sizeKb + " КБ");
    }
}