package androidx.core.text;

import android.icu.util.ULocale;
import android.os.Build.VERSION;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

public final class ICUCompat {
   private static final String TAG = "ICUCompat";
   private static Method sAddLikelySubtagsMethod;
   private static Method sGetScriptMethod;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static {
      label32:
      if (VERSION.SDK_INT < 21) {
         Exception var10000;
         label34: {
            Class var0;
            try {
               var0 = Class.forName("libcore.icu.ICU");
            } catch (Exception var3) {
               var10000 = var3;
               boolean var10001 = false;
               break label34;
            }

            if (var0 == null) {
               break label32;
            }

            try {
               sGetScriptMethod = var0.getMethod("getScript", String.class);
               sAddLikelySubtagsMethod = var0.getMethod("addLikelySubtags", String.class);
               break label32;
            } catch (Exception var2) {
               var10000 = var2;
               boolean var5 = false;
            }
         }

         Exception var4 = var10000;
         sGetScriptMethod = null;
         sAddLikelySubtagsMethod = null;
         Log.w("ICUCompat", var4);
      } else if (VERSION.SDK_INT < 24) {
         try {
            sAddLikelySubtagsMethod = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
         } catch (Exception var1) {
            throw new IllegalStateException(var1);
         }
      }
   }

   private ICUCompat() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static String addLikelySubtags(Locale var0) {
      String var6 = var0.toString();

      IllegalAccessException var9;
      label41: {
         label36: {
            Method var1;
            try {
               var1 = sAddLikelySubtagsMethod;
            } catch (IllegalAccessException var4) {
               var9 = var4;
               boolean var10 = false;
               break label41;
            } catch (InvocationTargetException var5) {
               var10000 = var5;
               boolean var10001 = false;
               break label36;
            }

            if (var1 == null) {
               return var6;
            }

            try {
               return (String)var1.invoke(null, var6);
            } catch (IllegalAccessException var2) {
               var9 = var2;
               boolean var12 = false;
               break label41;
            } catch (InvocationTargetException var3) {
               var10000 = var3;
               boolean var11 = false;
            }
         }

         InvocationTargetException var7 = var10000;
         Log.w("ICUCompat", var7);
         return var6;
      }

      IllegalAccessException var8 = var9;
      Log.w("ICUCompat", var8);
      return var6;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static String getScript(String var0) {
      IllegalAccessException var8;
      label37: {
         label32: {
            Method var1;
            try {
               var1 = sGetScriptMethod;
            } catch (IllegalAccessException var4) {
               var8 = var4;
               boolean var9 = false;
               break label37;
            } catch (InvocationTargetException var5) {
               var10000 = var5;
               boolean var10001 = false;
               break label32;
            }

            if (var1 == null) {
               return null;
            }

            try {
               return (String)var1.invoke(null, var0);
            } catch (IllegalAccessException var2) {
               var8 = var2;
               boolean var11 = false;
               break label37;
            } catch (InvocationTargetException var3) {
               var10000 = var3;
               boolean var10 = false;
            }
         }

         InvocationTargetException var6 = var10000;
         Log.w("ICUCompat", var6);
         return null;
      }

      IllegalAccessException var7 = var8;
      Log.w("ICUCompat", var7);
      return null;
   }

   public static String maximizeAndGetScript(Locale var0) {
      if (VERSION.SDK_INT >= 24) {
         return ULocale.addLikelySubtags(ULocale.forLocale(var0)).getScript();
      } else if (VERSION.SDK_INT >= 21) {
         try {
            return ((Locale)sAddLikelySubtagsMethod.invoke(null, var0)).getScript();
         } catch (InvocationTargetException var2) {
            Log.w("ICUCompat", var2);
         } catch (IllegalAccessException var3) {
            Log.w("ICUCompat", var3);
         }

         return var0.getScript();
      } else {
         String var4 = addLikelySubtags(var0);
         return var4 != null ? getScript(var4) : null;
      }
   }
}
