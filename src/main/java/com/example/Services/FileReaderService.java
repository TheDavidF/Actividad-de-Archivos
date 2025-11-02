package com.example.Services;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.example.Models.Entity;
import com.example.Utils.EntityExtractor;

public class FileReaderService {
    public List<File> findCsvFiles(File directory) {
        List<File> csvFiles = new ArrayList<>();
        File[] files = directory.listFiles((dir, name) -> name.toLowerCase().endsWith(".csv") && name.contains("_"));
        if (files != null) {
            for (File file : files) {
                csvFiles.add(file);
            }
        }
        return csvFiles;
    }

    public Map<String, Entity> groupFilesByEntity(List<File> files) {
        Map<String, Entity> entitiesMap = new HashMap<>();

        // 1. Group files by entity name
        for (File file : files) {
            var cleanedFile = EntityExtractor.extractEntityName(file.getName());
            if (cleanedFile.IsValid) {
                Entity entity = entitiesMap.get(cleanedFile.FileName);
                if (entity == null) {
                    entity = new Entity(cleanedFile.FileName);
                    entitiesMap.put(cleanedFile.FileName, entity);
                }
                cleanedFile.setFile(file);
                entity.addFile(cleanedFile);
            } else {
                System.out.printf("Archivo %s no cumple con el formato esperado y sera ignorado.%n", file.getName());
            }
        }

        // 2. Sort files by sequence for each entity
        for (Entity entity : entitiesMap.values()) {
            entity.sortFilesBySequence();
        }

        return entitiesMap;
    }

    public void displayEntities(Map<String, Entity> entities) {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              ENTIDADES ENCONTRADAS                     ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");

        for (Entity entity : entities.values()) {
            System.out.printf("- %s (%d files)%n",
                    entity.getName(), entity.getFileCount());
        }
    }
}
