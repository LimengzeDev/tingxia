package com.hp.hpl.sparta.xpath;

public class ParentNodeTest extends NodeTest {
   static final ParentNodeTest INSTANCE = new ParentNodeTest();

   private ParentNodeTest() {
   }

   @Override
   public void accept(Visitor var1) throws XPathException {
      var1.visit(this);
   }

   @Override
   public boolean isStringValue() {
      return false;
   }

   @Override
   public String toString() {
      return "..";
   }
}
