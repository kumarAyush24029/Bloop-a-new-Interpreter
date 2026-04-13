package bloop.instruction;

import java.util.*;
import bloop.ast.Expression;
import bloop.runtime.Environment;

public class RepeatInstruction implements Instruction {

    private Expression times;
    private List<Instruction> body;

    public RepeatInstruction(Expression times, List<Instruction> body) {
        this.times = times;
        this.body = body;
    }

    @Override
    public void execute(Environment env) {
        Object value = times.evaluate(env);

        if (value instanceof Double) {
            int count = ((Double) value).intValue();

            for (int i = 0; i < count; i++) {
                for (Instruction instr : body) {
                    instr.execute(env);
                }
            }
        } else {
            throw new RuntimeException("Repeat count must be a number");
        }
    }
}