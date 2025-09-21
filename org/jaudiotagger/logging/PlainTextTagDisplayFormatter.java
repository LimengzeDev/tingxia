package org.jaudiotagger.logging;

public class PlainTextTagDisplayFormatter extends AbstractTagDisplayFormatter {
   private static PlainTextTagDisplayFormatter formatter;
   StringBuffer indent;
   StringBuffer sb = new StringBuffer();

   public PlainTextTagDisplayFormatter() {
      this.indent = new StringBuffer();
   }

   public static AbstractTagDisplayFormatter getInstanceOf() {
      if (formatter == null) {
         formatter = new PlainTextTagDisplayFormatter();
      }

      return formatter;
   }

   @Override
   public void addElement(String var1, int var2) {
      this.addElement(var1, String.valueOf(var2));
   }

   @Override
   public void addElement(String var1, String var2) {
      StringBuffer var3 = this.sb;
      var3.append(this.indent);
      var3.append(var1);
      var3.append(":");
      var3.append(var2);
      var3.append('\n');
   }

   @Override
   public void addElement(String var1, boolean var2) {
      this.addElement(var1, String.valueOf(var2));
   }

   @Override
   public void closeHeadingElement(String var1) {
      this.decreaseLevel();
   }

   public void decreaseLevel() {
      this.level--;
      StringBuffer var1 = this.indent;
      this.indent = new StringBuffer(var1.substring(0, var1.length() - 2));
   }

   public void increaseLevel() {
      this.level++;
      this.indent.append("  ");
   }

   @Override
   public void openHeadingElement(String var1, int var2) {
      this.openHeadingElement(var1, String.valueOf(var2));
   }

   @Override
   public void openHeadingElement(String var1, String var2) {
      this.addElement(var1, var2);
      this.increaseLevel();
   }

   @Override
   public void openHeadingElement(String var1, boolean var2) {
      this.openHeadingElement(var1, String.valueOf(var2));
   }

   @Override
   public String toString() {
      return this.sb.toString();
   }
}
