package com.example.Models;

public class EntityResult {
    private String entityName;
    private String outputFileName;
    private int totalLines;
    private int uniqueLines;
    private int duplicatesRemoved;
    private boolean success;
    private String errorMessage;

    public EntityResult(String entityName) {
        this.entityName = entityName;
        this.success = true;
    }

    public String getEntityName() {
        return entityName;
    }

    public void setEntityName(String entityName) {
        this.entityName = entityName;
    }

    public String getOutputFileName() {
        return outputFileName;
    }

    public void setOutputFileName(String outputFileName) {
        this.outputFileName = outputFileName;
    }

    public int getTotalLines() {
        return totalLines;
    }

    public void setTotalLines(int totalLines) {
        this.totalLines = totalLines;
    }

    public int getUniqueLines() {
        return uniqueLines;
    }

    public void setUniqueLines(int uniqueLines) {
        this.uniqueLines = uniqueLines;
    }

    public int getDuplicatesRemoved() {
        return duplicatesRemoved;
    }

    public void setDuplicatesRemoved(int duplicatesRemoved) {
        this.duplicatesRemoved = duplicatesRemoved;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

}
