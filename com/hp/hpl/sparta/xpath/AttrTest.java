package com.hp.hpl.sparta.xpath;

public class AttrTest extends NodeTest {
   private final String attrName_;

   AttrTest(String var1) {
      this.attrName_ = var1;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visit(this);
   }

   public String getAttrName() {
      return this.attrName_;
   }

   @Override
   public boolean isStringValue() {
      return true;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("@");
      var1.append(this.attrName_);
      return var1.toString();
   }
}
