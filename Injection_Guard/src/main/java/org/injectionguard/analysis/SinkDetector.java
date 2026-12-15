package org.injectionguard.analysis;

import com.github.javaparser.ast.expr.MethodCallExpr;
import org.injectionguard.model.SecurityRule;
import org.injectionguard.model.SinkRule;

public class SinkDetector {
    public boolean isSink(
            MethodCallExpr methodCall,
            SecurityRule rule
    ){
        for(SinkRule sink:rule.getSinks()){
            if(sink.methodName().equals(methodCall.getNameAsString())){
                return true;
            }
        }
        return false;
    }
}
