package com.hp.hpl.sparta.xpath;

public class TextExistsExpr extends BooleanExpr {
   static final TextExistsExpr INSTANCE = new TextExistsExpr();

   private TextExistsExpr() {
   }

   @Override
   public void accept(BooleanExprVisitor var1) throws XPathException {
      var1.visit(this);
   }

   @Override
   public String toString() {
      return "[text()]";
   }
}
