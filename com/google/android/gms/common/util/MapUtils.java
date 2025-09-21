package com.google.android.gms.common.util;

import java.util.HashMap;
import java.util.Iterator;

public class MapUtils {
   public static void writeStringMapToJson(StringBuilder var0, HashMap<String, String> var1) {
      var0.append("{");
      Iterator var4 = var1.keySet().iterator();

      for (boolean var2 = true; var4.hasNext(); var2 = false) {
         String var5 = (String)var4.next();
         if (!var2) {
            var0.append(",");
         }

         String var3 = (String)var1.get(var5);
         var0.append("\"");
         var0.append(var5);
         var0.append("\":");
         if (var3 == null) {
            var0.append("null");
         } else {
            var0.append("\"");
            var0.append(var3);
            var0.append("\"");
         }
      }

      var0.append("}");
   }
}
