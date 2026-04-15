// Parser converts tokens into structured instructions using recursive descent parsing.
// It processes input step-by-step and builds executable instruction objects.

package parser;

import java.util.*;

import tokenizer.*;
import ast.*;
import instruction.*;

public class Parser {

    List<Token> tokens; // full token list from tokenizer
    int current = 0; // pointer to current token (acts like cursor)

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    // Returns true when parser reaches end-of-file token
    boolean isAtEnd() {
        return peek().getType() == TokenType.EOF;
    }

    // Returns current token without consuming it (lookahead)
    Token peek() {
        return tokens.get(current);
    }

    // Consumes current token and moves pointer forward
    Token advance() {
        Token token = peek(); // store current token
        if (!isAtEnd()) current++; // move only if not EOF
        return token; // return consumed token
    }

    // Checks if current token matches expected type (without consuming)
    boolean check(TokenType type) {
        if (isAtEnd()) return false; // no match if already at end
        return peek().getType() == type; // compare token types
    }

    // Matches any of given token types and consumes if matched
    boolean match(TokenType... types) {
        for (TokenType type : types) {
            if (check(type)) {
                advance(); // consume token when match found
                return true;
            }
        }
        return false; // no match found
    }

    // Entry point: parses entire program into instruction list
    public List<Instruction> parse() {
        List<Instruction> instructions = new ArrayList<>();

        // Continue parsing until EOF is reached
        while (!isAtEnd()) {
            instructions.add(parseStatement()); // parse one statement at a time
        }

        return instructions;
    }

    // Parses a single statement (assignment, print, if, repeat)
    Instruction parseStatement() {

        // Assignment: put <expression> into <variable>
        if (match(TokenType.PUT)) {

            Expression expr = parseExpression(); // parse right-hand side expression

            if (!match(TokenType.INTO)) {
                throw new RuntimeException("Expected 'into'"); // syntax validation
            }

            if (!check(TokenType.IDENTIFIER)) {
                throw new RuntimeException("Expected identifier after 'into'");
            }

            String name = advance().getValue(); // get variable name

            return new AssignInstruction(name, expr); // create assignment instruction
        }

        // Print statement
        else if (match(TokenType.PRINT)) {

            Expression expr = parseExpression(); // parse expression to print
            return new PrintInstruction(expr);
        }

        // If condition
        else if (match(TokenType.IF)) {

            Expression condition = parseExpression(); // parse condition expression

            if (!match(TokenType.THEN)) {
                throw new RuntimeException("Expected 'then'");
            }

            List<Instruction> body = new ArrayList<>();

            // Currently supports only single-line body
            body.add(parseStatement());

            return new IfInstruction(condition, body);
        }

        // Repeat loop
        else if (match(TokenType.REPEAT)) {

            Expression count = parseExpression(); // parse loop count

            if (!match(TokenType.TIMES)) {
                throw new RuntimeException("Expected 'times'");
            }

            List<Instruction> body = new ArrayList<>();

            // Body executed multiple times
            body.add(parseStatement());

            return new RepeatInstruction(count, body);
        }

        else {
            // If no known pattern matched → invalid syntax
            throw new RuntimeException("Invalid statement: " + peek().getValue());
        }
    }

    // Parses smallest units: numbers, strings, variables
    Expression parsePrimary() {

        if (match(TokenType.NUMBER)) {
            Token token = tokens.get(current - 1); // get last consumed token
            double value = Double.parseDouble(token.getValue()); // convert to number
            return new NumberNode(value);
        }

        else if (match(TokenType.STRING)) {
            Token token = tokens.get(current - 1);
            return new StringNode(token.getValue()); // return string literal
        }

        else if (match(TokenType.IDENTIFIER)) {
            Token token = tokens.get(current - 1);
            return new VariableNode(token.getValue()); // variable reference
        }

        else {
            throw new RuntimeException("Invalid expression: " + peek().getValue());
        }
    }

    // Handles higher precedence operators (* and /)
    Expression parseTerm() {

        Expression expr = parsePrimary(); // start with left operand

        // Loop allows chaining like a * b / c
        while (match(TokenType.MULTIPLY, TokenType.DIVIDE)) {

            Token op = tokens.get(current - 1); // operator token
            String operator = op.getValue();

            Expression right = parsePrimary(); // parse right operand

            // Build AST node combining left and right
            expr = new BinaryOpNode(expr, operator, right);
        }

        return expr;
    }

    // Handles lower precedence (+, -) and comparison operators
    Expression parseExpression() {

        Expression expr = parseTerm(); // start with higher precedence part

        // Handle addition and subtraction (left associative)
        while (match(TokenType.PLUS, TokenType.MINUS)) {

            Token op = tokens.get(current - 1);
            String operator = op.getValue();

            Expression right = parseTerm();

            expr = new BinaryOpNode(expr, operator, right);
        }

        // Handle comparison operators (result is boolean)
        if (match(TokenType.GREATER, TokenType.LESS, TokenType.EQUAL_EQUAL)) {

            Token op = tokens.get(current - 1);
            String operator = op.getValue();

            Expression right = parseTerm();

            expr = new BinaryOpNode(expr, operator, right);
        }

        return expr;
    }
}