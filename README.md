# FileSorter

FileSorter is a simple Java utility that organizes files in a directory by moving them into subfolders based on their file extensions.

## Functionality

When run, FileSorter scans a specified directory and moves every file into a subdirectory named after its extension (e.g., `example.txt` -> `txt/example.txt`, `image.png` -> `png/image.png`).

- It ignores hidden files (starting with `.`).
- It prompts for confirmation before performing any actions.

## Prerequisites

- Java Development Kit (JDK) 8 or higher.

## Building the Project

This project uses Gradle. To build the project, run:

```bash
./gradlew build
```

The compiled artifacts will be available in the `build/libs` directory.

## Running the Application

You can run the application using Gradle or by executing the built JAR file.

### Using Gradle

```bash
./gradlew run --args="<path-to-directory>"
```

Replace `<path-to-directory>` with the absolute path of the directory you want to sort.

### Using the JAR

First build the project, then run:

```bash
java -jar build/libs/FileSorter-1.0-SNAPSHOT.jar <path-to-directory>
```

(Note: Check the exact name of the JAR file in `build/libs` as it might vary based on the version in `build.gradle`).

## Usage Example

```bash
# Sort files in the current directory
./gradlew run --args="."

# Sort files in a specific directory
./gradlew run --args="/Users/username/Downloads"
```

You will be prompted to confirm the action:
```
Running this command will MOVE EVERY file inside /path/to/dir to subfolders named by their file extension. Do you really want to continue? [y/N]: 
```
Type `y` and press Enter to proceed.
