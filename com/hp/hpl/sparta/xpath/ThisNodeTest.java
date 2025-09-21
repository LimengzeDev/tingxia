package com.hp.hpl.sparta.xpath;

public class ThisNodeTest extends NodeTest {
   static final ThisNodeTest INSTANCE = new ThisNodeTest();

   private ThisNodeTest() {
   }

   @Override
   public void accept(Visitor var1) {
      var1.visit(this);
   }

   @Override
   public boolean isStringValue() {
      return false;
   }

   @Override
   public String toString() {
      return ".";
   }
}
