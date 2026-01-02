package symboltable;

import ast.python.*;
import java.util.List;
import java.lang.reflect.Field;

/**
 * Builds a symbol table by traversing the AST.
 * Extracts function definitions, variable assignments, imports, and globals.
 */
public class SymbolTableBuilder {

    /**
     * Builds a symbol table from a Python AST.
     * 
     * @param program     The root ProgramNode of the AST
     * @param symbolTable The symbol table to populate
     */
    public static void buildFromPythonAST(ProgramNode program, SymbolTable symbolTable) {
        if (program == null)
            return;

        try {
            // Access the statements field using reflection
            Field statementsField = ProgramNode.class.getDeclaredField("statements");
            statementsField.setAccessible(true);
            @SuppressWarnings("unchecked")
            List<ASTNode> statements = (List<ASTNode>) statementsField.get(program);

            if (statements != null) {
                for (ASTNode stmt : statements) {
                    processStatement(stmt, symbolTable);
                }
            }
        } catch (Exception e) {
            System.err.println("Error building symbol table: " + e.getMessage());
        }
    }

    /**
     * Processes a statement and extracts symbols.
     */
    private static void processStatement(ASTNode node, SymbolTable symbolTable) {
        if (node == null)
            return;

        try {
            if (node instanceof ImportNode) {
                processImport((ImportNode) node, symbolTable);
            } else if (node instanceof AssignmentNode) {
                processAssignment((AssignmentNode) node, symbolTable);
            } else if (node instanceof FunctionDefNode) {
                processFunctionDef((FunctionDefNode) node, symbolTable);
            } else if (node instanceof GlobalNode) {
                processGlobal((GlobalNode) node, symbolTable);
            } else if (node instanceof DecoratorNode) {
                processDecorator((DecoratorNode) node, symbolTable);
            }
        } catch (Exception e) {
            // Continue processing other statements
        }
    }

    /**
     * Processes import statements.
     */
    private static void processImport(ImportNode node, SymbolTable symbolTable) {
        try {
            Field moduleField = ImportNode.class.getDeclaredField("module");
            Field identifiersField = ImportNode.class.getDeclaredField("identifiers");
            Field lineField = ASTNode.class.getDeclaredField("lineNumber");

            moduleField.setAccessible(true);
            identifiersField.setAccessible(true);
            lineField.setAccessible(true);

            String module = (String) moduleField.get(node);
            @SuppressWarnings("unchecked")
            List<String> identifiers = (List<String>) identifiersField.get(node);
            int line = (int) lineField.get(node);

            // Add each imported identifier as a symbol
            for (String id : identifiers) {
                symbolTable.define(id, "import", "from " + module, line);
            }
        } catch (Exception e) {
            // Skip on error
        }
    }

    /**
     * Processes assignment statements.
     */
    private static void processAssignment(AssignmentNode node, SymbolTable symbolTable) {
        try {
            Field variableField = AssignmentNode.class.getDeclaredField("variable");
            Field lineField = ASTNode.class.getDeclaredField("lineNumber");

            variableField.setAccessible(true);
            lineField.setAccessible(true);

            String variable = (String) variableField.get(node);
            int line = (int) lineField.get(node);

            symbolTable.define(variable, "variable", line);
        } catch (Exception e) {
            // Skip on error
        }
    }

    /**
     * Processes function definitions.
     */
    private static void processFunctionDef(FunctionDefNode node, SymbolTable symbolTable) {
        try {
            Field nameField = FunctionDefNode.class.getDeclaredField("name");
            Field paramsField = FunctionDefNode.class.getDeclaredField("params");
            Field bodyField = FunctionDefNode.class.getDeclaredField("body");
            Field lineField = ASTNode.class.getDeclaredField("lineNumber");

            nameField.setAccessible(true);
            paramsField.setAccessible(true);
            bodyField.setAccessible(true);
            lineField.setAccessible(true);

            String name = (String) nameField.get(node);
            @SuppressWarnings("unchecked")
            List<String> params = (List<String>) paramsField.get(node);
            @SuppressWarnings("unchecked")
            List<ASTNode> body = (List<ASTNode>) bodyField.get(node);
            int line = (int) lineField.get(node);

            // Define the function in current scope
            symbolTable.define(name, "function", line);

            // Enter function scope
            symbolTable.enterScope("function:" + name);

            // Add parameters as symbols
            for (String param : params) {
                symbolTable.define(param, "parameter", line);
            }

            // Process function body
            for (ASTNode stmt : body) {
                processStatement(stmt, symbolTable);
            }

            // Exit function scope
            symbolTable.exitScope();

        } catch (Exception e) {
            // Skip on error
        }
    }

    /**
     * Processes global statements.
     */
    private static void processGlobal(GlobalNode node, SymbolTable symbolTable) {
        try {
            Field variableField = GlobalNode.class.getDeclaredField("variable");
            Field lineField = ASTNode.class.getDeclaredField("lineNumber");

            variableField.setAccessible(true);
            lineField.setAccessible(true);

            String variable = (String) variableField.get(node);
            int line = (int) lineField.get(node);

            // Global declarations reference existing globals
            symbolTable.define(variable, "global", line);
        } catch (Exception e) {
            // Skip on error
        }
    }

    /**
     * Processes decorator nodes.
     */
    private static void processDecorator(DecoratorNode node, SymbolTable symbolTable) {
        // Decorators don't define new symbols, they modify existing ones
        // We could track decorator usage here if needed
    }
}
