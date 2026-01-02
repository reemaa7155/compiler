package antlr.CSSSympol;

import java.util.*;

public class CssSymbolTable {

    static class Scope {
        String name;
        Map<String, Map<String, String>> rules = new LinkedHashMap<>();

        Scope(String name) {
            this.name = name;
        }
    }

    private Deque<Scope> scopes = new ArrayDeque<>();

    public CssSymbolTable() {
        scopes.push(new Scope("global"));
    }

    public void enterScope(String name) {
        scopes.push(new Scope(name));
    }

    public void exitScope() {
        scopes.pop();
    }

    public void addDeclaration(String selector, String property, String value) {
        Scope scope = scopes.peek();
        scope.rules
                .computeIfAbsent(selector, k -> new LinkedHashMap<>())
                .put(property, value);
    }

    public void print() {
        System.out.println("====== CSS SYMBOL TABLE ======");
        for (Iterator<Scope> it = scopes.descendingIterator(); it.hasNext(); ) {
            Scope s = it.next();
            System.out.println("Scope: " + s.name);
            s.rules.forEach((sel, props) -> {
                System.out.println("  " + sel);
                props.forEach((p, v) ->
                        System.out.println("    " + p + " : " + v)
                );
            });
        }
    }
}
