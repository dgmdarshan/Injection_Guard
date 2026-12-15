package org.injectionguard.model;

public record SanitizerRule (
        String className,
        String methodName,
        VulnerabilityType vulnerabilityType,
        String description

){
}
