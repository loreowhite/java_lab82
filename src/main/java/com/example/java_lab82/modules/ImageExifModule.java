package com.example.java_lab82.modules;

import com.drew.imaging.ImageMetadataReader;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.Tag;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class ImageExifModule implements FileModule {

    @Override
    public boolean supports(File file) {
        if (!file.isFile()) return false;
        String name = file.getName().toLowerCase();
        // EXIF чаще встречается у JPEG, иногда у PNG; для простоты поддержим jpg/jpeg/png
        return name.endsWith(".jpg") || name.endsWith(".jpeg") || name.endsWith(".png");
    }

    @Override
    public String name() {
        return "Изображение: EXIF-информация";
    }

    @Override
    public String description() {
        return "Показывает базовые EXIF-данные (камера, модель, дата и др.)";
    }

    @Override
    public void process(File file) throws Exception {
        Metadata metadata = ImageMetadataReader.readMetadata(file);

        // Выведем несколько наиболее полезных тегов, если они есть.
        String cameraMake = getTag(metadata, "Make");
        String cameraModel = getTag(metadata, "Model");
        String dateTime = getTag(metadata, "Date/Time Original");
        if (dateTime == null) dateTime = getTag(metadata, "Date/Time");

        System.out.println("EXIF:");
        System.out.println("  Производитель камеры: " + (cameraMake != null ? cameraMake : "—"));
        System.out.println("  Модель камеры:        " + (cameraModel != null ? cameraModel : "—"));
        System.out.println("  Дата/время съёмки:    " + (dateTime != null ? dateTime : "—"));

         for (Directory directory : metadata.getDirectories()) {
             for (Tag tag : directory.getTags()) {
                 System.out.println(directory.getName() + " - " + tag.getTagName() + " = " + tag.getDescription());
             }
         }
    }

    private String getTag(Metadata metadata, String tagName) {
        for (Directory directory : metadata.getDirectories()) {
            for (Tag tag : directory.getTags()) {
                if (tag.getTagName().equalsIgnoreCase(tagName)) {
                    return tag.getDescription();
                }
            }
        }
        return null;
    }
}