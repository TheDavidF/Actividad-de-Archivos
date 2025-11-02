package com.example.Utils;

import java.io.File;

public class DirectoryValidator {
    public File validate(String path) {
        File directory = new File(path);

        if (!directory.exists()) {
            throw new IllegalArgumentException("Error: el directorio no existe.");
        }

        if (!directory.isDirectory()) {
            throw new IllegalArgumentException("Error: La ruta no es un directorio valido");
        }

        return directory;
    }
}
