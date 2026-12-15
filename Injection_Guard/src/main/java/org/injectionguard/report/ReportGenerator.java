package org.injectionguard.report;

import org.injectionguard.model.Finding;

import java.util.List;

public interface ReportGenerator {
    void generate(List<Finding> findings);
}
