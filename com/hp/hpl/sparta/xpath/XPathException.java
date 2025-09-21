package com.hp.hpl.sparta.xpath;

import java.io.IOException;

public class XPathException extends Exception {
   private Throwable cause_;

   XPathException(XPath var1, Exception var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append(" ");
      var3.append(var2);
      super(var3.toString());
      this.cause_ = null;
      this.cause_ = var2;
   }

   public XPathException(XPath var1, String var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append(" ");
      var3.append(var2);
      super(var3.toString());
      this.cause_ = null;
   }

   XPathException(XPath var1, String var2, SimpleStreamTokenizer var3, String var4) {
      StringBuilder var5 = new StringBuilder();
      var5.append(var2);
      var5.append(" got \"");
      var5.append(toString(var3));
      var5.append("\" instead of expected ");
      var5.append(var4);
      this(var1, var5.toString());
   }

   private static String toString(SimpleStreamTokenizer var0) {
      try {
         StringBuffer var3 = new StringBuffer();
         var3.append(tokenToString(var0));
         if (var0.ttype != -1) {
            var0.nextToken();
            var3.append(tokenToString(var0));
            var0.pushBack();
         }

         return var3.toString();
      } catch (IOException var2) {
         StringBuilder var1 = new StringBuilder();
         var1.append("(cannot get  info: ");
         var1.append(var2);
         var1.append(")");
         return var1.toString();
      }
   }

   private static String tokenToString(SimpleStreamTokenizer var0) {
      int var1 = var0.ttype;
      if (var1 != -3) {
         if (var1 != -2) {
            if (var1 != -1) {
               StringBuilder var3 = new StringBuilder();
               var3.append((char)var0.ttype);
               var3.append("");
               return var3.toString();
            } else {
               return "<end of expression>";
            }
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append(var0.nval);
            var2.append("");
            return var2.toString();
         }
      } else {
         return var0.sval;
      }
   }

   @Override
   public Throwable getCause() {
      return this.cause_;
   }
}
