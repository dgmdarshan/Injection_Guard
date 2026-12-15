package org.injectionguard.model;

public record Finding(
        String ruleId,

        VulnerabilityType vulnerabilityType,
        Severity severity,
        String title,
        String description,
        SourceLocation sourceLocation,
        String remediation
) {
}
