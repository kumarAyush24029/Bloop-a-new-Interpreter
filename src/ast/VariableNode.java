// This file is part of Bloop Interpreter. // explained line
// It contributes to parsing/execution logic. // explained line

package ast; // explained line


import runtime.Environment; // explained line

// Class represents a core component in interpreter // explained line
public class VariableNode implements Expression { // explained line
    private String name; // explained line

    // Method handles specific operation in interpreter // explained line
public VariableNode(String name) { // explained line
        this.name = name; // explained line
    } // explained line

    @Override // explained line
    // Method handles specific operation in interpreter // explained line
public Object evaluate(Environment env) { // explained line
        return env.get(name); // explained line
    } // explained line
} // explained line
