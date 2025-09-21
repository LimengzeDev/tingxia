package com.hp.hpl.sparta.xpath;

public class TextNotEqualsExpr extends TextCompareExpr {
   TextNotEqualsExpr(String var1) {
      super(var1);
   }

   @Override
   public void accept(BooleanExprVisitor var1) throws XPathException {
      var1.visit(this);
   }

   @Override
   public String toString() {
      return this.toString("!=");
   }
}
