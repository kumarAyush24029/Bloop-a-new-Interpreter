// Represents a loop instruction: repeat <times> times <body>.
// Executes the body multiple times based on evaluated count.

package instruction;

import java.util.*;
import ast.Expression;
import runtime.Environment;

public class RepeatInstruction implements Instruction {

    private Expression times; // expression that determines number of iterations
    private List<Instruction> body; // instructions to execute in each iteration

    public RepeatInstruction(Expression times, List<Instruction> body) {
        this.times = times;
        this.body = body;
    }

    @Override
    public void execute(Environment env) {

        // Evaluate the number of times to repeat
        Object value = times.evaluate(env);

        // Ensure the repeat count is numeric
        if (value instanceof Double) {

            int count = ((Double) value).intValue(); // convert to integer iterations

            // Outer loop controls repetition count
            for (int i = 0; i < count; i++) {

                // Execute all instructions in body for each iteration
                for (Instruction instr : body) {
                    instr.execute(env);
                }
            }

        } else {
            // Error if repeat count is not a number
            throw new RuntimeException("Repeat count must be a number");
        }
    }
}