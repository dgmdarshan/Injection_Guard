package org.injectionguard.parser;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ParseResult;
import com.github.javaparser.ParserConfiguration;
import com.github.javaparser.ast.CompilationUnit;
import org.injectionguard.model.SourceFile;

import java.io.IOException;
import java.util.Objects;

public class JavaSourceParser {
    private final JavaParser javaParser;

    public JavaSourceParser(){
        ParserConfiguration configuration=new ParserConfiguration().setLanguageLevel(
                ParserConfiguration.LanguageLevel.JAVA_17
        );
        this.javaParser=new JavaParser(configuration);
    }
    public CompilationUnit parse(SourceFile sourceFile){
        Objects.requireNonNull(sourceFile,"Source file cannot be null");
        try{
            ParseResult<CompilationUnit> result=javaParser.parse(sourceFile.path());

            if(!result.isSuccessful() ||result.getResult().isEmpty() ){
                throw new IllegalArgumentException("Unable to parse Java file:"
                +sourceFile.path()+"Problems:"+result.getProblems());
            }
            return  result.getResult().orElseThrow();
        }catch (IOException e){
            throw new IllegalArgumentException("Failed to read Java file:"+sourceFile,e);
        }
    }
}
