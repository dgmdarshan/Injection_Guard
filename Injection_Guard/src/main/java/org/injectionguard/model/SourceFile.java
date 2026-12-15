package org.injectionguard.model;

import java.nio.file.Path;

public record SourceFile (
        Path path,
        String language
){
}
