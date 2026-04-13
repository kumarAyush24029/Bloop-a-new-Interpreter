package parser;

import java.util.*;

import bloop.tokenizer.*;
import bloop.ast.*;
import bloop.instruction.*;

public class Parser {

    List<Token> tokens;
    int current = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    // ✅ safer version
    boolean isAtEnd() {
        return peek().getType() == TokenType.EOF;
    }

    Token peek() {
        return tokens.get(current);
    }

    Token advance() {
        Token token = peek();
        if (!isAtEnd()) current++;
        return token;
    }

    boolean check(TokenType type) {
        if (isAtEnd()) return false;
        return peek().getType() == type;
    }

    boolean match(TokenType... types) {
        for (TokenType type : types) {
            if (check(type)) {
                advance();
                return true;
            }
        }
        return false;
    }

    // =============================

    public List<Instruction> parse() {
        List<Instruction> instructions = new ArrayList<>();

        while (!isAtEnd()) {
            instructions.add(parseStatement());
        }

        return instructions;
    }

    // =============================

    Instruction parseStatement() {

        // 🔹 PUT
        if (match(TokenType.PUT)) {

            Expression expr = parseExpression();

            if (!match(TokenType.INTO)) {
                throw new RuntimeException("Expected 'into'");
            }

            if (!check(TokenType.IDENTIFIER)) {
                throw new RuntimeException("Expected identifier after 'into'");
            }

            String name = advance().getValue();

            return new AssignInstruction(name, expr);
        }

        // 🔹 PRINT
        else if (match(TokenType.PRINT)) {

            Expression expr = parseExpression();
            return new PrintInstruction(expr);
        }

        // 🔹 IF
        else if (match(TokenType.IF)) {

            Expression condition = parseExpression();

            if (!match(TokenType.THEN)) {
                throw new RuntimeException("Expected 'then'");
            }

            List<Instruction> body = new ArrayList<>();
            body.add(parseStatement());

            return new IfInstruction(condition, body);
        }

        // 🔹 REPEAT
        else if (match(TokenType.REPEAT)) {

            Expression count = parseExpression();

            if (!match(TokenType.TIMES)) {
                throw new RuntimeException("Expected 'times'");
            }

            List<Instruction> body = new ArrayList<>();
            body.add(parseStatement());

            return new RepeatInstruction(count, body);
        }

        else {
            throw new RuntimeException("Invalid statement: " + peek().getValue());
        }
    }

    // =============================

    Expression parsePrimary() {

        if (match(TokenType.NUMBER)) {
            Token token = tokens.get(current - 1);
            double value = Double.parseDouble(token.getValue());
            return new NumberNode(value);
        }

        else if (match(TokenType.STRING)) {
            Token token = tokens.get(current - 1);
            return new StringNode(token.getValue());
        }

        else if (match(TokenType.IDENTIFIER)) {
            Token token = tokens.get(current - 1);
            return new VariableNode(token.getValue());
        }

        else {
            throw new RuntimeException("Invalid expression: " + peek().getValue());
        }
    }

    // =============================

    Expression parseTerm() {

        Expression expr = parsePrimary();

        while (match(TokenType.MULTIPLY, TokenType.DIVIDE)) {
            Token op = tokens.get(current - 1);
            String operator = op.getValue();

            Expression right = parsePrimary();
            expr = new BinaryOpNode(expr, operator, right);
        }

        return expr;
    }

    // =============================

    Expression parseExpression() {

        Expression expr = parseTerm();

        // 🔹 + and -
        while (match(TokenType.PLUS, TokenType.MINUS)) {
            Token op = tokens.get(current - 1);
            String operator = op.getValue();

            Expression right = parseTerm();
            expr = new BinaryOpNode(expr, operator, right);
        }

        // 🔥 IMPORTANT FIX: comparison operators
        if (match(TokenType.GREATER, TokenType.LESS, TokenType.EQUAL_EQUAL)) {
            Token op = tokens.get(current - 1);
            String operator = op.getValue();

            Expression right = parseTerm();
            expr = new BinaryOpNode(expr, operator, right);
        }

        return expr;
    }
}