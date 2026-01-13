package org.filesorter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FileSorterTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldSortFilesByExtension() throws IOException {
        // Given
        Path textFile = Files.createFile(tempDir.resolve("document.txt"));
        Path imageFile = Files.createFile(tempDir.resolve("image.png"));

        // When
        new FileSorter(tempDir).sortFiles();

        // Then
        assertTrue(Files.exists(tempDir.resolve("txt/document.txt")));
        assertTrue(Files.exists(tempDir.resolve("png/image.png")));
        assertFalse(Files.exists(textFile));
    }

    @Test
    void shouldHandleFilesWithoutExtension() throws IOException {
        // Given
        Path makefile = Files.createFile(tempDir.resolve("Makefile"));

        // When
        new FileSorter(tempDir).sortFiles();

        // Then
        assertTrue(Files.exists(tempDir.resolve("no_extension/Makefile")));
    }

    @Test
    void shouldIgnoreHiddenFiles() throws IOException {
        // Given
        Path hiddenFile = Files.createFile(tempDir.resolve(".gitkeep"));

        // When
        new FileSorter(tempDir).sortFiles();

        // Then
        assertTrue(Files.exists(tempDir.resolve(".gitkeep")));
        assertFalse(Files.exists(tempDir.resolve("gitkeep/.gitkeep"))); // Should not move
    }

    @Test
    void shouldHandleMultipleDots() throws IOException {
        // Given
        Path archive = Files.createFile(tempDir.resolve("archive.tar.gz"));

        // When
        new FileSorter(tempDir).sortFiles();

        // Then
        // Our logic takes everything after the last dot
        assertTrue(Files.exists(tempDir.resolve("gz/archive.tar.gz")));
    }
}
