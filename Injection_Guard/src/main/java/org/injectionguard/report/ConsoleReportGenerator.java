package org.injectionguard.report;

import org.injectionguard.model.Finding;
import org.injectionguard.model.Severity;

import java.util.List;

public class ConsoleReportGenerator implements ReportGenerator{
    @Override
    public void generate(List<Finding> findings) {
        System.out.println();
        System.out.println("-----------------------------------");
        System.out.println("    Injection Guard SAST Report");
        System.out.println("-----------------------------------");

        for(Finding finding:findings){
            System.out.println();
            System.out.println("{"+
                    finding.severity()+"} "
            +finding.title());
            System.out.println("Rule:"+finding.ruleId());
            System.out.println("Type:"+finding.vulnerabilityType());
            System.out.println("File:"+finding.sourceLocation().line());
            System.out.println("Line:"+finding.sourceLocation().line());
            System.out.println("Column:"+finding.sourceLocation().column());
            System.out.println("Description:"+finding.description());
            System.out.println("Recomendation:"+finding.remediation());
            System.out.println("---------------------------------------");

        }
        ScanSummary summary=new ScanSummary(findings);
        System.out.println();
        System.out.println("-----------------SCAN SUMMARY-------------");
        System.out.println("Total Findings:"+summary.getTotalFindings());
        System.out.println("Cricital:"+summary.getCountBySeverity(Severity.CRITICAL));
        System.out.println("High:"+summary.getCountBySeverity(Severity.HIGH));
        System.out.println("Medium:"+summary.getCountBySeverity(Severity.MEDIUM));
        System.out.println("Low:"+summary.getCountBySeverity(Severity.LOW));
        System.out.println("Informational:"+summary.getCountBySeverity(Severity.INFO));

        summary.getFindingsByType().forEach((vulnerabilityType, count) -> System.out.println(vulnerabilityType+" "+count));
        System.out.println("------------------------------------------------");




    }
}
