// Represents an IF control structure in the interpreter.
// Executes the body only when the condition evaluates to true.

package instruction;

import java.util.*;
import ast.Expression;
import runtime.Environment;

public class IfInstruction implements Instruction {

    private Expression condition; // expression that determines whether body should execute
    private List<Instruction> body; // list of instructions to run if condition is true

    public IfInstruction(Expression condition, List<Instruction> body) {
        this.condition = condition;
        this.body = body;
    }

    @Override
    public void execute(Environment env) {

        // Evaluate the condition using current environment values
        Object result = condition.evaluate(env);

        // Ensure condition is boolean and true before executing body
        if (result instanceof Boolean && (Boolean) result) {

            // Execute each instruction sequentially (like a block of code)
            for (Instruction instr : body) {
                instr.execute(env);
            }
        }
    }
}