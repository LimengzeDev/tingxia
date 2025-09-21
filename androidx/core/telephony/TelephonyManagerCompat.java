package androidx.core.telephony;

import android.os.Build.VERSION;
import android.telephony.TelephonyManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class TelephonyManagerCompat {
   private static Method sGetDeviceIdMethod;
   private static Method sGetSubIdMethod;

   private TelephonyManagerCompat() {
   }

   public static String getImei(TelephonyManager var0) {
      if (VERSION.SDK_INT >= 26) {
         return TelephonyManagerCompat.Api26Impl.getImei(var0);
      } else {
         if (VERSION.SDK_INT >= 22) {
            int var1 = getSubscriptionId(var0);
            if (var1 != Integer.MAX_VALUE && var1 != -1) {
               var1 = SubscriptionManagerCompat.getSlotIndex(var1);
               if (VERSION.SDK_INT >= 23) {
                  return TelephonyManagerCompat.Api23Impl.getDeviceId(var0, var1);
               }

               try {
                  if (sGetDeviceIdMethod == null) {
                     Method var2 = TelephonyManager.class.getDeclaredMethod("getDeviceId", int.class);
                     sGetDeviceIdMethod = var2;
                     var2.setAccessible(true);
                  }

                  return (String)sGetDeviceIdMethod.invoke(var0, var1);
               } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException var3) {
                  return null;
               }
            }
         }

         return var0.getDeviceId();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static int getSubscriptionId(TelephonyManager var0) {
      if (VERSION.SDK_INT >= 30) {
         return TelephonyManagerCompat.Api30Impl.getSubscriptionId(var0);
      } else {
         if (VERSION.SDK_INT >= 22) {
            try {
               if (sGetSubIdMethod == null) {
                  Method var2 = TelephonyManager.class.getDeclaredMethod("getSubId");
                  sGetSubIdMethod = var2;
                  var2.setAccessible(true);
               }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException var5) {
               boolean var10001 = false;
               return Integer.MAX_VALUE;
            }

            try {
               var6 = (Integer)sGetSubIdMethod.invoke(var0);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException var4) {
               boolean var7 = false;
               return Integer.MAX_VALUE;
            }

            if (var6 != null) {
               try {
                  if (var6 != -1) {
                     return var6;
                  }
               } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException var3) {
                  boolean var8 = false;
               }
            }
         }

         return Integer.MAX_VALUE;
      }
   }

   private static class Api23Impl {
      static String getDeviceId(TelephonyManager var0, int var1) {
         return var0.getDeviceId(var1);
      }
   }

   private static class Api26Impl {
      static String getImei(TelephonyManager var0) {
         return var0.getImei();
      }
   }

   private static class Api30Impl {
      static int getSubscriptionId(TelephonyManager var0) {
         return var0.getSubscriptionId();
      }
   }
}
