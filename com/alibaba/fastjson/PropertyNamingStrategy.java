package com.alibaba.fastjson;

public enum PropertyNamingStrategy {
   CamelCase,
   KebabCase,
   NeverUseThisValueExceptDefaultValue,
   NoChange,
   PascalCase,
   SnakeCase;
   private static final PropertyNamingStrategy[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      PropertyNamingStrategy var0 = new PropertyNamingStrategy();
      CamelCase = var0;
      PropertyNamingStrategy var1 = new PropertyNamingStrategy();
      PascalCase = var1;
      PropertyNamingStrategy var2 = new PropertyNamingStrategy();
      SnakeCase = var2;
      PropertyNamingStrategy var3 = new PropertyNamingStrategy();
      KebabCase = var3;
      PropertyNamingStrategy var4 = new PropertyNamingStrategy();
      NoChange = var4;
      PropertyNamingStrategy var5 = new PropertyNamingStrategy();
      NeverUseThisValueExceptDefaultValue = var5;
      $VALUES = new PropertyNamingStrategy[]{var0, var1, var2, var3, var4, var5};
   }

   public String translate(String var1) {
      int var5 = <unrepresentable>.$SwitchMap$com$alibaba$fastjson$PropertyNamingStrategy[this.ordinal()];
      byte var4 = 0;
      int var3 = 0;
      if (var5 != 1) {
         if (var5 != 2) {
            if (var5 != 3) {
               if (var5 != 4) {
                  return var1;
               } else {
                  char var14 = var1.charAt(0);
                  if (var14 >= 'A' && var14 <= 'Z') {
                     char[] var8 = var1.toCharArray();
                     var8[0] = (char)(var8[0] + ' ');
                     return new String(var8);
                  } else {
                     return var1;
                  }
               }
            } else {
               char var13 = var1.charAt(0);
               if (var13 >= 'a' && var13 <= 'z') {
                  char[] var7 = var1.toCharArray();
                  var7[0] = (char)(var7[0] - ' ');
                  return new String(var7);
               } else {
                  return var1;
               }
            }
         } else {
            StringBuilder var15;
            for (var15 = new StringBuilder(); var3 < var1.length(); var3++) {
               char var10 = var1.charAt(var3);
               if (var10 >= 'A' && var10 <= 'Z') {
                  var10 = (char)(var10 + ' ');
                  if (var3 > 0) {
                     var15.append('-');
                  }

                  var15.append(var10);
               } else {
                  var15.append(var10);
               }
            }

            return var15.toString();
         }
      } else {
         StringBuilder var6 = new StringBuilder();

         for (int var12 = var4; var12 < var1.length(); var12++) {
            char var2 = var1.charAt(var12);
            if (var2 >= 'A' && var2 <= 'Z') {
               var2 = (char)(var2 + ' ');
               if (var12 > 0) {
                  var6.append('_');
               }

               var6.append(var2);
            } else {
               var6.append(var2);
            }
         }

         return var6.toString();
      }
   }
}
