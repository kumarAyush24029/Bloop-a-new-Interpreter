// This file is part of Bloop Interpreter. // explained line
// It contributes to parsing/execution logic. // explained line

package ast; // explained line

import runtime.Environment; 
// Class represents a core component in interpreter 
public class NumberNode implements Expression { 
    private double value; 

    // Method handles specific operation in interpreter // explained line
public NumberNode(double value) { 
        this.value = value; 
    } // explained line

    @Override // explained line
    // Method handles specific operation in interpreter // explained line
public Object evaluate(Environment env) { // explained line
        return value; // explained line
    } // explained line

} // explained line
