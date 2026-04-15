// Environment acts as the memory of the interpreter.
// It stores variable names and their corresponding values during execution.

package runtime;

import java.util.*;

public class Environment {

    // Map is used to store variables → key = variable name, value = actual data
    private Map<String, Object> variables = new HashMap<>();

    // Stores a variable with its evaluated value
    public void set(String name, Object value) {

        // If variable already exists, its value gets updated (overwrite behavior)
        variables.put(name, value);
    }

    // Retrieves value of a variable from environment
    public Object get(String name) {

        // Check if variable exists before accessing (prevents runtime errors)
        if (!variables.containsKey(name)) {
            throw new RuntimeException("Undefined variable: " + name);
        }

        // Return stored value for the variable
        return variables.get(name);
    }
}