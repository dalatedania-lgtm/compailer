import Antlr4.CSSLexer;
import Antlr4.CSSParser;
import Antlr4.PythonLexer;
import Antlr4.PythonParser;
import Antlr4.JinjaHtmlLexer;
import Antlr4.JinjaHtmlParser;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

import ast.ASTPrinter;
import ast.python.ASTNode;
import ast.python.ProgramNode;
import ast.css.StylesheetNode;
import ast.jinja.TemplateNode;
import visitor.PythonASTVisitor;
import visitor.CSSASTVisitor;
import visitor.JinjaASTVisitor;
import symboltable.SymbolTable;
import symboltable.SymbolTableBuilder;

/**
 * Main compiler driver.
 * Demonstrates the complete parsing pipeline:
 * 1. Lexical Analysis (Tokens)
 * 2. Parsing (Parse Tree)
 * 3. AST Construction (using Visitors)
 * 4. Symbol Table Population
 * 5. AST Printing
 * 6. Symbol Table Printing
 */
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("╔══════════════════════════════════════════════════════════════════════╗");
            System.out.println("║           FLASK/PYTHON & CSS COMPILER - AST & SYMBOL TABLE           ║");
            System.out.println("╚══════════════════════════════════════════════════════════════════════╝");

            // ===============================
            // PYTHON FILE PROCESSING
            // ===============================
            System.out.println("\n\n▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓");
            System.out.println("                         PYTHON FILE ANALYSIS");
            System.out.println("▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓");

            // Read Python file (relative to src folder)
            String pythonFile = "C:/Users/AY/Desktop/1/Compiller/CompilerProject/src/WebApp/apps/product_display.py";
            CharStream pythonInput = CharStreams.fromFileName(pythonFile);
            System.out.println("\n📄 Source file: " + pythonFile);

            // Lexical Analysis
            PythonLexer pythonLexer = new PythonLexer(pythonInput);
            CommonTokenStream pythonTokens = new CommonTokenStream(pythonLexer);
            pythonTokens.fill();

            System.out.println("\n═══════════════════════════════════════════════════════════════════════");
            System.out.println("                         PYTHON TOKENS");
            System.out.println("═══════════════════════════════════════════════════════════════════════");
            for (Token token : pythonTokens.getTokens()) {
                String tokenName = pythonLexer.getVocabulary().getSymbolicName(token.getType());
                if (tokenName != null && !tokenName.equals("NEWLINE") && !tokenName.equals("WS")) {
                    System.out.println(String.format("  Token: %-20s | Type: %-15s | Line: %3d | Pos: %2d",
                            truncate(token.getText(), 20), tokenName, token.getLine(), token.getCharPositionInLine()));
                }
            }

            // Parsing
            PythonParser pythonParser = new PythonParser(pythonTokens);
            ParseTree pythonParseTree = pythonParser.program();

            System.out.println("\n═══════════════════════════════════════════════════════════════════════");
            System.out.println("                         PYTHON PARSE TREE");
            System.out.println("═══════════════════════════════════════════════════════════════════════");
            System.out.println(pythonParseTree.toStringTree(pythonParser));

            // Build AST using Visitor
            System.out.println("\n═══════════════════════════════════════════════════════════════════════");
            System.out.println("                    BUILDING PYTHON AST (Visitor Pattern)");
            System.out.println("═══════════════════════════════════════════════════════════════════════");
            PythonASTVisitor pythonVisitor = new PythonASTVisitor();
            ProgramNode pythonAST = (ProgramNode) pythonVisitor.visit(pythonParseTree);

            // Print AST
            ASTPrinter.printPythonAST(pythonAST);

            // Build Symbol Table
            System.out.println("\n═══════════════════════════════════════════════════════════════════════");
            System.out.println("                    BUILDING SYMBOL TABLE");
            System.out.println("═══════════════════════════════════════════════════════════════════════");
            SymbolTable pythonSymbolTable = new SymbolTable();
            SymbolTableBuilder.buildFromPythonAST(pythonAST, pythonSymbolTable);

            // Print Symbol Table
            pythonSymbolTable.printTable();

            // ===============================
            // CSS FILE PROCESSING
            // ===============================
            System.out.println("\n\n▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓");
            System.out.println("                         CSS FILE ANALYSIS");
            System.out.println("▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓");

            // Read CSS file
            String cssFile = "C:/Users/AY/Desktop/1/Compiller/CompilerProject/src/WebApp/static/style.css";
            CharStream cssInput = CharStreams.fromFileName(cssFile);
            System.out.println("\n📄 Source file: " + cssFile);

            // Lexical Analysis
            CSSLexer cssLexer = new CSSLexer(cssInput);
            CommonTokenStream cssTokens = new CommonTokenStream(cssLexer);
            cssTokens.fill();

            System.out.println("\n═══════════════════════════════════════════════════════════════════════");
            System.out.println("                         CSS TOKENS");
            System.out.println("═══════════════════════════════════════════════════════════════════════");
            for (Token token : cssTokens.getTokens()) {
                String tokenName = cssLexer.getVocabulary().getSymbolicName(token.getType());
                if (tokenName != null) {
                    System.out.println(String.format("  Token: %-20s | Type: %-15s | Line: %3d | Pos: %2d",
                            truncate(token.getText(), 20), tokenName, token.getLine(), token.getCharPositionInLine()));
                }
            }

            // Parsing
            CSSParser cssParser = new CSSParser(cssTokens);
            ParseTree cssParseTree = cssParser.stylesheet();

            System.out.println("\n═══════════════════════════════════════════════════════════════════════");
            System.out.println("                         CSS PARSE TREE");
            System.out.println("═══════════════════════════════════════════════════════════════════════");
            System.out.println(cssParseTree.toStringTree(cssParser));

            // Build AST using Visitor
            System.out.println("\n═══════════════════════════════════════════════════════════════════════");
            System.out.println("                    BUILDING CSS AST (Visitor Pattern)");
            System.out.println("═══════════════════════════════════════════════════════════════════════");
            CSSASTVisitor cssVisitor = new CSSASTVisitor();
            StylesheetNode cssAST = (StylesheetNode) cssVisitor.visit(cssParseTree);

            // Print CSS AST
            ASTPrinter.printCSSAST(cssAST);

            // ===============================
            // JINJA HTML FILE PROCESSING
            // ===============================
            System.out.println("\n\n▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓");
            System.out.println("                       JINJA HTML FILE ANALYSIS");
            System.out.println("▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓");

            // Read Jinja HTML file
            String jinjaFile = "C:/Users/AY/Desktop/1/Compiller/CompilerProject/src/WebApp/templates/products.html";
            CharStream jinjaInput = CharStreams.fromFileName(jinjaFile);
            System.out.println("\n📄 Source file: " + jinjaFile);

            // Lexical Analysis
            JinjaHtmlLexer jinjaLexer = new JinjaHtmlLexer(jinjaInput);
            CommonTokenStream jinjaTokens = new CommonTokenStream(jinjaLexer);
            jinjaTokens.fill();

            System.out.println("\n═══════════════════════════════════════════════════════════════════════");
            System.out.println("                       JINJA HTML TOKENS");
            System.out.println("═══════════════════════════════════════════════════════════════════════");
            for (Token token : jinjaTokens.getTokens()) {
                String tokenName = jinjaLexer.getVocabulary().getSymbolicName(token.getType());
                if (tokenName != null && !tokenName.equals("WS")) {
                    System.out.println(String.format("  Token: %-20s | Type: %-15s | Line: %3d | Pos: %2d",
                            truncate(token.getText(), 20), tokenName, token.getLine(), token.getCharPositionInLine()));
                }
            }

            // Parsing
            JinjaHtmlParser jinjaParser = new JinjaHtmlParser(jinjaTokens);
            ParseTree jinjaParseTree = jinjaParser.template();

            System.out.println("\n═══════════════════════════════════════════════════════════════════════");
            System.out.println("                       JINJA HTML PARSE TREE");
            System.out.println("═══════════════════════════════════════════════════════════════════════");
            System.out.println(jinjaParseTree.toStringTree(jinjaParser));

            // Build AST using Visitor
            System.out.println("\n═══════════════════════════════════════════════════════════════════════");
            System.out.println("                  BUILDING JINJA HTML AST (Visitor Pattern)");
            System.out.println("═══════════════════════════════════════════════════════════════════════");
            JinjaASTVisitor jinjaVisitor = new JinjaASTVisitor();
            TemplateNode jinjaAST = (TemplateNode) jinjaVisitor.visit(jinjaParseTree);

            // Print Jinja AST
            ASTPrinter.printJinjaAST(jinjaAST);

            // Summary
            System.out.println("\n\n╔══════════════════════════════════════════════════════════════════════╗");
            System.out.println("║                         COMPILATION COMPLETE                          ║");
            System.out.println("╚══════════════════════════════════════════════════════════════════════╝");
            System.out.println("✓ Python AST built successfully");
            System.out.println("✓ CSS AST built successfully");
            System.out.println("✓ JinjaHtml AST built successfully");
            System.out.println("✓ Symbol Table populated");
            pythonSymbolTable.printSummary();

        } catch (Exception e) {
            System.err.println("❌ Error during compilation:");
            e.printStackTrace();
        }
    }

    /**
     * Helper method to truncate long strings for display.
     */
    private static String truncate(String text, int maxLength) {
        if (text == null)
            return "";
        text = text.replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
        if (text.length() > maxLength) {
            return text.substring(0, maxLength - 3) + "...";
        }
        return text;
    }
}
