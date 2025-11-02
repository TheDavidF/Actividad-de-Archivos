package com.example;

import java.io.File;
import java.util.List;
import java.util.Scanner;

import com.example.Models.EntityResult;
import com.example.Services.EntityProcessor;
import com.example.Utils.DirectoryValidator;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // 1. Read directory path
            File directory = requestDirectory(scanner);

            // 2. Process entities
            EntityProcessor processor = new EntityProcessor(directory);
            processor.processAll();

        } catch (Exception e) {
            System.err.println("\nError al procesar: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }

    private static File requestDirectory(Scanner scanner) {
        System.out.print("Ingrese el directorio: ");
        String path = scanner.nextLine().trim();

        DirectoryValidator validator = new DirectoryValidator();
        return validator.validate(path);
    }
}