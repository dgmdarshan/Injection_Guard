package org.injectionguard.engine;

import com.github.javaparser.ast.CompilationUnit;
import com.sun.source.tree.BreakTree;
import org.injectionguard.analysis.ASTAnalyzer;
import org.injectionguard.config.ScanConfiguration;
import org.injectionguard.definitions.OSCommandInjectionRule;
import org.injectionguard.definitions.SQLInjectionRule;
import org.injectionguard.definitions.XSSRule;
import org.injectionguard.model.Finding;
import org.injectionguard.model.SecurityRule;
import org.injectionguard.model.SourceFile;
import org.injectionguard.parser.ASTExplorer;
import org.injectionguard.parser.JavaSourceParser;
import org.injectionguard.registry.RuleRegistry;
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

        RuleRegistry registry=new RuleRegistry();

        registry.register(new SQLInjectionRule());
        registry.register(new XSSRule());
        registry.register(new OSCommandInjectionRule());

        //Step 3 : Initialize parser and analyzer
        JavaSourceParser parser= new JavaSourceParser();

        ASTAnalyzer analyzer=new ASTAnalyzer();

        List<Finding>  allFindings=new ArrayList<>();

        //Step 4 : Analyze every Java file
        for(SourceFile sourceFile:sourceFiles){
            System.out.println("[SCANNING]"+sourceFile.path());

            try{
                CompilationUnit compilationUnit=parser.parse(sourceFile);

                for(SecurityRule rule:registry.getAllRules()){

                    List<Finding> findings= analyzer.analyze(compilationUnit,
                            sourceFile.path(),
                            rule);
                    allFindings.addAll(findings);
                }
            }catch (Exception e){
                System.out.println("[ERROR] Failed to scan"+sourceFile.path()+" :"+e.getMessage());
            }
        }
return allFindings;
}
}

