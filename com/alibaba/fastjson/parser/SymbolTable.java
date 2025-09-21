package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;

public class SymbolTable {
   private final int indexMask;
   private final String[] symbols;

   public SymbolTable(int var1) {
      this.indexMask = var1 - 1;
      this.symbols = new String[var1];
      this.addSymbol("$ref", 0, 4, 1185263);
      this.addSymbol(JSON.DEFAULT_TYPE_KEY, 0, JSON.DEFAULT_TYPE_KEY.length(), JSON.DEFAULT_TYPE_KEY.hashCode());
   }

   public static int hash(char[] var0, int var1, int var2) {
      int var3 = 0;
      int var4 = 0;

      while (var3 < var2) {
         var4 = var4 * 31 + var0[var1];
         var3++;
         var1++;
      }

      return var4;
   }

   private static String subString(String var0, int var1, int var2) {
      char[] var3 = new char[var2];
      var0.getChars(var1, var2 + var1, var3, 0);
      return new String(var3);
   }

   public String addSymbol(String var1, int var2, int var3, int var4) {
      return this.addSymbol(var1, var2, var3, var4, false);
   }

   public String addSymbol(String var1, int var2, int var3, int var4, boolean var5) {
      int var6 = this.indexMask & var4;
      String var7 = this.symbols[var6];
      if (var7 != null) {
         if (var4 == var7.hashCode() && var3 == var7.length() && var1.startsWith(var7, var2)) {
            return var7;
         } else {
            var1 = subString(var1, var2, var3);
            if (var5) {
               this.symbols[var6] = var1;
            }

            return var1;
         }
      } else {
         if (var3 != var1.length()) {
            var1 = subString(var1, var2, var3);
         }

         var1 = var1.intern();
         this.symbols[var6] = var1;
         return var1;
      }
   }

   public String addSymbol(char[] var1, int var2, int var3) {
      return this.addSymbol(var1, var2, var3, hash(var1, var2, var3));
   }

   public String addSymbol(char[] var1, int var2, int var3, int var4) {
      int var5 = this.indexMask & var4;
      String var8 = this.symbols[var5];
      if (var8 == null) {
         String var9 = new String(var1, var2, var3).intern();
         this.symbols[var5] = var9;
         return var9;
      } else {
         int var7 = var8.hashCode();
         boolean var6 = false;
         boolean var11 = var6;
         if (var4 == var7) {
            var11 = var6;
            if (var3 == var8.length()) {
               var4 = 0;

               while (true) {
                  if (var4 >= var3) {
                     var11 = true;
                     break;
                  }

                  if (var1[var2 + var4] != var8.charAt(var4)) {
                     var11 = var6;
                     break;
                  }

                  var4++;
               }
            }
         }

         return var11 ? var8 : new String(var1, var2, var3);
      }
   }
}
