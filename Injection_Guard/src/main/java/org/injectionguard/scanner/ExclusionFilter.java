package org.injectionguard.scanner;

import java.nio.file.Path;
import java.util.Set;

public class ExclusionFilter {
    private final Set<String> excludeDirecctries;
    public ExclusionFilter(Set<String> excludeDirecctries){
        this.excludeDirecctries=Set.copyOf(excludeDirecctries);
    }

    public boolean shouldExcluide(Path directory){
        Path directoryName=directory.getFileName();
        if(directoryName==null){
            return false;
        }
        return excludeDirecctries.contains(
                directoryName.toString()
        );
    }
}
