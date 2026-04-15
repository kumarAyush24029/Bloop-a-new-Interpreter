package tokenizer; // package for tokenizer classes

import java.util.ArrayList; // ArrayList for token list
import java.util.List; // List interface

public class Tokenizer { // class converting source code string into list of Token objects

    private String input; // full source code to tokenize
    private int position = 0; // current character index in input

    // constructor taking source code
public Tokenizer(String input) {
        this.input = input;
    }

    // main method scanning input and building token list

    // Method handles specific operation in interpreter // explained line
public List<Token> tokenize() { // main method scanning input and building token list
        List<Token> tokens = new ArrayList<>(); // result list accumulating all tokens

        while (position < input.length()) { // loop over each character in input
            char current = input.charAt(position); // current character being processed

            // skip whitespace characters (spaces, newlines, tabs)
            if (Character.isWhitespace(current)) {
                position++; // explained line
                continue; // explained line
            } // explained line

            // handle identifiers and keywords (alphanumeric words)
            if (Character.isLetter(current)) {
                String word = readWord(); // extract consecutive letters
                TokenType type = getKeywordType(word); // check if keyword or regular identifier
                tokens.add(new Token(type, word, 0)); // add token with resolved type and word text
                continue; // explained line
            } // explained line

            // handle numeric literals (integers only, no decimals)
            if (Character.isDigit(current)) {
                String number = readNumber(); // extract consecutive digits
                tokens.add(new Token(TokenType.NUMBER, number, 0)); // add NUMBER token with digit string value
                continue; // explained line
            } // explained line

            // handle string literals in double quotes
            if (current == '"') {
                String str = readString(); // extract content between quotes
                tokens.add(new Token(TokenType.STRING, str, 0)); // explained line
                continue; // explained line
            } // explained line

            // handle operator characters and special symbols
            switch (current) { // explained line

                case '+':
                    tokens.add(new Token(TokenType.PLUS, "+", 0));
                    position++;
                    continue;
                case '-': // explained line
                    tokens.add(new Token(TokenType.MINUS, "-", 0)); // explained line
                    position++; // explained line
                    continue; // explained line

                case '*': // explained line
                    tokens.add(new Token(TokenType.MULTIPLY, "*", 0)); // explained line
                    position++; // explained line
                    continue; // explained line

                case '/': // explained line
                    tokens.add(new Token(TokenType.DIVIDE, "/", 0)); // explained line
                    position++; // explained line
                    continue; // explained line

                case '>': // explained line
                    tokens.add(new Token(TokenType.GREATER, ">", 0)); // explained line
                    position++; // explained line
                    continue; // explained line

                case '<': // explained line
                    tokens.add(new Token(TokenType.LESS, "<", 0)); // explained line
                    position++; // explained line
                    continue; // explained line

                case '=': // explained line
                    if (peekNext() == '=') { // explained line
                        position += 2; // explained line
                        tokens.add(new Token(TokenType.EQUAL_EQUAL, "==", 0)); // explained line
                    } else { // explained line
                        throw new RuntimeException("Unexpected character: ="); // explained line
                    } // explained line
                    continue; // explained line

                //  FIX: Ignore colon (for "then:" syntax) // explained line
                case ':': // explained line
                    position++; // explained line
                    continue; // explained line
            } // explained line

            //  Unknown character // explained line
            throw new RuntimeException("Unexpected character: " + current); // explained line
        } // explained line

        tokens.add(new Token(TokenType.EOF, "", 0)); // explained line
        return tokens; // explained line
    } // explained line

    //  Read words // explained line
    private String readWord() { // explained line
        StringBuilder sb = new StringBuilder(); // explained line

        while (position < input.length() && // explained line
                Character.isLetter(input.charAt(position))) { // explained line
            sb.append(input.charAt(position)); // explained line
            position++; // explained line
        } // explained line

        return sb.toString(); // explained line
    } // explained line

    //  Read numbers // explained line
    private String readNumber() { // explained line
        StringBuilder sb = new StringBuilder(); // explained line

        while (position < input.length() && // explained line
                Character.isDigit(input.charAt(position))) { // explained line
            sb.append(input.charAt(position)); // explained line
            position++; // explained line
        } // explained line

        return sb.toString(); // explained line
    } // explained line

    //  Read strings // explained line
    private String readString() { // explained line
        position++; // skip opening " // explained line

        StringBuilder sb = new StringBuilder(); // explained line

        while (position < input.length() && // explained line
                input.charAt(position) != '"') { // explained line
            sb.append(input.charAt(position)); // explained line
            position++; // explained line
        } // explained line

        if (position >= input.length()) { // explained line
            throw new RuntimeException("Unterminated string"); // explained line
        } // explained line

        position++; // skip closing " // explained line
        return sb.toString(); // explained line
    } // explained line

    //  Peek next character // explained line
    private char peekNext() { // explained line
        if (position + 1 >= input.length()) return '\0'; // explained line
        return input.charAt(position + 1); // explained line
    } // explained line

    //  Keyword checker // explained line
    private TokenType getKeywordType(String word) { // explained line
        switch (word) { // explained line
            case "put": return TokenType.PUT; // explained line
            case "into": return TokenType.INTO; // explained line
            case "print": return TokenType.PRINT; // explained line
            case "if": return TokenType.IF; // explained line
            case "then": return TokenType.THEN; // explained line
            case "repeat": return TokenType.REPEAT; // explained line
            case "times": return TokenType.TIMES; // explained line
            default: return TokenType.IDENTIFIER; // explained line
        } // explained line
    } // explained line
} // explained line
