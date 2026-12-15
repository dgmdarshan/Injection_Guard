package org.injectionguard.scanner;

import org.injectionguard.config.ScanConfiguration;
import org.injectionguard.model.SourceFile;

import java.io.File;
import java.util.List;

public class ProjectScanner {
    private final DirectoryValidator directoryValidator;
    public ProjectScanner(){
        this.directoryValidator=new DirectoryValidator();

    }

    public List<SourceFile> scan(ScanConfiguration configuration){
        directoryValidator.validate(
                configuration.targetDirectory()
        );
        ExclusionFilter exclusionFilter= new ExclusionFilter(
                configuration.excludedDirectories()
        );
        FileDiscovery fileDiscovery=new FileDiscovery(exclusionFilter);

        return fileDiscovery.discover(configuration.targetDirectory());

    }

}
