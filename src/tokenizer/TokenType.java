package tokenizer;
public enum TokenType {

    // Keywords
    PUT,
    INTO,
    PRINT,
    IF,
    THEN,
    REPEAT,
    TIMES,

    // Literals
    NUMBER,
    STRING,

    // Variables
    IDENTIFIER,

    // Operators
    PLUS,        // +
    MINUS,       // -
    MULTIPLY,    // *
    DIVIDE,      // /
    GREATER,     // >
    LESS,        // <
    EQUAL_EQUAL, // ==

    // Special
    EOF
}