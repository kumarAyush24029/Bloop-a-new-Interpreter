package bloop.ast;

import bloop.runtime.Environment;

public class BinaryOpNode implements Expression {
    private Expression left;
    private Expression right;
    private String operator;

    public BinaryOpNode(Expression left, String operator, Expression right) {
        this.left = left;
        this.operator = operator;
        this.right = right;
    }

    @Override
    public Object evaluate(Environment env) {
        Object l = left.evaluate(env);
        Object r = right.evaluate(env);

        // Arithmetic operations
        if (l instanceof Double && r instanceof Double) {
            double a = (Double) l;
            double b = (Double) r;

            switch (operator) {
                case "+": return a + b;
                case "-": return a - b;
                case "*": return a * b;
                case "/":
                    if (b == 0) {
                        throw new RuntimeException("Division by zero");
                    }
                    return a / b;
                case ">": return a > b;
                case "<": return a < b;
                case "==": return a == b;
            }
        }

        // String concatenation
        if (operator.equals("+")) {
            return l.toString() + r.toString();
        }

        throw new RuntimeException(
            "Invalid operation: " + operator + 
            " between " + l + " and " + r
        );
    }
}