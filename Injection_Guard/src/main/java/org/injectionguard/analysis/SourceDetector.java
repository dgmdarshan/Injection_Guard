package org.injectionguard.analysis;

import com.github.javaparser.ast.expr.MethodCallExpr;
import org.injectionguard.model.SecurityRule;
import org.injectionguard.model.SourceRule;

public class SourceDetector {
    public boolean isSource(
            MethodCallExpr methodCall,
            SecurityRule rule
    ){
        for(SourceRule source:rule.getSources()){
            if(source.methodName().equals(
                    methodCall.getNameAsString()
            )){
                return true;

            }
        }
        return false;
    }
}
