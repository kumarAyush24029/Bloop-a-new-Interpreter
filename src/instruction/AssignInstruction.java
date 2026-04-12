package bloop.instruction;

import bloop.ast.Expression;
import bloop.runtime.Environment;

public class AssignInstruction implements Instruction {

    private String variable;
    private Expression expression;

    public AssignInstruction(String variable, Expression expression) {
        this.variable = variable;
        this.expression = expression;
    }

    @Override
    public void execute(Environment env) {
        Object value = expression.evaluate(env);
        env.set(variable, value);   
    }
}