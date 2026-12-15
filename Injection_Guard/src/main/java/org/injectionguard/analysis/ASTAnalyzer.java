package org.injectionguard.analysis;

import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.body.VariableDeclarator;
import com.github.javaparser.ast.expr.AssignExpr;
import com.github.javaparser.ast.expr.Expression;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.expr.NameExpr;
import org.injectionguard.model.Finding;
import org.injectionguard.model.SecurityRule;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ASTAnalyzer {

    private final TaintAnalysis taintAnalysis =new TaintAnalysis();
    private final SinkDetector sinkDetector=new SinkDetector();

    private final FindingGenerator findingGenerator=new FindingGenerator();

    public List<Finding> analyze(
            CompilationUnit compilationUnit,
            Path filePath,
            SecurityRule rule
    ) {
        List<Finding> findings = new ArrayList<>();
        for (MethodDeclaration method :
                compilationUnit.findAll(MethodDeclaration.class)) {
            TaintTracker tracker = new TaintTracker();
            if (method.getBody().isEmpty()) {
                continue;
            }
            List<Node> releventNodes = new ArrayList<>();
            releventNodes.addAll(
                    method.getBody().get().findAll(VariableDeclarator.class)
            );
            releventNodes.addAll(
                    method.getBody().get().findAll(AssignExpr.class)
            );
            releventNodes.addAll(
                    method.getBody().get().findAll(MethodDeclaration.class)
            );
            releventNodes.sort((a, b) -> {
                int lineA = a.getBegin()
                        .map(position -> position.line)
                        .orElse(Integer.MAX_VALUE);
                int lineB = b.getBegin()
                        .map(position -> position.line)
                        .orElse(Integer.MAX_VALUE);
                int lineCompare = Integer.compare(lineA, lineB);
                if (lineCompare != 0) {
                    return lineCompare;
                }
                int columnA = a.getBegin()
                        .map(position -> position.column)
                        .orElse(Integer.MAX_VALUE);
                int columnB = b.getBegin()
                        .map(position -> position.column)
                        .orElse(Integer.MAX_VALUE);
                return Integer.compare(columnA, columnB);

            });

            for (Node node : releventNodes) {
                //Handles variable declarations
                if (node instanceof VariableDeclarator variable) {
                    boolean tainted = variable.getInitializer()
                            .map(expression -> taintAnalysis.isTainted(expression, tracker, rule))
                            .orElse(false);

                    if (tainted) {
                        tracker.marktainted(variable.getNameAsString());
                    } else {
                        tracker, marktainted(variable.getNameAsString());
                    }

                }
                //Handle assignments
                if (node instanceof AssignExpr assignment) {
                    if (assignment.getTarget() instanceof NameExpr target) {
                        boolean tainted = taintAnalysis.isTainted(
                                assignment.getValue(),
                                tracker,
                                rule
                        );
                        if (tainted) {
                            tracker.markTainted(target.getNameAsString());
                        } else {
                            tracker.markTainted(target.getNameAsString());
                        }
                    }
                }
                //Handles sink rule
                if(node instanceof MethodCallExpr methodCall){
                    if(!sinkDetctor.isSink(methodCall , rule)){
                        continue;
                    }
                    boolean taintedArgument=false;
                    for(Expression argument :methodCall.getArguments()){
                        if(taintAnalyzer.isTainted(
                                argument,
                                tracker,
                                rule
                        )){
                            taintedArgument=true;
                            break;
                        }
                    }
                    if(taintedArgument){
                        findings.add(
                                findingGenerator.generate(
                                        rule,
                                        methodCall,
                                        filePath
                                )
                        );
                    }
                }

            }
        }
        return  findings;
    }
}
