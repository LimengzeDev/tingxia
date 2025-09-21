package com.hp.hpl.sparta;

import java.io.IOException;
import java.io.Writer;
import java.util.Enumeration;

public class Text extends Node {
   private StringBuffer text_;

   public Text(char var1) {
      StringBuffer var2 = new StringBuffer();
      this.text_ = var2;
      var2.append(var1);
   }

   public Text(String var1) {
      this.text_ = new StringBuffer(var1);
   }

   public void appendData(char var1) {
      this.text_.append(var1);
      this.notifyObservers();
   }

   public void appendData(String var1) {
      this.text_.append(var1);
      this.notifyObservers();
   }

   public void appendData(char[] var1, int var2, int var3) {
      this.text_.append(var1, var2, var3);
      this.notifyObservers();
   }

   @Override
   public Object clone() {
      return new Text(this.text_.toString());
   }

   @Override
   protected int computeHashCode() {
      return this.text_.toString().hashCode();
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Text)) {
         return false;
      } else {
         var1 = var1;
         return this.text_.toString().equals(var1.text_.toString());
      }
   }

   public String getData() {
      return this.text_.toString();
   }

   public void setData(String var1) {
      this.text_ = new StringBuffer(var1);
      this.notifyObservers();
   }

   @Override
   void toString(Writer var1) throws IOException {
      var1.write(this.text_.toString());
   }

   @Override
   void toXml(Writer var1) throws IOException {
      String var2 = this.text_.toString();
      if (var2.length() < 50) {
         htmlEncode(var1, var2);
      } else {
         var1.write("<![CDATA[");
         var1.write(var2);
         var1.write("]]>");
      }
   }

   @Override
   public Element xpathSelectElement(String var1) {
      throw new Error("Sorry, not implemented");
   }

   @Override
   public Enumeration xpathSelectElements(String var1) {
      throw new Error("Sorry, not implemented");
   }

   @Override
   public String xpathSelectString(String var1) {
      throw new Error("Sorry, not implemented");
   }

   @Override
   public Enumeration xpathSelectStrings(String var1) {
      throw new Error("Sorry, not implemented");
   }
}
