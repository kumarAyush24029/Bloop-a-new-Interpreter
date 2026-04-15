// Interpreter coordinates the full execution pipeline:
// Source Code → Tokens → Instructions → Execution

package main;

import java.util.*;

import tokenizer.*;
import parser.*;
import instruction.*;
import runtime.Environment;

public class Interpreter {

    public void run(String sourceCode) {

        // Step 1: Convert raw source code into tokens (lexical analysis)
        Tokenizer tokenizer = new Tokenizer(sourceCode);
        List<Token> tokens = tokenizer.tokenize();

        // Step 2: Convert tokens into structured instructions (parsing)
        Parser parser = new Parser(tokens);
        List<Instruction> instructions = parser.parse();

        // Step 3: Execute instructions using a shared environment (memory)
        Environment env = new Environment();

        // Sequentially execute each instruction (like program execution)
        for (Instruction instr : instructions) {
            instr.execute(env);
        }
    }
}