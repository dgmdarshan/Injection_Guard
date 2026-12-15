package org.injectionguard.analysis;

import java.util.HashMap;
import java.util.Map;

public class TaintTracker {
    private final Map<String, Boolean> taintedVariables=new HashMap<>();

    public void markTainted(String variable){
        taintedVariables.put(variable,true);
    }
    public void markSafe(String variable){
        taintedVariables.put(variable,false);
    }

    public boolean isTainted(String variable){
        return taintedVariables.getOrDefault(variable,false);
    }
    public void clear(){
        taintedVariables.clear();
    }
}
