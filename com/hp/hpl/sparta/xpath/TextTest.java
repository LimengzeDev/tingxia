package com.hp.hpl.sparta.xpath;

public class TextTest extends NodeTest {
   static final TextTest INSTANCE = new TextTest();

   private TextTest() {
   }

   @Override
   public void accept(Visitor var1) throws XPathException {
      var1.visit(this);
   }

   @Override
   public boolean isStringValue() {
      return true;
   }

   @Override
   public String toString() {
      return "text()";
   }
}
