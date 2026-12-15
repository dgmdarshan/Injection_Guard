package org.injectionguard.engine;

import org.injectionguard.config.ScanConfiguration;
import org.injectionguard.model.Finding;
import org.injectionguard.model.SourceFile;
import org.injectionguard.scanner.ProjectScanner;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class ScanEngine {

    public List<Finding> scan(Path targetPath){

        List<SourceFile> sourceFiles=new ArrayList<>();

        //step 1 : Discover Java files
        if(Files.isDirectory(targetPath)){
            ScanConfiguration configuration= new ScanConfiguration(
                    targetPath, Set.of("target","build",".git","node_modules",".idea")
            );
            ProjectScanner projectScanner=new ProjectScanner();
            sourceFiles.addAll(
                    projectScanner.scan(configuration)
            );
        } else if (Files.isRegularFile(targetPath) && targetPath.toString().endsWith(".java")) {

            sourceFiles.add(new SourceFile(targetPath,"JAVA"));
        }
        else{
            throw new IllegalArgumentException("" +
                    "Invalid Java file or project directory :"+targetPath);
        }
        System.out.println("Total java files discovered :"+sourceFiles.size());

        //Step 2 : Register security rules

        RuleRe
    }

}
