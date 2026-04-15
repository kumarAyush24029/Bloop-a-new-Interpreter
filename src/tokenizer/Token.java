package tokenizer;

// Token represents the smallest unit produced by the tokenizer.
// It stores type (what kind of token), value (actual text), and line (for error reporting).

public class Token {

   private TokenType type; // category of token (keyword, operator, identifier, etc.)
   private String value; // actual text value of the token
   private int line; // line number in source code (useful for debugging/errors)

   // Initializes a token with its type, value, and line number
   public Token(TokenType type, String value, int line) {
      this.type = type;
      this.value = value;
      this.line = line;
   }

   // Returns a readable representation of token (useful for debugging)
   public String toString() {
      return type + " : " + value + " : " + line;
   }

   // Returns token type
   public TokenType getType() {
      return this.type;
   }

   // Returns literal value of token (used during parsing)
   public String getValue() {
      return this.value;
   }

   // Returns line number (helps in error reporting)
   public int getLine() {
      return this.line;
   }
}