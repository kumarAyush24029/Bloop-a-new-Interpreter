package tokenizer;

public class Token {
   private TokenType type;
   private String value;
   private int line;

   public Token(TokenType var1, String var2, int var3) {
      this.type = var1;
      this.value = var2;
      this.line = var3;
   }

   public String toString() {
      String var10000 = String.valueOf(this.type);
      return var10000 + " : " + this.value + " : " + this.line;
   }

   public TokenType getType() {
      return this.type;
   }

   public String getValue() {
      return this.value;
   }

   public int getLine() {
      return this.line;
   }
}

