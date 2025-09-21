package androidx.constraintlayout.core.parser;

public class CLString extends CLElement {
   public CLString(char[] var1) {
      super(var1);
   }

   public static CLElement allocate(char[] var0) {
      return new CLString(var0);
   }

   @Override
   protected String toFormattedJSON(int var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      this.addIndent(var3, var1);
      var3.append("'");
      var3.append(this.content());
      var3.append("'");
      return var3.toString();
   }

   @Override
   protected String toJSON() {
      StringBuilder var1 = new StringBuilder();
      var1.append("'");
      var1.append(this.content());
      var1.append("'");
      return var1.toString();
   }
}
