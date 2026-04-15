// Represents a string literal in the AST.
// Returns the stored value directly during evaluation.

package ast;

import runtime.Environment;

public class StringNode implements Expression {

    private String value;

    public StringNode(String value) {
        this.value = value;
    }

    @Override
    public Object evaluate(Environment env) {
        // String literals do not depend on environment → return as-is
        return value;
    }
}