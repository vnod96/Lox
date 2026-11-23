package jlox;

import java.util.HashMap;
import java.util.Map;

public class Environment {
    final Environment enclosing;
    private final Map<String, Object> values = new HashMap<>();

    public Environment(Environment enclosing) {
        this.enclosing = enclosing;
    }

    void define(String name, Object value) {
        values.put(name, value);
    }

    void assign(Token name, Object value) {
        String lexeme = name.lexeme;
        if(values.containsKey(lexeme)) {
            values.put(lexeme, value);
            return ;
        }
        if (enclosing != null) {
            enclosing.assign(name, value);
            return;
        }
        throw new RuntimeError(name, "Undefined variable '"+ lexeme +"'.");
    }

    Object get(Token name) {
        String lexeme = name.lexeme;
        if(values.containsKey(lexeme)) return values.get(lexeme);
        if(enclosing != null) return enclosing.get(name);
        throw new RuntimeError(name, "Undefined variable '"+ lexeme +"'.");
    }
}
