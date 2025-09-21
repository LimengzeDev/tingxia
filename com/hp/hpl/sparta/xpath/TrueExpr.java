package com.hp.hpl.sparta.xpath;

public class TrueExpr extends BooleanExpr {
   static final TrueExpr INSTANCE = new TrueExpr();

   private TrueExpr() {
   }

   @Override
   public void accept(BooleanExprVisitor var1) {
      var1.visit(this);
   }

   @Override
   public String toString() {
      return "";
   }
}
