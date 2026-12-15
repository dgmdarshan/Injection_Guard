package org.injectionguard.parser;

import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.Node;

public class ASTExplorer {
    public void explore(CompilationUnit compilationUnit){
        printNode(compilationUnit,0);
    }

    private void printNode(Node node, int depth){
        String indentation=" ".repeat(depth);
        System.out.println(
                indentation+node.getClass().getSimpleName()
        );
        for(Node child:node.getChildNodes()){
            printNode(child,depth+1);
        }
    }
}
