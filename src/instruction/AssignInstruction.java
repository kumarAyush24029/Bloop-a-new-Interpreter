// Represents an assignment instruction: put <expression> into <variable>.
// Evaluates the expression and stores the result in the environment.

package instruction;

import ast.Expression;
import runtime.Environment;

public class AssignInstruction implements Instruction {

    private String variable;
    private Expression expression;

    public AssignInstruction(String variable, Expression expression) {
        this.variable = variable;
        this.expression = expression;
    }

    @Override
    public void execute(Environment env) {
        // Evaluate RHS expression first, then store result in variable
        Object value = expression.evaluate(env);

        // Environment acts as memory → maps variable name to value
        env.set(variable, value);
    }
}