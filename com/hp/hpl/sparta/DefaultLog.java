package com.hp.hpl.sparta;

import java.io.PrintStream;

class DefaultLog implements ParseLog {
   @Override
   public void error(String var1, String var2, int var3) {
      PrintStream var5 = System.err;
      StringBuilder var4 = new StringBuilder();
      var4.append(var2);
      var4.append("(");
      var4.append(var3);
      var4.append("): ");
      var4.append(var1);
      var4.append(" (ERROR)");
      var5.println(var4.toString());
   }

   @Override
   public void note(String var1, String var2, int var3) {
      PrintStream var4 = System.out;
      StringBuilder var5 = new StringBuilder();
      var5.append(var2);
      var5.append("(");
      var5.append(var3);
      var5.append("): ");
      var5.append(var1);
      var5.append(" (NOTE)");
      var4.println(var5.toString());
   }

   @Override
   public void warning(String var1, String var2, int var3) {
      PrintStream var5 = System.out;
      StringBuilder var4 = new StringBuilder();
      var4.append(var2);
      var4.append("(");
      var4.append(var3);
      var4.append("): ");
      var4.append(var1);
      var4.append(" (WARNING)");
      var5.println(var4.toString());
   }
}
