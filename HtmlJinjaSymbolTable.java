package antlr.HtmlJinjaSympol;

import java.util.*;

/**
 * Symbol Table لـ HTML + Jinja
 * يدعم Scopes متداخلة (document, html, body, jinja blocks...)
 */
public class HtmlJinjaSymbolTable {

    /* =========================
       Scope داخلي
       ========================= */
    public static class Scope {
        private final String name;
        private final Map<String, List<String>> symbols = new LinkedHashMap<>();

        public Scope(String name) {
            this.name = name;
        }

        public void add(String kind, String value) {
            symbols.computeIfAbsent(kind, k -> new ArrayList<>())
                    .add(value);
        }

        public String getName() {
            return name;
        }

        public Map<String, List<String>> getSymbols() {
            return symbols;
        }
    }

    /* =========================
       الحقول
       ========================= */
    private final Deque<Scope> stack = new ArrayDeque<>();
    private final List<Scope> allScopes = new ArrayList<>();

    /* =========================
       Constructor
       ========================= */
    public HtmlJinjaSymbolTable() {
        Scope global = new Scope("global");
        stack.push(global);
        allScopes.add(global);
    }

    /* =========================
       إدارة الـ Scopes
       ========================= */
    public void enterScope(String name) {
        Scope scope = new Scope(name);
        stack.push(scope);
        allScopes.add(scope);
    }

    public void exitScope() {
        if (stack.size() > 1) {
            stack.pop();
        }
    }

    public Scope currentScope() {
        return stack.peek();
    }

    /* =========================
       إضافة رموز
       ========================= */
    public void add(String kind, String value) {
        if (stack.isEmpty()) return;
        stack.peek().add(kind, value);
    }

    /* =========================
       طباعة Symbol Table
       ========================= */
    public void print() {
        System.out.println("====== HTML / JINJA SYMBOL TABLE ======");
        for (Scope scope : allScopes) {
            System.out.println("Scope: " + scope.getName());
            for (Map.Entry<String, List<String>> entry : scope.getSymbols().entrySet()) {
                System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
            }
        }
    }
}
