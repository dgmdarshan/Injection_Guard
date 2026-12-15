package org.injectionguard.model;

public record SourceRule(
        String className,
        String methodName,
        String description
) {
}
