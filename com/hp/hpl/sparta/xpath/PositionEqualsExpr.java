package com.hp.hpl.sparta.xpath;

public class PositionEqualsExpr extends BooleanExpr {
   private final int position_;

   public PositionEqualsExpr(int var1) {
      this.position_ = var1;
   }

   @Override
   public void accept(BooleanExprVisitor var1) throws XPathException {
      var1.visit(this);
   }

   public int getPosition() {
      return this.position_;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("[");
      var1.append(this.position_);
      var1.append("]");
      return var1.toString();
   }
}
