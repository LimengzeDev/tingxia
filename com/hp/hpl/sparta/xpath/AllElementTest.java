package com.hp.hpl.sparta.xpath;

public class AllElementTest extends NodeTest {
   static final AllElementTest INSTANCE = new AllElementTest();

   private AllElementTest() {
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
      return "*";
   }
}
