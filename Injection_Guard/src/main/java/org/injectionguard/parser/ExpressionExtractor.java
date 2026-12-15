package org.injectionguard.parser;

import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.expr.BinaryExpr;
import com.github.javaparser.ast.expr.MethodCallExpr;

import java.util.List;

public class ExpressionExtractor {

    public List<BinaryExpr> extractBinaryExpression(CompilationUnit compilationUnit){
        return compilationUnit.findAll(BinaryExpr.class);
    }

    public List<MethodCallExpr>  extractMethodCalls(CompilationUnit compilationUnit){
        return compilationUnit.findAll(MethodCallExpr.class);
    }

}
