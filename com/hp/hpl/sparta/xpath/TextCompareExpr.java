package com.hp.hpl.sparta.xpath;

public abstract class TextCompareExpr extends BooleanExpr {
   private final String value_;

   TextCompareExpr(String var1) {
      this.value_ = var1;
   }

   public String getValue() {
      return this.value_;
   }

   protected String toString(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("[text()");
      var2.append(var1);
      var2.append("'");
      var2.append(this.value_);
      var2.append("']");
      return var2.toString();
   }
}
