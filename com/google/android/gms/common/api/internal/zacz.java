package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;

final class zacz extends com.google.android.gms.internal.base.zaq {
   final zada zaa;

   public zacz(zada var1, Looper var2) {
      super(var2);
      this.zaa = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void handleMessage(Message var1) {
      int var2 = var1.what;
      if (var2 != 0) {
         if (var2 != 1) {
            var2 = var1.what;
            StringBuilder var50 = new StringBuilder(70);
            var50.append("TransformationResultHandler received unknown message type: ");
            var50.append(var2);
            Log.e("TransformedResultImpl", var50.toString());
         } else {
            RuntimeException var53 = (RuntimeException)var1.obj;
            String var48 = String.valueOf(var53.getMessage());
            String var49;
            if (var48.length() != 0) {
               var49 = "Runtime exception on the transformation worker thread: ".concat(var48);
            } else {
               var49 = new String("Runtime exception on the transformation worker thread: ");
            }

            Log.e("TransformedResultImpl", var49);
            throw var53;
         }
      } else {
         PendingResult var4 = (PendingResult)var1.obj;
         Object var47 = zada.zad(this.zaa);
         synchronized (var47){} // $VF: monitorenter 

         Throwable var10000;
         label307: {
            zada var3;
            try {
               var3 = Preconditions.checkNotNull(zada.zac(this.zaa));
            } catch (Throwable var46) {
               var10000 = var46;
               boolean var10001 = false;
               break label307;
            }

            if (var4 == null) {
               try {
                  Status var54 = new Status(13, "Transform returned null");
                  zada.zag(var3, var54);
               } catch (Throwable var44) {
                  var10000 = var44;
                  boolean var55 = false;
                  break label307;
               }
            } else {
               label294: {
                  try {
                     if (var4 instanceof zacp) {
                        zada.zag(var3, ((zacp)var4).zaa());
                        break label294;
                     }
                  } catch (Throwable var45) {
                     var10000 = var45;
                     boolean var56 = false;
                     break label307;
                  }

                  try {
                     var3.zai(var4);
                  } catch (Throwable var43) {
                     var10000 = var43;
                     boolean var57 = false;
                     break label307;
                  }
               }
            }

            label283:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var42) {
               var10000 = var42;
               boolean var58 = false;
               break label283;
            }
         }

         while (true) {
            Throwable var52 = var10000;

            try {
               // $VF: monitorexit
               throw var52;
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var59 = false;
               continue;
            }
         }
      }
   }
}
