package org.litepal.util;

import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.text.TextUtils;
import org.litepal.LitePalApplication;

public class SharedUtil {
   private static final String LITEPAL_PREPS = "litepal_prefs";
   private static final String VERSION = "litepal_version";

   public static int getLastVersion(String var0) {
      SharedPreferences var2 = LitePalApplication.getContext().getSharedPreferences("litepal_prefs", 0);
      if (TextUtils.isEmpty(var0)) {
         return var2.getInt("litepal_version", 0);
      } else {
         String var1 = var0;
         if (var0.endsWith(".db")) {
            var1 = var0.replace(".db", "");
         }

         StringBuilder var3 = new StringBuilder();
         var3.append("litepal_version_");
         var3.append(var1);
         return var2.getInt(var3.toString(), 0);
      }
   }

   public static void removeVersion(String var0) {
      Editor var2 = LitePalApplication.getContext().getSharedPreferences("litepal_prefs", 0).edit();
      if (TextUtils.isEmpty(var0)) {
         var2.remove("litepal_version");
      } else {
         String var1 = var0;
         if (var0.endsWith(".db")) {
            var1 = var0.replace(".db", "");
         }

         StringBuilder var3 = new StringBuilder();
         var3.append("litepal_version_");
         var3.append(var1);
         var2.remove(var3.toString());
      }

      var2.apply();
   }

   public static void updateVersion(String var0, int var1) {
      Editor var3 = LitePalApplication.getContext().getSharedPreferences("litepal_prefs", 0).edit();
      if (TextUtils.isEmpty(var0)) {
         var3.putInt("litepal_version", var1);
      } else {
         String var2 = var0;
         if (var0.endsWith(".db")) {
            var2 = var0.replace(".db", "");
         }

         StringBuilder var4 = new StringBuilder();
         var4.append("litepal_version_");
         var4.append(var2);
         var3.putInt(var4.toString(), var1);
      }

      var3.apply();
   }
}
