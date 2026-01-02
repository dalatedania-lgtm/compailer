package ast;

import ast.css.StylesheetNode;
import ast.jinjaHtml.nodes.TemplateNode;
import ast.python.ProgramNode;

/**
 * Utility class for printing Abstract Syntax Trees.
 * Provides methods to print Python, CSS, and JinjaHtml ASTs.
 */
public class ASTPrinter {

    /**
     * Prints the Python AST starting from the program node.
     *
     * @param program The root ProgramNode of the Python AST
     */
    public static void printPythonAST(ProgramNode program) {
        if (program == null) {
            System.out.println("Python AST is null");
            return;
        }
        System.out.println("\n--- Python AST ---");
        program.print("");
    }

    /**
     * Prints the CSS AST starting from the stylesheet node.
     *
     * @param stylesheet The root StylesheetNode of the CSS AST
     */
    public static void printCSSAST(StylesheetNode stylesheet) {
        if (stylesheet == null) {
            System.out.println("CSS AST is null");
            return;
        }
        System.out.println("\n--- CSS AST ---");
        stylesheet.printTree("");
    }

    /**
     * Prints the JinjaHtml AST starting from the template node.
     *
     * @param template The root TemplateNode of the JinjaHtml AST
     */
    public static void printJinjaAST(TemplateNode template) {
        if (template == null) {
            System.out.println("JinjaHtml AST is null");
            return;
        }
        System.out.println("\n--- JinjaHtml AST ---");
        template.toString();
    }
}
