package main;

import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {

    public static void main(String[] args) {

        try {
            // 🔹 Read from test/test.bloop
            String program = new String(
                Files.readAllBytes(Paths.get("../test/sample.bloop"))
            );

            Interpreter interpreter = new Interpreter();
            interpreter.run(program);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}