package com.example.Models;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Entity {
    private String name;
    private List<EntityFileName> files;

    public Entity(String name) {
        this.name = name;
        this.files = new ArrayList<>();
    }

    public List<File> getPhysicalFiles() {
        List<File> physicalFiles = new ArrayList<>();
        for (EntityFileName ef : files) {
            physicalFiles.add(ef.getFile());
        }
        return physicalFiles;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<EntityFileName> getFiles() {
        return files;
    }

    public void addFile(EntityFileName file) {
        this.files.add(file);
    }

    public int getFileCount() {
        return files.size();
    }

    public void sortFilesBySequence() {
        files.sort((a, b) -> {
            return Integer.compare(a.Order, b.Order);
        });
    }
}
