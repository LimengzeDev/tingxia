package com.hp.hpl.sparta;

public class ParseException extends Exception {
   private Throwable cause_;
   private int lineNumber_ = -1;

   public ParseException(ParseCharStream var1, char var2, char var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append("got '");
      var4.append(var2);
      var4.append("' instead of expected '");
      var4.append(var3);
      var4.append("'");
      this(var1, var4.toString());
   }

   public ParseException(ParseCharStream var1, char var2, String var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append("got '");
      var4.append(var2);
      var4.append("' instead of ");
      var4.append(var3);
      var4.append(" as expected");
      this(var1, var4.toString());
   }

   public ParseException(ParseCharStream var1, char var2, char[] var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append("got '");
      var4.append(var2);
      var4.append("' instead of ");
      var4.append(toString(var3));
      this(var1, var4.toString());
   }

   public ParseException(ParseCharStream var1, String var2) {
      this(var1.getLog(), var1.getSystemId(), var1.getLineNumber(), var1.getLastCharRead(), var1.getHistory(), var2);
   }

   public ParseException(ParseCharStream var1, String var2, String var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append("got \"");
      var4.append(var2);
      var4.append("\" instead of \"");
      var4.append(var3);
      var4.append("\" as expected");
      this(var1, var4.toString());
   }

   public ParseException(ParseCharStream var1, String var2, char[] var3) {
      this(var1, var2, new String(var3));
   }

   public ParseException(ParseLog var1, String var2, int var3, int var4, String var5, String var6) {
      this(var2, var3, var4, var5, var6);
      var1.error(var6, var2, var3);
   }

   public ParseException(String var1) {
      super(var1);
      this.cause_ = null;
   }

   public ParseException(String var1, int var2, int var3, String var4, String var5) {
      super(toMessage(var1, var2, var3, var4, var5));
      this.cause_ = null;
      this.lineNumber_ = var2;
   }

   public ParseException(String var1, Throwable var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append(" ");
      var3.append(var2);
      super(var3.toString());
      this.lineNumber_ = -1;
      this.cause_ = null;
      this.cause_ = var2;
   }

   static String charRepr(int var0) {
      String var1;
      if (var0 == -1) {
         var1 = "EOF";
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("");
         var2.append((char)var0);
         var1 = var2.toString();
      }

      return var1;
   }

   private static String toMessage(String var0, int var1, int var2, String var3, String var4) {
      StringBuilder var5 = new StringBuilder();
      var5.append(var0);
      var5.append("(");
      var5.append(var1);
      var5.append("): \n");
      var5.append(var3);
      var5.append("\nLast character read was '");
      var5.append(charRepr(var2));
      var5.append("'\n");
      var5.append(var4);
      return var5.toString();
   }

   private static String toString(char[] var0) {
      StringBuffer var2 = new StringBuffer();
      var2.append(var0[0]);

      for (int var1 = 1; var1 < var0.length; var1++) {
         StringBuilder var3 = new StringBuilder();
         var3.append("or ");
         var3.append(var0[var1]);
         var2.append(var3.toString());
      }

      return var2.toString();
   }

   @Override
   public Throwable getCause() {
      return this.cause_;
   }

   public int getLineNumber() {
      return this.lineNumber_;
   }
}
