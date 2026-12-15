package org.injectionguard.analysis;

import com.github.javaparser.ast.expr.*;
import org.injectionguard.model.SecurityRule;

import javax.naming.Name;


public class TaintAnalysis {
    private final SourceDetector sourceDetector;
    public TaintAnalysis(){
        this.sourceDetector=new SourceDetector();
    }
    public boolean isTainted(
            Expression expression,
            TaintTracker tracker,
            SecurityRule rule
    ){

        //case 1: Direct source method call
        if(expression instanceof MethodCallExpr methodCall){
            if(sourceDetector.isSource(methodCall,rule)){
                return true;
            }
            //conservative propagation through method arguments
            for(Expression argument:methodCall.getArguments()){
             if(isTainted(argument,tracker,rule)){
                 return  true;
             }

            }
            return false;
        }
        //case 2: variable references
        if(expression instanceof NameExpr nameExpr){
            return tracker.isTainted(nameExpr.getNameAsString());
        }
        //case 3:
        if(expression instanceof BinaryExpr binaryExpr){
            return isTainted(
                    binaryExpr.getLeft(),
                    tracker,rule
            )|| isTainted(
                    binaryExpr.getRight(),
                    tracker,rule
            );
        }

        //case 4: Parenthasized expression
        if(expression instanceof EnclosedExpr enclosedExpr){
            return  isTainted(
                    enclosedExpr.getInner(),
                    tracker,rule
            );
        }
        //case 5: Assignment expression
        if(expression instanceof  AssignExpr assignExpr){
            return  isTainted(
                    assignExpr.getValue(),
                    tracker,rule
            );
        }
        return  false;
    }
}
