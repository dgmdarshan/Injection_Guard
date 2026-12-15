package org.injectionguard.model;

import java.nio.file.Path;

public record SourceLocation (
        Path filePath,
        int line,
        int column
){
}
