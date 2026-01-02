package antlr.PythonSympol;

import java.util.*;

public class SymbolTable {
    public static class Symbol {
        public String name;
        public int line;
        public boolean isFunction;
        public List<String> params;

        public Symbol(String name, int line, boolean isFunction, List<String> params) {
            this.name = name;
            this.line = line;
            this.isFunction = isFunction;
            this.params = params;
        }
    }

    private final List<Map<String, Symbol>> scopes = new ArrayList<>();
    private final List<Map<String, Symbol>> exitedScopes = new ArrayList<>();

    public SymbolTable() {
        scopes.add(new LinkedHashMap<>()); // Global scope
    }

    public void enterScope() {
        scopes.add(new LinkedHashMap<>());
    }

    public void exitScope() {
        if (scopes.size() > 1) {
            Map<String, Symbol> removed = scopes.remove(scopes.size() - 1);
            exitedScopes.add(removed);
            System.out.println("<<< Exiting scope (level " + (scopes.size() + 1) + ")");
        }
    }


    private Map<String, Symbol> currentScope() {
        return scopes.get(scopes.size() - 1);
    }

    public void addVariable(String name, int line) {
        currentScope().put(name, new Symbol(name, line, false, null));
    }

    public void addFunction(String name, List<String> params, int line) {
        currentScope().put(name, new Symbol(name, line, true, params));
    }

    public void print() {
        System.out.println("------ Symbol Table ------");

        // طباعة scopes الحالية
        for (int i = 0; i < scopes.size(); i++) {
            printScope(scopes.get(i), i + 1);
        }

        // طباعة scopes التي خرجنا منها
        for (int i = 0; i < exitedScopes.size(); i++) {
            printScope(exitedScopes.get(i), i + scopes.size() + 1);
        }
    }

    private void printScope(Map<String, Symbol> scope, int level) {
        System.out.println("Scope level " + level + ":");
        if (scope.isEmpty()) {
            System.out.println("  (no symbols)");
        }

        else {
            for (Symbol s : scope.values()) {
                if (s.isFunction) {
                    System.out.println("  Function: " + s.name + " (line " + s.line + "), params: " + s.params);
                } else {
                    System.out.println("  Variable: " + s.name + " (line " + s.line + ")");
                }
            }
        }
    }
}
