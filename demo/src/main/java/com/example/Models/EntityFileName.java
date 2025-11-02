package com.example.Models;

import java.io.File;

public class EntityFileName {
    public final boolean IsValid;
    public final String FileName;
    public final int Order;
    public final String OriginalFileName;
    private File file;

    public EntityFileName(boolean isValid, String text, int order, String originalFileName) {
        this.IsValid = isValid;
        this.FileName = text;
        this.Order = order;
        this.OriginalFileName = originalFileName;
    }

    public File getFile() {
        return file;
    }

    public void setFile(File file) {
        this.file = file;
    }

}
