package com.alibaba.fastjson.asm;

public class MethodCollector {
   private int currentParameter;
   protected boolean debugInfoPresent;
   private final int ignoreCount;
   private final int paramCount;
   private final StringBuilder result;

   protected MethodCollector(int var1, int var2) {
      this.ignoreCount = var1;
      this.paramCount = var2;
      this.result = new StringBuilder();
      boolean var3 = false;
      this.currentParameter = 0;
      if (var2 == 0) {
         var3 = true;
      }

      this.debugInfoPresent = var3;
   }

   protected String getResult() {
      String var1;
      if (this.result.length() != 0) {
         var1 = this.result.substring(1);
      } else {
         var1 = "";
      }

      return var1;
   }

   protected void visitLocalVariable(String var1, int var2) {
      int var3 = this.ignoreCount;
      if (var2 >= var3 && var2 < var3 + this.paramCount) {
         StringBuilder var4 = new StringBuilder();
         var4.append("arg");
         var4.append(this.currentParameter);
         if (!var1.equals(var4.toString())) {
            this.debugInfoPresent = true;
         }

         this.result.append(',');
         this.result.append(var1);
         this.currentParameter++;
      }
   }
}
