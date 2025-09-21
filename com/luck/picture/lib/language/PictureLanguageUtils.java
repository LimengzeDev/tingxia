package com.luck.picture.lib.language;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.luck.picture.lib.utils.SpUtils;
import java.lang.ref.WeakReference;
import java.util.Locale;

public class PictureLanguageUtils {
   private static final String KEY_LOCALE = "KEY_LOCALE";
   private static final String VALUE_FOLLOW_SYSTEM = "VALUE_FOLLOW_SYSTEM";

   private PictureLanguageUtils() {
      throw new UnsupportedOperationException("u can't instantiate me...");
   }

   private static void applyLanguage(Context var0, Locale var1) {
      applyLanguage(var0, var1, false);
   }

   private static void applyLanguage(Context var0, Locale var1, boolean var2) {
      if (var2) {
         SpUtils.putString(var0, "KEY_LOCALE", "VALUE_FOLLOW_SYSTEM");
      } else {
         String var3 = var1.getLanguage();
         String var5 = var1.getCountry();
         StringBuilder var4 = new StringBuilder();
         var4.append(var3);
         var4.append("$");
         var4.append(var5);
         SpUtils.putString(var0, "KEY_LOCALE", var4.toString());
      }

      updateLanguage(var0, var1);
   }

   private static boolean equals(CharSequence var0, CharSequence var1) {
      if (var0 == var1) {
         return true;
      } else {
         if (var0 != null && var1 != null) {
            int var3 = var0.length();
            if (var3 == var1.length()) {
               if (var0 instanceof String && var1 instanceof String) {
                  return var0.equals(var1);
               }

               for (int var2 = 0; var2 < var3; var2++) {
                  if (var0.charAt(var2) != var1.charAt(var2)) {
                     return false;
                  }
               }

               return true;
            }
         }

         return false;
      }
   }

   public static void setAppLanguage(Context var0, int var1) {
      WeakReference var2 = new WeakReference<>(var0);
      if (var1 >= 0) {
         applyLanguage((Context)var2.get(), LocaleTransform.getLanguage(var1));
      } else {
         setDefaultLanguage((Context)var2.get());
      }
   }

   private static void setDefaultLanguage(Context var0) {
      Resources var3 = var0.getResources();
      Configuration var1 = var3.getConfiguration();
      DisplayMetrics var2 = var3.getDisplayMetrics();
      var1.setLocale(Locale.getDefault());
      var0.createConfigurationContext(var1);
      var3.updateConfiguration(var1, var2);
   }

   private static void updateLanguage(Context var0, Locale var1) {
      Resources var3 = var0.getResources();
      Configuration var2 = var3.getConfiguration();
      Locale var4 = var2.locale;
      if (!equals(var4.getLanguage(), var1.getLanguage()) || !equals(var4.getCountry(), var1.getCountry())) {
         DisplayMetrics var5 = var3.getDisplayMetrics();
         var2.setLocale(var1);
         var0.createConfigurationContext(var2);
         var3.updateConfiguration(var2, var5);
      }
   }
}
