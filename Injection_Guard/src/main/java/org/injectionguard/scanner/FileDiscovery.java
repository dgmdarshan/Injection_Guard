package org.injectionguard.scanner;

import org.injectionguard.exceptionHandler.ScannerException;
import org.injectionguard.model.SourceFile;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;

public class FileDiscovery {
    private final ExclusionFilter exclusionFilter;

    public FileDiscovery(ExclusionFilter exclusionFilter) {
        this.exclusionFilter = exclusionFilter;
    }

    public List<SourceFile> discover(Path rootDirectory) {
        List<SourceFile> sourceFiles = new ArrayList<>();
        try {
            Files.walkFileTree(
                    rootDirectory,
                    new SimpleFileVisitor<>() {
                        @Override
                        public FileVisitResult preVisitDirectory(
                                Path directory,
                                BasicFileAttributes attributes
                        ) {
                            if (!directory.equals(rootDirectory) && exclusionFilter.shouldExcluide(directory)) {
                                return FileVisitResult.SKIP_SUBTREE;
                            }
                            return FileVisitResult.CONTINUE;
                        }

                        @Override
                        public FileVisitResult visitFile(Path file, BasicFileAttributes attributes) {
                            if (attributes.isRegularFile() && file.getFileName().toString().endsWith(".java")) {
                                sourceFiles.add(new SourceFile(file, "JAVA"));
                            }
                            return FileVisitResult.CONTINUE;
                        }

                        @Override
                        public FileVisitResult visitFileFailed(Path file, IOException exception) throws IOException {
                            throw new IOException("Unable to access: " + file, exception);
                        }

                    }
            );
        } catch (IOException e) {
            throw new ScannerException(
                    "File discovery failed: " + rootDirectory, e
            );
        }
        return sourceFiles;
    }
}
