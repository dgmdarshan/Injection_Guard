package org.injectionguard.registry;

import org.injectionguard.model.SecurityRule;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RuleRegistry {

    private final List<SecurityRule> rules= new ArrayList<>();

    public void  register(SecurityRule rule){
        if(rule== null){
            throw new IllegalArgumentException("Security rule cannot be null");
        }

        boolean alreadyRegistereed=rules.stream()
                .anyMatch(existing->
                        existing.getRuleId().equals(rule.getRuleId()));

        if(alreadyRegistereed){
            throw new IllegalArgumentException("Duplicate rule id:"+rule.getRuleId());
        }
        rules.add(rule);
    }
    public  List<SecurityRule> getAllRules(){
        return List.copyOf(rules);
    }
    public Optional<SecurityRule> getRuleById(String ruleId){
        return rules.stream().filter(rule->rule.getRuleId().equals(ruleId)).findFirst();
    }
}
