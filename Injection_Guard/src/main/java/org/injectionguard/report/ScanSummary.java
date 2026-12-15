package org.injectionguard.report;

import org.injectionguard.model.Finding;
import org.injectionguard.model.Severity;
import org.injectionguard.model.VulnerabilityType;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ScanSummary {
    private final List<Finding> findings;
    public ScanSummary(List<Finding> findings){
        this.findings=List.copyOf(findings);
    }
    public int getTotalFindings(){
        return findings.size();
    }
    public long getCountBySeverity(Severity severity){
        return findings.stream()
                .filter(f->f.severity()==severity)
                .count();
    }

    public Map<VulnerabilityType,Long> getFindingsByType(){
        return findings.stream()
                .collect(Collectors.groupingBy(
                        Finding::vulnerabilityType,
                        Collectors.counting()
                ));
    }

    public long getAffectedFileCount(){
        return findings.stream()
                .map(f->f.sourceLocation().filePath())
                .distinct()
                .count();
    }
}
