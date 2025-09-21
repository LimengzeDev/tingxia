package androidx.core.telephony;

import android.os.Build.VERSION;
import android.telephony.SubscriptionManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class SubscriptionManagerCompat {
   private static Method sGetSlotIndexMethod;

   private SubscriptionManagerCompat() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static int getSlotIndex(int var0) {
      if (var0 == -1) {
         return -1;
      } else if (VERSION.SDK_INT >= 29) {
         return SubscriptionManagerCompat.Api29Impl.getSlotIndex(var0);
      } else {
         label65: {
            label53: {
               try {
                  if (sGetSlotIndexMethod != null) {
                     break label65;
                  }

                  if (VERSION.SDK_INT >= 26) {
                     sGetSlotIndexMethod = SubscriptionManager.class.getDeclaredMethod("getSlotIndex", int.class);
                     break label53;
                  }
               } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException var6) {
                  boolean var10001 = false;
                  return -1;
               }

               try {
                  sGetSlotIndexMethod = SubscriptionManager.class.getDeclaredMethod("getSlotId", int.class);
               } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException var5) {
                  boolean var7 = false;
                  return -1;
               }
            }

            try {
               sGetSlotIndexMethod.setAccessible(true);
            } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException var4) {
               boolean var8 = false;
               return -1;
            }
         }

         Integer var1;
         try {
            var1 = (Integer)sGetSlotIndexMethod.invoke(null, var0);
         } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException var3) {
            boolean var9 = false;
            return -1;
         }

         if (var1 != null) {
            try {
               return var1;
            } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException var2) {
               boolean var10 = false;
            }
         }

         return -1;
      }
   }

   private static class Api29Impl {
      static int getSlotIndex(int var0) {
         return SubscriptionManager.getSlotIndex(var0);
      }
   }
}
