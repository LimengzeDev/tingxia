package androidx.constraintlayout.core.parser;

public class CLParsingException extends Exception {
   private final String mElementClass;
   private final int mLineNumber;
   private final String mReason;

   public CLParsingException(String var1, CLElement var2) {
      this.mReason = var1;
      if (var2 != null) {
         this.mElementClass = var2.getStrClass();
         this.mLineNumber = var2.getLine();
      } else {
         this.mElementClass = "unknown";
         this.mLineNumber = 0;
      }
   }

   public String reason() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.mReason);
      var1.append(" (");
      var1.append(this.mElementClass);
      var1.append(" at line ");
      var1.append(this.mLineNumber);
      var1.append(")");
      return var1.toString();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("CLParsingException (");
      var1.append(this.hashCode());
      var1.append(") : ");
      var1.append(this.reason());
      return var1.toString();
   }
}
