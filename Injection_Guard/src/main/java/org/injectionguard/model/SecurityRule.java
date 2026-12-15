package org.injectionguard.model;

import java.util.List;

public interface SecurityRule {

    String getName();
    String getRuleId();
    String getCweId();
    Severity getSeverity();
    VulnerabilityType getVulnerabilityType();
    List<SourceRule> getSources();
    List<SinkRule> getSinks();
    List<SanitizerRule> getSanitizers();
}
