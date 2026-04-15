// Represents a print statement in the interpreter.
// Evaluates an expression and outputs its value to the console.

package instruction;

import ast.Expression;
import runtime.Environment;

public class PrintInstruction implements Instruction {

    private Expression expression; // expression whose result will be printed

    public PrintInstruction(Expression expression) {
        this.expression = expression;
    }

    @Override
    public void execute(Environment env) {

        // Evaluate expression using current environment (variables)
        Object value = expression.evaluate(env);

        // Output the evaluated result
        System.out.println(value);
    }
}