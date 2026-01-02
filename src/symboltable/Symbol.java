package symboltable;

/**
 * Represents a symbol in the symbol table.
 * Contains information about the symbol's name, type, scope, and source
 * location.
 */
public class Symbol {
    private final String name;
    private final String type; // "function", "variable", "import", "global", "parameter"
    private String dataType; // Optional: the data type for variables
    private final int lineNumber;
    private final String scopeName;

    public Symbol(String name, String type, int lineNumber, String scopeName) {
        this.name = name;
        this.type = type;
        this.lineNumber = lineNumber;
        this.scopeName = scopeName;
        this.dataType = null;
    }

    public Symbol(String name, String type, String dataType, int lineNumber, String scopeName) {
        this.name = name;
        this.type = type;
        this.dataType = dataType;
        this.lineNumber = lineNumber;
        this.scopeName = scopeName;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getDataType() {
        return dataType;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public String getScopeName() {
        return scopeName;
    }

    // Setters
    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Symbol{name='").append(name).append("'");
        sb.append(", type='").append(type).append("'");
        if (dataType != null) {
            sb.append(", dataType='").append(dataType).append("'");
        }
        sb.append(", line=").append(lineNumber);
        sb.append(", scope='").append(scopeName).append("'");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Prints the symbol information in a formatted way.
     */
    public void print(String indent) {
        System.out.println(indent + "| " + String.format("%-15s", name) +
                " | " + String.format("%-12s", type) +
                " | Line: " + String.format("%-4d", lineNumber) +
                " | Scope: " + scopeName);
    }
}
