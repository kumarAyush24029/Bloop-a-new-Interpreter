package parser;

import tokenizer.*;
import java.util.*;


public class Parser {

    List<Token> tokens;
    int current = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

}