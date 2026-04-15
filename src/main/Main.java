// Entry point of the application.
// Reads source code from file and passes it to the interpreter.

package main;

import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {

    public static void main(String[] args) {

        try {
            // Read program from file (external input instead of hardcoded string)
            String program = new String(
                Files.readAllBytes(Paths.get("test/sample.bloop"))
            );

            // Create interpreter and execute the program
            Interpreter interpreter = new Interpreter();
            interpreter.run(program);

        } catch (Exception e) {
            // Handles file read errors or runtime exceptions
            System.out.println("Error: " + e.getMessage());
        }
    }
}