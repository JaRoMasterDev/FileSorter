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
        try(Stream<Path> contents = Files.list(folder)) {
            int count = 0;
            contents
                    .filter(Files::isRegularFile)
                    .forEach(path -> {
                        if(path.getFileName().toString().startsWith(".")) return; // Ignore hidden files

                        String[] parts = path.toString().split("\\.");
                        String filetype = parts[parts.length-1];
                        Path toSubDir = folder.resolve(filetype);
                        if(!createdDirs.contains(filetype)) {
                            if(!Files.exists(toSubDir)) {
                                try {
                                    Files.createDirectory(toSubDir);
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                            createdDirs.add(filetype);
                        }

                        // Move file
                        try {
                            Path target = toSubDir.resolve(path.getFileName());
                            System.out.println("Moving " + path + " to " + target);
                            Files.move(path, target);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
