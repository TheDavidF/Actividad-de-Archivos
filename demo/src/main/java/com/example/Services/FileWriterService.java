package com.example.Services;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Set;

public class FileWriterService {
    public void writeFile(File outputFile, String header, Set<String> uniqueLines)
            throws IOException {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))) {
            // Write header if exists
            if (header != null) {
                bw.write(header);
                bw.newLine();
            }

            // Write unique lines
            for (String line : uniqueLines) {
                bw.write(line);
                bw.newLine();
            }
        }
    }
}
