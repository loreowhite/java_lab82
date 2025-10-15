package com.example.java_lab82.modules;

import org.springframework.stereotype.Component;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

@Component
public class ImageSizeModule implements FileModule {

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
        return "Изображение: размер (ширина×высота)";
    }

    @Override
    public String description() {
        return "Показывает размеры изображения (pixels)";
    }

    @Override
    public void process(File file) throws Exception {
        BufferedImage img = ImageIO.read(file);
        if (img == null) {
            System.out.println("Не удалось прочитать изображение (возможно, неподдерживаемый формат).");
            return;
        }
        System.out.println("Ширина: " + img.getWidth() + " px");
        System.out.println("Высота: " + img.getHeight() + " px");
    }
}