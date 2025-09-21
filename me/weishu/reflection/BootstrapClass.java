package me.weishu.reflection;

import android.os.Build.VERSION;
import android.util.Log;
import java.lang.reflect.Method;

public final class BootstrapClass {
   private static final String TAG = "BootstrapClass";
   private static Object sVmRuntime;
   private static Method setHiddenApiExemptions;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      if (VERSION.SDK_INT >= 28) {
         label19:
         try {
            Method var1 = Class.class.getDeclaredMethod("forName", String.class);
            Method var0 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            Class var2 = (Class)var1.invoke(null, "dalvik.system.VMRuntime");
            var1 = (Method)var0.invoke(var2, "getRuntime", null);
            setHiddenApiExemptions = (Method)var0.invoke(var2, "setHiddenApiExemptions", new Class[]{String[].class});
            sVmRuntime = var1.invoke(null);
         } catch (Throwable var4) {
            Log.w("BootstrapClass", "reflect bootstrap failed:", var4);
            break label19;
         }
      }
   }

   public static boolean exempt(String var0) {
      return exempt(var0);
   }

   public static boolean exempt(String... var0) {
      Object var1 = sVmRuntime;
      if (var1 != null) {
         Method var2 = setHiddenApiExemptions;
         if (var2 != null) {
            try {
               var2.invoke(var1, var0);
               return true;
            } finally {
               return false;
            }
         }
      }

      return false;
   }

   public static boolean exemptAll() {
      return exempt("L");
   }
}
