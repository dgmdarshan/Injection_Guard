package org.injectionguard.definitions;

import org.injectionguard.model.*;

import java.util.List;

public class XSSRule implements SecurityRule {
    @Override
    public String getName() {
        return "Refelected Cross-Site Scripting";
    }

    @Override
    public String getRuleId() {
        return "IG-XSS-001";
    }

    @Override
    public String getCweId() {
        return "CWE-79";
    }

    @Override
    public Severity getSeverity() {
        return Severity.HIGH;
    }

    @Override
    public VulnerabilityType getVulnerabilityType() {
        return VulnerabilityType.REFELECTED_XSS;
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
                        "HttpServletRequest",
                        "getHeader",
                        "Untrusted HTTP Header"
                )
        );
    }

    @Override
    public List<SinkRule> getSinks() {
        return List.of(
                new SinkRule(
                        "java.io.PrintWriter",
                        "write",
                        "Writes data to output"
                ),
                new SinkRule(
                        "java.io.PrintWriter",
                        "print",
                        "Prints data to output"
                ),new SinkRule(
                        "java.io.PrintWriter",
                        "println",
                        "Prints data to output"
                )
        );
    }

    @Override
    public List<SanitizerRule> getSanitizers() {
        return List.of(
                new SanitizerRule(
                        "org.owasp.encoder.Encoder",
                        "forHtml",
                        VulnerabilityType.REFELECTED_XSS,
                        "HTML text-content encoding"
                )
        );
    }
}
