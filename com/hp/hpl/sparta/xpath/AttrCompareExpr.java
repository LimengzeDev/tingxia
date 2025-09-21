package com.hp.hpl.sparta.xpath;

import com.hp.hpl.sparta.Sparta;

public abstract class AttrCompareExpr extends AttrExpr {
   private final String attrValue_;

   AttrCompareExpr(String var1, String var2) {
      super(var1);
      this.attrValue_ = Sparta.intern(var2);
   }

   public String getAttrValue() {
      return this.attrValue_;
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
