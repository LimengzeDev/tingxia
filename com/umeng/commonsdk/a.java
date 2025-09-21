package com.umeng.commonsdk;

import android.content.Context;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.reflect.Method;

public class a {
   private static Class<?> a;
   private static Method b;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      label90: {
         Class var0;
         try {
            var0 = Class.forName("com.umeng.commonsdk.UMInnerImpl");
         } catch (Throwable var12) {
            boolean var10001 = false;
            break label90;
         }

         label77:
         if (var0 != null) {
            try {
               a = var0;
               var13 = var0.getDeclaredMethod("initAndSendInternal", Context.class);
            } catch (Throwable var11) {
               boolean var14 = false;
               break label77;
            }

            if (var13 != null) {
               label79:
               try {
                  b = var13;
               } catch (Throwable var10) {
                  boolean var15 = false;
                  break label79;
               }
            }
         }
      }
   }

   public static void a(Context var0) {
      if (var0 != null && UMUtils.isMainProgress(var0)) {
         if (SdkVersion.SDK_TYPE != 1) {
            Class var1 = a;
            if (var1 != null) {
               Method var2 = b;
               if (var2 != null) {
                  try {
                     var2.invoke(var1, var0);
                  } finally {
                     return;
                  }
               }
            }
         } else {
            UMConfigureInternation.sendInternal(var0);
         }
      }
   }
}
