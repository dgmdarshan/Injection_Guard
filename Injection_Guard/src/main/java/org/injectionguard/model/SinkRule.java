package org.injectionguard.model;

public record SinkRule(
        String className,
        String methodName,
        String description
) {
}
