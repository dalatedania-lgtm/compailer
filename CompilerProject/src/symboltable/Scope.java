package symboltable;

import java.util.HashMap;
import java.util.Map;
import java.util.Collection;

/**
 * Represents a lexical scope in the program.
 * Each scope can contain symbols and has a reference to its enclosing scope.
 */
public class Scope {
    private final String scopeName;
    private final Scope enclosingScope;
    private final Map<String, Symbol> symbols;

    public Scope(String scopeName, Scope enclosingScope) {
        this.scopeName = scopeName;
        this.enclosingScope = enclosingScope;
        this.symbols = new HashMap<>();
    }

    /**
     * Gets the name of this scope.
     */
    public String getScopeName() {
        return scopeName;
    }

    /**
     * Gets the enclosing (parent) scope.
     */
    public Scope getEnclosingScope() {
        return enclosingScope;
    }

    /**
     * Defines a new symbol in this scope.
     * 
     * @param symbol The symbol to define
     * @return true if symbol was added, false if it already exists
     */
    public boolean define(Symbol symbol) {
        if (symbols.containsKey(symbol.getName())) {
            return false; // Symbol already exists in this scope
        }
        symbols.put(symbol.getName(), symbol);
        return true;
    }

    /**
     * Looks up a symbol in this scope only (not in enclosing scopes).
     * 
     * @param name The name of the symbol to look up
     * @return The symbol if found, null otherwise
     */
    public Symbol lookupLocal(String name) {
        return symbols.get(name);
    }

    /**
     * Looks up a symbol in this scope and all enclosing scopes.
     * 
     * @param name The name of the symbol to look up
     * @return The symbol if found, null otherwise
     */
    public Symbol lookup(String name) {
        Symbol symbol = symbols.get(name);
        if (symbol != null) {
            return symbol;
        }
        // If not found, look in enclosing scope
        if (enclosingScope != null) {
            return enclosingScope.lookup(name);
        }
        return null;
    }

    /**
     * Gets all symbols in this scope.
     */
    public Collection<Symbol> getSymbols() {
        return symbols.values();
    }

    /**
     * Checks if this scope contains a symbol with the given name.
     */
    public boolean contains(String name) {
        return symbols.containsKey(name);
    }

    /**
     * Gets the number of symbols in this scope.
     */
    public int size() {
        return symbols.size();
    }

    /**
     * Prints all symbols in this scope.
     */
    public void print(String indent) {
        System.out.println(indent + "Scope: " + scopeName + " (" + symbols.size() + " symbols)");
        System.out.println(indent + "+------------------+--------------+------------+------------------+");
        System.out.println(indent + "| Name             | Type         | Line       | Scope            |");
        System.out.println(indent + "+------------------+--------------+------------+------------------+");
        for (Symbol symbol : symbols.values()) {
            symbol.print(indent);
        }
        System.out.println(indent + "+------------------+--------------+------------+------------------+");
    }
}
