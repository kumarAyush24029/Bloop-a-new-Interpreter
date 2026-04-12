package tokenizer;

import java.util.ArrayList;
import java.util.List;

public class Tokenizer {

    private String input;
    private int position = 0;

    public Tokenizer(String input) {
        this.input = input;
    }

    public List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();

        while (position < input.length()) {
            char current = input.charAt(position);

            // Skip whitespace
            if (Character.isWhitespace(current)) {
                position++;
                continue;
            }

            //  Words (keywords + identifiers)
            if (Character.isLetter(current)) {
                String word = readWord();
                TokenType type = getKeywordType(word);
                tokens.add(new Token(type, word, 0));
                continue;
            }

            //  Numbers
            if (Character.isDigit(current)) {
                String number = readNumber();
                tokens.add(new Token(TokenType.NUMBER, number, 0));
                continue;
            }

            //  Strings
            if (current == '"') {
                String str = readString();
                tokens.add(new Token(TokenType.STRING, str, 0));
                continue;
            }

            //  Operators & symbols
            switch (current) {

                case '+':
                    tokens.add(new Token(TokenType.PLUS, "+", 0));
                    position++;
                    continue;

                case '-':
                    tokens.add(new Token(TokenType.MINUS, "-", 0));
                    position++;
                    continue;

                case '*':
                    tokens.add(new Token(TokenType.MULTIPLY, "*", 0));
                    position++;
                    continue;

                case '/':
                    tokens.add(new Token(TokenType.DIVIDE, "/", 0));
                    position++;
                    continue;

                case '>':
                    tokens.add(new Token(TokenType.GREATER, ">", 0));
                    position++;
                    continue;

                case '<':
                    tokens.add(new Token(TokenType.LESS, "<", 0));
                    position++;
                    continue;

                case '=':
                    if (peekNext() == '=') {
                        position += 2;
                        tokens.add(new Token(TokenType.EQUAL_EQUAL, "==", 0));
                    } else {
                        throw new RuntimeException("Unexpected character: =");
                    }
                    continue;

                //  FIX: Ignore colon (for "then:" syntax)
                case ':':
                    position++;
                    continue;
            }

            //  Unknown character
            throw new RuntimeException("Unexpected character: " + current);
        }

        tokens.add(new Token(TokenType.EOF, "", 0));
        return tokens;
    }

    //  Read words
    private String readWord() {
        StringBuilder sb = new StringBuilder();

        while (position < input.length() &&
                Character.isLetter(input.charAt(position))) {
            sb.append(input.charAt(position));
            position++;
        }

        return sb.toString();
    }

    //  Read numbers
    private String readNumber() {
        StringBuilder sb = new StringBuilder();

        while (position < input.length() &&
                Character.isDigit(input.charAt(position))) {
            sb.append(input.charAt(position));
            position++;
        }

        return sb.toString();
    }

    //  Read strings
    private String readString() {
        position++; // skip opening "

        StringBuilder sb = new StringBuilder();

        while (position < input.length() &&
                input.charAt(position) != '"') {
            sb.append(input.charAt(position));
            position++;
        }

        if (position >= input.length()) {
            throw new RuntimeException("Unterminated string");
        }

        position++; // skip closing "
        return sb.toString();
    }

    //  Peek next character
    private char peekNext() {
        if (position + 1 >= input.length()) return '\0';
        return input.charAt(position + 1);
    }

    //  Keyword checker
    private TokenType getKeywordType(String word) {
        switch (word) {
            case "put": return TokenType.PUT;
            case "into": return TokenType.INTO;
            case "print": return TokenType.PRINT;
            case "if": return TokenType.IF;
            case "then": return TokenType.THEN;
            case "repeat": return TokenType.REPEAT;
            case "times": return TokenType.TIMES;
            default: return TokenType.IDENTIFIER;
        }
    }
}