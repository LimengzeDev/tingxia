package com.hp.hpl.sparta.xpath;

public class AttrExistsExpr extends AttrExpr {
   AttrExistsExpr(String var1) {
      super(var1);
   }

   @Override
   public void accept(BooleanExprVisitor var1) throws XPathException {
      var1.visit(this);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("[");
      var1.append(super.toString());
      var1.append("]");
      return var1.toString();
   }
}
