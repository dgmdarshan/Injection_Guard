package org.injectionguard.parser;

import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.MethodCallExpr;

import java.util.List;

public class MethodExtractor {
    public List<MethodDeclaration> extractMethods(CompilationUnit compilationUnit){
        return compilationUnit.findAll(MethodDeclaration.class);
    }

    public  List<MethodCallExpr> methodCallExprs(CompilationUnit compilationUnit){
        return compilationUnit.findAll(MethodCallExpr.class);
    }
}
