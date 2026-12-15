package org.injectionguard.parser;

import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.VariableDeclarator;
import com.github.javaparser.ast.expr.AssignExpr;

import java.util.List;

public class VariableExtractor {
    public List<VariableDeclarator> extractVaribales(CompilationUnit compilationUnit){
        return compilationUnit.findAll(VariableDeclarator.class);
    }

    public  List<AssignExpr> extractAssignments(CompilationUnit compilationUnit){
        return compilationUnit.findAll(AssignExpr.class);
    }
}
