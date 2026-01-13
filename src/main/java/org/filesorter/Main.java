package org.filesorter;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if(args.length <= 0) throw new IllegalArgumentException();

        Path dir = Paths.get(args[0]).toAbsolutePath().normalize();

        Scanner scanner = new Scanner(System.in);
        System.out.printf("Running this command will MOVE EVERY file inside " + dir + " to subfolders named by their file extension. Do you really want to continue? [y/N]: ", 1);
        String input = scanner.nextLine();

        if(!input.equalsIgnoreCase("y")) return;

        FileSorter sorter = new FileSorter(dir);
        sorter.sortFiles();
    }
}