[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/kPCOqlbB)
#  Bloop Interpreter

##  Overview

The **Bloop Interpreter** is a custom-built programming language interpreter developed in Java.
It reads instructions from a `.bloop` file, converts them into tokens, parses them into an Abstract Syntax Tree (AST), and executes them using a runtime environment.

This project demonstrates core concepts of:

* Tokenization
* Parsing (Recursive Descent)
* Abstract Syntax Tree (AST)
* Interpretation and execution

---

##  Features

*  Variable assignment
*  Arithmetic expressions (`+`, `-`, `*`, `/`)
*  Comparison operators (`>`, `<`, `==`)
*  Print statements
*  Conditional execution (`if-then`)
*  Loop execution (`repeat-times`)
*  File-based input support (`.bloop` files)

---

##  Project Structure

```
bloop-interpreter/
 ├── src/
 │    └── bloop/
 │         ├── tokenizer/     # Converts input into tokens
 │         ├── parser/        # Builds AST from tokens
 │         ├── ast/           # Expression tree (evaluation logic)
 │         ├── instruction/   # Executable instructions
 │         ├── runtime/       # Variable storage (Environment)
 │         └── main/          # Entry point and interpreter
 ├── test/
 │    └── sample.bloop        # Sample input program
 └── README.md
```

---

##  How It Works

```
Source Code (.bloop)
        ↓
Tokenizer
        ↓
Parser
        ↓
AST (Expression Tree)
        ↓
Instructions
        ↓
Interpreter Execution
        ↓
Output
```

---

##  How to Run

### Step 1: Navigate to source folder

```
cd src
```

### Step 2: Compile the project

```
javac bloop/**/*.java
```

### Step 3: Run the interpreter

```
java bloop.main.Main
```

---

##  Sample Input (`test/sample.bloop`)

```
put 2 into x
put 3 into y
print x + y * 5
if x < y then print "yes"
repeat 3 times print x + y
```

---

##  Sample Output

```
17.0
yes
5.0
5.0
5.0
```

---

##  Team Contributions

* **Member 1** – Tokenizer implementation
* **Member 2 (Ayush Kumar)** – Parser & expression builder
* **Member 3** – AST design and evaluation
* **Member 4** – Instruction execution & runtime environment

---

##  Key Concepts Used

* Recursive Descent Parsing
* Abstract Syntax Tree (AST)
* Object-Oriented Design
* Interpreter Pattern

---

##  Limitations

* Single-line execution for `if` and `repeat`
* No nested blocks support
* No function definitions

---

##  Future Improvements

* Multi-line blocks with indentation
* While loops
* User-defined functions
* Error reporting with line numbers

---

##  Conclusion

This project provides a strong foundation in building interpreters and understanding how programming languages work internally.

---

##  Author Note

This project was developed as part of an academic assignment to explore compiler/interpreter design concepts using Java.
