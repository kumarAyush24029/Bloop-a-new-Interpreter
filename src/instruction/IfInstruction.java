package bloop.instruction;

import java.util.*;
import bloop.ast.Expression;
import bloop.runtime.Environment;

public class IfInstruction implements Instruction {

    private Expression condition;
    private List<Instruction> body;

    public IfInstruction(Expression condition, List<Instruction> body) {
        this.condition = condition;
        this.body = body;
    }

    @Override
    public void execute(Environment env) {
        Object result = condition.evaluate(env);

        if (result instanceof Boolean && (Boolean) result) {
            for (Instruction instr : body) {
                instr.execute(env);
            }
        }
    }
}