package org.injectionguard.definitions;

import org.injectionguard.model.*;

import java.util.List;

public class SQLInjectionRule implements SecurityRule {
    @Override
    public String getName() {
        return "SQL Injection";
    }

    @Override
    public String getRuleId() {
        return "IG-SQL-001";
    }

    @Override
    public String getCweId() {
        return "CWE-89";
    }

    @Override
    public Severity getSeverity() {
        return Severity.HIGH;
    }

    @Override
    public VulnerabilityType getVulnerabilityType() {
        return VulnerabilityType.SQL_INJECTION;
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
                ),
                new SourceRule(
                        "HttpServletRequest",
                        "getQueryString",
                        "Untrusted query string"
                )
        );
    }

    @Override
    public List<SinkRule> getSinks() {
        return List.of(
                new SinkRule(
                        "java.sql.Statement",
                        "executeQuery",
                        "Executes SQL Query"
                ),
                new SinkRule(
                        "java.sql.Statement",
                        "executeUpdate",
                        "Executes SQL Update"
                ),
                new SinkRule(
                        "java.sql.Statement",
                        "executeQuery",
                        "Executes SQL Statement"
                )
        );
    }

    @Override
    public List<SanitizerRule> getSanitizers() {
        return List.of();
    }
}
