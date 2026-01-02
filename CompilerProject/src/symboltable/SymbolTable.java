package symboltable;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * Symbol Table Manager.
 * Manages scopes and symbols throughout the program.
 * Provides helper methods for scope management and symbol operations.
 */
public class SymbolTable {
    private final Scope globalScope;
    private Scope currentScope;
    private final List<Scope> allScopes;
    private final Stack<Scope> scopeStack;

    public SymbolTable() {
        this.globalScope = new Scope("global", null);
        this.currentScope = globalScope;
        this.allScopes = new ArrayList<>();
        this.scopeStack = new Stack<>();

        allScopes.add(globalScope);
        scopeStack.push(globalScope);
    }

    // ==================== Scope Management ====================

    /**
     * Enters a new scope with the given name.
     * Creates a new scope with current scope as parent.
     * 
     * @param scopeName The name of the new scope
     */
    public void enterScope(String scopeName) {
        Scope newScope = new Scope(scopeName, currentScope);
        allScopes.add(newScope);
        scopeStack.push(newScope);
        currentScope = newScope;
    }

    /**
     * Exits the current scope and returns to the enclosing scope.
     * 
     * @return The scope that was exited
     */
    public Scope exitScope() {
        if (scopeStack.size() > 1) {
            Scope exitedScope = scopeStack.pop();
            currentScope = scopeStack.peek();
            return exitedScope;
        }
        return null; // Cannot exit global scope
    }

    /**
     * Gets the current scope.
     */
    public Scope getCurrentScope() {
        return currentScope;
    }

    /**
     * Gets the global scope.
     */
    public Scope getGlobalScope() {
        return globalScope;
    }

    /**
     * Gets the current scope name.
     */
    public String getCurrentScopeName() {
        return currentScope.getScopeName();
    }

    // ==================== Symbol Operations ====================

    /**
     * Defines a new symbol in the current scope.
     * 
     * @param name       The symbol name
     * @param type       The symbol type (function, variable, import, etc.)
     * @param lineNumber The line number where the symbol is defined
     * @return true if symbol was added, false if it already exists
     */
    public boolean define(String name, String type, int lineNumber) {
        Symbol symbol = new Symbol(name, type, lineNumber, currentScope.getScopeName());
        return currentScope.define(symbol);
    }

    /**
     * Defines a new symbol with a data type in the current scope.
     * 
     * @param name       The symbol name
     * @param type       The symbol type (function, variable, import, etc.)
     * @param dataType   The data type
     * @param lineNumber The line number where the symbol is defined
     * @return true if symbol was added, false if it already exists
     */
    public boolean define(String name, String type, String dataType, int lineNumber) {
        Symbol symbol = new Symbol(name, type, dataType, lineNumber, currentScope.getScopeName());
        return currentScope.define(symbol);
    }

    /**
     * Defines a symbol object in the current scope.
     * 
     * @param symbol The symbol to define
     * @return true if symbol was added, false if it already exists
     */
    public boolean define(Symbol symbol) {
        return currentScope.define(symbol);
    }

    /**
     * Looks up a symbol by name in current scope and all enclosing scopes.
     * 
     * @param name The symbol name to look up
     * @return The symbol if found, null otherwise
     */
    public Symbol lookup(String name) {
        return currentScope.lookup(name);
    }

    /**
     * Looks up a symbol only in the current scope.
     * 
     * @param name The symbol name to look up
     * @return The symbol if found in current scope, null otherwise
     */
    public Symbol lookupLocal(String name) {
        return currentScope.lookupLocal(name);
    }

    /**
     * Checks if a symbol exists in the current scope hierarchy.
     * 
     * @param name The symbol name to check
     * @return true if symbol exists, false otherwise
     */
    public boolean isDefined(String name) {
        return lookup(name) != null;
    }

    // ==================== Printing ====================

    /**
     * Helper method to repeat a string n times (Java 8 compatible).
     */
    private static String repeatString(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }

    /**
     * Prints the entire symbol table.
     * Shows all scopes and their symbols.
     */
    public void printTable() {
        System.out.println("\n" + repeatString("=", 70));
        System.out.println("                       SYMBOL TABLE");
        System.out.println(repeatString("=", 70));
        System.out.println("Total scopes: " + allScopes.size());
        System.out.println();

        for (Scope scope : allScopes) {
            scope.print("  ");
            System.out.println();
        }

        System.out.println(repeatString("=", 70));
    }

    /**
     * Prints a summary of the symbol table.
     */
    public void printSummary() {
        System.out.println("\n--- Symbol Table Summary ---");
        System.out.println("Total scopes: " + allScopes.size());
        int totalSymbols = 0;
        for (Scope scope : allScopes) {
            totalSymbols += scope.size();
            System.out.println("  " + scope.getScopeName() + ": " + scope.size() + " symbols");
        }
        System.out.println("Total symbols: " + totalSymbols);
    }

    /**
     * Gets all scopes.
     */
    public List<Scope> getAllScopes() {
        return allScopes;
    }

    /**
     * Gets the total number of symbols across all scopes.
     */
    public int getTotalSymbolCount() {
        int count = 0;
        for (Scope scope : allScopes) {
            count += scope.size();
        }
        return count;
    }
}
