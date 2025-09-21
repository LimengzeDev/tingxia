package com.hp.hpl.sparta.xpath;

public class AttrNotEqualsExpr extends AttrCompareExpr {
   AttrNotEqualsExpr(String var1, String var2) {
      super(var1, var2);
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
