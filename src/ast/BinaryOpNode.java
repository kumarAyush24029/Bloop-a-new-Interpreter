// This file represents a Binary Operation node in the AST.
// It is responsible for evaluating expressions like a + b, a * b, a > b, etc.

package ast; // AST package contains expression tree nodes

import runtime.Environment; // Environment stores variable values during execution

// BinaryOpNode represents an expression with two operands and one operator
public class BinaryOpNode implements Expression {

    private Expression left; // left operand (can itself be another expression)
    private Expression right; // right operand
    private String operator; // operator symbol (+, -, *, /, >, <, ==)

    // Constructor initializes the binary expression node
    public BinaryOpNode(Expression left, String operator, Expression right) {
        this.left = left; // assign left expression
        this.operator = operator; // assign operator
        this.right = right; // assign right expression
    }

    @Override
    // Evaluates the binary expression using values from environment
    public Object evaluate(Environment env) {

        Object l = left.evaluate(env); // evaluate left expression recursively
        Object r = right.evaluate(env); // evaluate right expression recursively

        // Handle numeric operations (only when both operands are numbers)
        if (l instanceof Double && r instanceof Double) {

            double a = (Double) l; // convert left operand to double
            double b = (Double) r; // convert right operand to double

            switch (operator) {

                case "+": return a + b; // addition
                case "-": return a - b; // subtraction
                case "*": return a * b; // multiplication

                case "/": // division operation
                    if (b == 0) { // check for division by zero
                        throw new RuntimeException("Division by zero"); // runtime error
                    }
                    return a / b; // perform division

                case ">": return a > b; // greater than comparison (returns boolean)
                case "<": return a < b; // less than comparison
                case "==": return a == b; // equality comparison
            }
        }

        // Handle string concatenation using '+' operator
        if (operator.equals("+")) {
            return l.toString() + r.toString(); // convert both operands to string and join
        }

        // If operation is not valid for given operands, throw error
        throw new RuntimeException(
            "Invalid operation: " + operator +
            " between " + l + " and " + r
        );
    }
}