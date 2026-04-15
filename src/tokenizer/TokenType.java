package tokenizer;

// TokenType defines categories of tokens used by tokenizer and parser.

public enum TokenType {

    // Keywords (control program structure)
    PUT,        // begins assignment: put <expr> into <var>
    INTO,       // specifies target variable in assignment
    PRINT,      // outputs expression value
    IF,         // starts conditional statement
    THEN,       // separates condition from body
    REPEAT,     // starts loop
    TIMES,      // defines loop count

    // Literals (constant values)
    NUMBER,     // numeric value
    STRING,     // string literal

    // Identifiers
    IDENTIFIER, // variable names

    // Operators
    PLUS,
    MINUS,
    MULTIPLY,
    DIVIDE,
    GREATER,     // comparison: >
    LESS,        // comparison: <
    EQUAL_EQUAL, // equality check: ==

    // Special
    EOF // marks end of input
}