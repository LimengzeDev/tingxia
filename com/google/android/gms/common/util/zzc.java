package com.google.android.gms.common.util;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class zzc {
   private static final Pattern zza = Pattern.compile("\\\\u[0-9a-fA-F]{4}");

   public static String zza(String var0) {
      String var1 = var0;
      if (!TextUtils.isEmpty(var0)) {
         Matcher var3 = zza.matcher(var0);
         StringBuffer var4 = null;

         while (var3.find()) {
            StringBuffer var2 = var4;
            if (var4 == null) {
               var2 = new StringBuffer();
            }

            var3.appendReplacement(var2, new String(Character.toChars(Integer.parseInt(var3.group().substring(2), 16))));
            var4 = var2;
         }

         if (var4 == null) {
            return var0;
         }

         var3.appendTail(var4);
         var1 = var4.toString();
      }

      return var1;
   }
}
