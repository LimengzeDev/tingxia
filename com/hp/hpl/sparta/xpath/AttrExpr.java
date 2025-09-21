package com.hp.hpl.sparta.xpath;

public abstract class AttrExpr extends BooleanExpr {
   private final String attrName_;

   AttrExpr(String var1) {
      this.attrName_ = var1;
   }

   public String getAttrName() {
      return this.attrName_;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("@");
      var1.append(this.attrName_);
      return var1.toString();
   }
}
