package org.injectionguard.analysis;

import com.github.javaparser.ast.expr.MethodCallExpr;
import org.injectionguard.model.Finding;
import org.injectionguard.model.SecurityRule;
import org.injectionguard.model.SourceLocation;

import java.nio.file.Path;

public class FindingGenerator {

    public Finding generate(
            SecurityRule rule,
            MethodCallExpr sink,
            Path filePath

    ){int line=sink.getBegin()
            .map(position -> position.line)
            .orElse(-1);
        int column=sink.getBegin()
                .map(position -> position.column)
                .orElse(-1);

        SourceLocation location=new SourceLocation(
                filePath,
                line,
                column
        );
        return new Finding(
                rule.getRuleId(),
                rule.getVulnerabilityType(),
                rule.getSeverity(),
                "Potential"+rule.getName(),
                "Potential untrusted data flow reaches:"
                +sink.getNameAsString() +
                        "{"+rule.getCweId()+"}",
                location,
                "Review the source-to-sink flow and apply"
                +"content-appropriate protections."
        );

    }
}
