package com.hp.hpl.sparta.xpath;

import com.hp.hpl.sparta.Sparta;

public class ElementTest extends NodeTest {
   private final String tagName_;

   ElementTest(String var1) {
      this.tagName_ = Sparta.intern(var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visit(this);
   }

   public String getTagName() {
      return this.tagName_;
   }

   @Override
   public boolean isStringValue() {
      return false;
   }

   @Override
   public String toString() {
      return this.tagName_;
   }
}
