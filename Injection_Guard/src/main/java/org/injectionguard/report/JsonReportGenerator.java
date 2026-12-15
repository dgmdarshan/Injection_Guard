package org.injectionguard.report;

import org.injectionguard.model.Finding;
import org.injectionguard.model.Severity;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class JsonReportGenerator implements ReportGenerator {
    private final Path outputPath;

    public JsonReportGenerator(Path outputPath) {
        this.outputPath = outputPath;
    }

    @Override
    public void generate(List<Finding> findings) {
        ScanSummary summary = new ScanSummary(findings);
        StringBuilder json = new StringBuilder();

        json.append("{\n");
        json.append(" \"tool\": \"InjectionGuard\",\n");
        json.append("  \"version\": \"1.0\",\n");

        json.append(" \"summary\": {\n}");
        json.append("  \"totalFindings\" :")
                .append(summary.getTotalFindings()).append(",\n");

        json.append("  \"critical\": ")
                .append(summary.getCountBySeverity(Severity.CRITICAL));

        json.append("  \"high\": ")
                .append(summary.getCountBySeverity(Severity.HIGH));

        json.append("  \"medium\": ")
                .append(summary.getCountBySeverity(Severity.MEDIUM));

        json.append("  \"low\": ")
                .append(summary.getCountBySeverity(Severity.LOW));

        json.append("  \"informational\": ")
                .append(summary.getCountBySeverity(Severity.INFO));

        json.append("  \"affectedFiles\": ")
                .append(summary.getAffectedFileCount()).append("\n");

        json.append("  },\n");

        json.append("  \"findings\":[\n");

        for (int i = 0; i < findings.size(); i++) {
            Finding finding = findings.get(i);

            json.append("   {\n");

            json.append("   \"ruleId\":\"")
                    .append(escape(finding.ruleId()))
                    .append("\",\n");

            json.append("   \"type\":\"")
                    .append(finding.vulnerabilityType())
                    .append("\",\n");

            json.append("   \"severity\":\"")
                    .append(finding.severity())
                    .append("\",\n");

            json.append("   \"title\":\"")
                    .append(finding.title())
                    .append("\",\n");

            json.append("   \"description\":\"")
                    .append(finding.description())
                    .append("\",\n");
            json.append("   \"file\":\"")
                    .append(finding.sourceLocation().filePath().toString())
                    .append("\",\n");

            json.append("   \"Line\":\"")
                    .append(finding.sourceLocation().line())
                    .append("\",\n");


            json.append("   \"Column\":\"")
                    .append(finding.sourceLocation().column())
                    .append("\",\n");
            json.append("   \"recomendation\":\"")
                    .append(finding.remediation())
                    .append("\",\n");

            json.append("     }");

            if (i < findings.size() - 1) {
                json.append(",");
            }

            json.append(" ]\n");
            json.append("}\n");

            try {
                Path parent = outputPath.toAbsolutePath().getParent();

                if (parent != null) {
                    Files.createDirectories(parent);
                }
                Files.writeString(
                        outputPath,
                        json.toString(),
                        StandardCharsets.UTF_8
                );
                System.out.println("JSON report generated: " + outputPath.toAbsolutePath());
            } catch (IOException e) {
                ;
                throw new IllegalArgumentException("Failed to generate JSON report,", e);

            }

        }

    }

    private String escape(String value){
        if(value ==null){
            return "";

        }
        StringBuilder result=new StringBuilder();
        for(char ch:value.toCharArray()){

            switch(ch){
                case '"'->result.append("\\\"");
                case '\\'->result.append("\\\\");
                case '\n'->result.append("\\n");
                case '\r'->result.append("\\r");
                case '\t'->result.append("\\t");
                default -> {
                    if(ch<0x20){
                        result.append(String.format("\\u%04x",(int) ch));
                    }else{
                        result.append(ch);
                    }
                }

            }
        }
        return result.toString();
    }
}
