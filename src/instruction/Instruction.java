// Instruction represents an executable unit in the interpreter.
// All statements (assignment, print, if, loop, etc.) must implement this.

package instruction;

import runtime.Environment;

public interface Instruction {

    // Executes the instruction using the current environment (memory/state)
    void execute(Environment env);
}