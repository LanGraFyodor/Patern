package org.example.service.transfer;

public enum EntityFile {
    ACCOUNTS("accounts"),
    CATEGORIES("categories"),
    OPERATIONS("operations");

    private final String baseName;

    EntityFile(String baseName) {
        this.baseName = baseName;
    }

    public String fileName(String extension) {
        return baseName + "." + extension;
    }
}
