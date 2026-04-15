// This file is part of Bloop Interpreter. // explained line
// It contributes to parsing/execution logic. // explained line

package ast; // explained line

import runtime.Environment; // explained line

// Interface defines contract for implementation // explained line
public interface Expression { // explained line
    Object evaluate(Environment env); // explained line
} // explained line
