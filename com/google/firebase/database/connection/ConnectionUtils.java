package com.google.firebase.database.connection;

import java.util.ArrayList;
import java.util.List;

public class ConnectionUtils {
   public static void hardAssert(boolean var0) {
      hardAssert(var0, "");
   }

   public static void hardAssert(boolean var0, String var1, Object... var2) {
      if (!var0) {
         StringBuilder var3 = new StringBuilder();
         var3.append("hardAssert failed: ");
         var3.append(String.format(var1, var2));
         throw new AssertionError(var3.toString());
      }
   }

   public static Long longFromObject(Object var0) {
      if (var0 instanceof Integer) {
         return (long)((Integer)var0).intValue();
      } else {
         return var0 instanceof Long ? (Long)var0 : null;
      }
   }

   public static String pathToString(List<String> var0) {
      if (var0.isEmpty()) {
         return "/";
      } else {
         StringBuilder var2 = new StringBuilder();
         boolean var1 = true;

         for (String var4 : var0) {
            if (!var1) {
               var2.append("/");
            }

            var1 = false;
            var2.append(var4);
         }

         return var2.toString();
      }
   }

   public static List<String> stringToPath(String var0) {
      ArrayList var2 = new ArrayList();
      String[] var3 = var0.split("/", -1);

      for (int var1 = 0; var1 < var3.length; var1++) {
         if (!var3[var1].isEmpty()) {
            var2.add(var3[var1]);
         }
      }

      return var2;
   }
}
