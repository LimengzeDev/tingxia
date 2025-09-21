package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;

final class zaal implements BaseGmsClient.ConnectionProgressReportCallbacks {
   private final WeakReference<zaaw> zaa;
   private final Api<?> zab;
   private final boolean zac;

   public zaal(zaaw var1, Api<?> var2, boolean var3) {
      this.zaa = new WeakReference<>(var1);
      this.zab = var2;
      this.zac = var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void onReportServiceBinding(ConnectionResult var1) {
      zaaw var3 = this.zaa.get();
      if (var3 != null) {
         boolean var2;
         if (Looper.myLooper() == zaaw.zak(var3).zag.getLooper()) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkState(var2, "onReportServiceBinding must be called on the GoogleApiClient handler thread");
         zaaw.zap(var3).lock();

         label129: {
            Throwable var10000;
            label135: {
               try {
                  var2 = zaaw.zaw(var3, 0);
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label135;
               }

               if (!var2) {
                  var17 = zaaw.zap(var3);
                  break label129;
               }

               try {
                  if (!var1.isSuccess()) {
                     zaaw.zat(var3, var1, this.zab, this.zac);
                  }
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var19 = false;
                  break label135;
               }

               try {
                  if (zaaw.zax(var3)) {
                     zaaw.zau(var3);
                  }
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var20 = false;
                  break label135;
               }

               var17 = zaaw.zap(var3);
               break label129;
            }

            Throwable var16 = var10000;
            zaaw.zap(var3).unlock();
            throw var16;
         }

         var17.unlock();
      }
   }
}
