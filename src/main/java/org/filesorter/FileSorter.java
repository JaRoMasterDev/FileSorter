package org.filesorter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.stream.Stream;

public class FileSorter {
    Path folder;

    public FileSorter(Path folder) {
        this.folder = folder;
    }

    void sortFiles() {
        HashSet<String> createdDirs = new HashSet<>();
        try (Stream<Path> contents = Files.list(folder)) {
            contents
                    .filter(Files::isRegularFile)
                    .forEach(path -> {
                        String fileName = path.getFileName().toString();
                        if (fileName.startsWith("."))
                            return; // Ignore hidden files

                        String filetype;
                        int dotIndex = fileName.lastIndexOf('.');
                        if (dotIndex != -1 && dotIndex < fileName.length() - 1) {
                            filetype = fileName.substring(dotIndex + 1);
                        } else {
                            filetype = "no_extension";
                        }

                        Path toSubDir = folder.resolve(filetype);
                        if (!createdDirs.contains(filetype)) {
                            if (!Files.exists(toSubDir)) {
                                try {
                                    Files.createDirectory(toSubDir);
                                } catch (IOException e) {
                                    System.err
                                            .println("Failed to create directory " + toSubDir + ": " + e.getMessage());
                                    return; // Skip this file if directory creation fails
                                }
                            }
                            createdDirs.add(filetype);
                        }

                        // Move file
                        try {
                            Path target = toSubDir.resolve(fileName);
                            System.out.println("Moving " + path + " to " + target);
                            Files.move(path, target);
                        } catch (IOException e) {
                            System.err.println("Failed to move file " + path + ": " + e.getMessage());
                        }
                    });
        } catch (IOException e) {
            throw new RuntimeException("Failed to list files in directory: " + folder, e);
        }
    }
}
