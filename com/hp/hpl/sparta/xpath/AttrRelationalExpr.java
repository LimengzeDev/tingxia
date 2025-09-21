package com.hp.hpl.sparta.xpath;

public abstract class AttrRelationalExpr extends AttrExpr {
   private final int attrValue_;

   AttrRelationalExpr(String var1, int var2) {
      super(var1);
      this.attrValue_ = var2;
   }

   public double getAttrValue() {
      return (double)this.attrValue_;
   }

   protected String toString(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("[");
      var2.append(super.toString());
      var2.append(var1);
      var2.append("'");
      var2.append(this.attrValue_);
      var2.append("']");
      return var2.toString();
   }
}
