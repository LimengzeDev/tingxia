package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public final class a {
   public static String a(ArrayList<String> var0) {
      StringBuffer var5 = new StringBuffer();
      int var1 = 0;

      while (true) {
         int var2 = var0.size();
         String var3 = "map";
         if (var1 >= var2) {
            Collections.reverse(var0);

            for (int var7 = 0; var7 < var0.size(); var7++) {
               var3 = (String)var0.get(var7);
               if (var3.equals("list")) {
                  var2 = var7 - 1;
                  StringBuilder var12 = new StringBuilder("<");
                  var12.append((String)var0.get(var2));
                  var0.set(var2, var12.toString());
                  StringBuilder var13 = new StringBuilder();
                  var13.append((String)var0.get(0));
                  var13.append(">");
                  var0.set(0, var13.toString());
               } else if (var3.equals("map")) {
                  var2 = var7 - 1;
                  StringBuilder var14 = new StringBuilder("<");
                  var14.append((String)var0.get(var2));
                  var14.append(",");
                  var0.set(var2, var14.toString());
                  StringBuilder var15 = new StringBuilder();
                  var15.append((String)var0.get(0));
                  var15.append(">");
                  var0.set(0, var15.toString());
               } else if (var3.equals("Array")) {
                  var2 = var7 - 1;
                  StringBuilder var16 = new StringBuilder("<");
                  var16.append((String)var0.get(var2));
                  var0.set(var2, var16.toString());
                  StringBuilder var17 = new StringBuilder();
                  var17.append((String)var0.get(0));
                  var17.append(">");
                  var0.set(0, var17.toString());
               }
            }

            Collections.reverse(var0);
            Iterator var6 = var0.iterator();

            while (var6.hasNext()) {
               var5.append((String)var6.next());
            }

            return var5.toString();
         }

         String var4 = (String)var0.get(var1);
         if (var4.equals("java.lang.Integer") || var4.equals("int")) {
            var3 = "int32";
         } else if (var4.equals("java.lang.Boolean") || var4.equals("boolean")) {
            var3 = "bool";
         } else if (var4.equals("java.lang.Byte") || var4.equals("byte")) {
            var3 = "char";
         } else if (var4.equals("java.lang.Double") || var4.equals("double")) {
            var3 = "double";
         } else if (var4.equals("java.lang.Float") || var4.equals("float")) {
            var3 = "float";
         } else if (var4.equals("java.lang.Long") || var4.equals("long")) {
            var3 = "int64";
         } else if (!var4.equals("java.lang.Short") && !var4.equals("short")) {
            if (var4.equals("java.lang.Character")) {
               throw new IllegalArgumentException("can not support java.lang.Character");
            }

            if (var4.equals("java.lang.String")) {
               var3 = "string";
            } else if (var4.equals("java.util.List")) {
               var3 = "list";
            } else if (!var4.equals("java.util.Map")) {
               var3 = var4;
            }
         } else {
            var3 = "short";
         }

         var0.set(var1, var3);
         var1++;
      }
   }
}
