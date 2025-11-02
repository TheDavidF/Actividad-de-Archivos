package com.example.Services;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.example.Models.Entity;
import com.example.Models.EntityResult;

public class EntityProcessor {
    private File directory;
    private FileReaderService fileReader;
    private FileWriterService fileWriter;

    public EntityProcessor(File directory) {
        this.directory = directory;
        this.fileReader = new FileReaderService();
        this.fileWriter = new FileWriterService();
    }

    public List<EntityResult> processAll() throws IOException {
        List<EntityResult> results = new ArrayList<>();

        // 1. Find and group files
        List<File> csvFiles = fileReader.findCsvFiles(directory);

        if (csvFiles.isEmpty()) {
            System.out.println("No se encontraron archivos CSV en el directorio");
            return results;
        }

        System.out.println("Total de archivos CSV encontrados: " + csvFiles.size());

        Map<String, Entity> entities = fileReader.groupFilesByEntity(csvFiles);
        fileReader.displayEntities(entities);

        // 2. Process each entity
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              PROCESANDO ENTIDADES                       ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");

        for (Entity entity : entities.values()) {
            EntityResult result = processEntity(entity);
            results.add(result);
        }

        return results;
    }

    private EntityResult processEntity(Entity entity) {
        EntityResult result = new EntityResult(entity.getName());
        System.out.println("\nProcesando entidad: " + entity.getName());

        try {
            Set<String> uniqueLines = new LinkedHashSet<>();
            String header = null;
            int totalLinesRead = 0;

            for (File file : entity.getPhysicalFiles()) {
                System.out.println("  Leyendo: " + file.getName());

                try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                    String line;
                    boolean isFirstLine = true;

                    while ((line = br.readLine()) != null) {
                        line = line.trim();

                        if (line.isEmpty()) {
                            continue;
                        }

                        totalLinesRead++;

                        // 1. Capture header
                        if (isFirstLine && header == null) {
                            header = line;
                            isFirstLine = false;
                            continue;
                        }

                        isFirstLine = false;

                        // 2. Add line to set (duplicates automatically ignored)
                        if (!line.equals(header)) {
                            uniqueLines.add(line);
                        }
                    }
                }
            }

            // 3. Write reconstructed file
            String outputFileName = entity.getName() + "_rec.csv";
            String outputDirName = directory.getName() + "_rec";
            File outputDir = new File(directory.getParentFile(), outputDirName);
            if (!outputDir.exists()) {
                outputDir.mkdirs();
            }
            File outputFile = new File(outputDir, outputFileName);

            fileWriter.writeFile(outputFile, header, uniqueLines);

            // 4. Calculate statistics
            int duplicatesRemoved = totalLinesRead - uniqueLines.size() -
                    (header != null ? entity.getFileCount() : 0);

            result.setOutputFileName(outputFileName);
            result.setTotalLines(totalLinesRead);
            result.setUniqueLines(uniqueLines.size());
            result.setDuplicatesRemoved(duplicatesRemoved);
            result.setSuccess(true);

            System.out.println("    Archivo creado: " + outputFileName);
            System.out.println("    Total de líneas leídas: " + totalLinesRead);
            System.out.println("    Total de líneas únicas: " + uniqueLines.size());
            System.out.println("    Duplicados eliminados: " + duplicatesRemoved);

        } catch (IOException e) {
            result.setSuccess(false);
            result.setErrorMessage(e.getMessage());
            System.err.println("Error al procesar la entidad: " + e.getMessage());
        }
        return result;
    }
}
