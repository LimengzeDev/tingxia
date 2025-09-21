package com.hp.hpl.sparta.xpath;

public class AttrGreaterExpr extends AttrRelationalExpr {
   public AttrGreaterExpr(String var1, int var2) {
      super(var1, var2);
   }

   @Override
   public void accept(BooleanExprVisitor var1) throws XPathException {
      var1.visit(this);
   }

   @Override
   public String toString() {
      return this.toString(">");
   }
}
