package org.injectionguard.config;

import java.nio.file.Path;
import java.util.Set;

public record ScanConfiguration(
        Path targetDirectory,
        Set<String> excludedDirectories
) {

    public ScanConfiguration{
        excludedDirectories=Set.copyOf(excludedDirectories);
    }
}
