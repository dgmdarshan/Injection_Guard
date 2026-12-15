package org.injectionguard.definitions;

import org.injectionguard.model.*;

import java.util.List;

public class OSCommandInjectionRule implements SecurityRule {
    @Override
    public String getName() {
        return "OS Command Injection";
    }

    @Override
    public String getRuleId() {
        return "IG-OS-001";
    }

    @Override
    public String getCweId() {
        return "CWE-78";
    }

    @Override
    public Severity getSeverity() {
        return Severity.HIGH;
    }

    @Override
    public VulnerabilityType getVulnerabilityType() {
        return VulnerabilityType.OS_COMMAND_INJECTION;
    }

    @Override
    public List<SourceRule> getSources() {
        return List.of(
                new SourceRule(
                        "HttpServletRequest",
                        "getParameter",
                        "Untrusted request parameter"
                ),
                new SourceRule(
                        "java.util.Scanner",
                        "nextLine",
                        "Console input"
                )
        );
    }

    @Override
    public List<SinkRule> getSinks() {
        return List.of(
                new SinkRule(
                        "java.lang.Runtime",
                        ".exec",
                        "Executes operating system command"
                ),
                new SinkRule(
                        "java.lang.ProcessBuilder",
                        "start",
                        "starts operating system process"
                )
        );
    }

    @Override
    public List<SanitizerRule> getSanitizers() {
        return List.of();
    }
}
