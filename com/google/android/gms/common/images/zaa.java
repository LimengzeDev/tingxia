package com.google.android.gms.common.images;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.google.android.gms.common.internal.Asserts;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;

final class zaa implements Runnable {
   final ImageManager zaa;
   private final Uri zab;
   private final ParcelFileDescriptor zac;

   public zaa(ImageManager var1, Uri var2, ParcelFileDescriptor var3) {
      this.zaa = var1;
      this.zab = var2;
      this.zac = var3;
   }

   @Override
   public final void run() {
      Asserts.checkNotMainThread("LoadBitmapFromDiskRunnable can't be executed in the main thread");
      ParcelFileDescriptor var3 = this.zac;
      Bitmap var2 = null;
      boolean var1 = false;
      if (var3 != null) {
         label26: {
            try {
               var9 = BitmapFactory.decodeFileDescriptor(var3.getFileDescriptor());
            } catch (OutOfMemoryError var7) {
               String var4 = String.valueOf(this.zab);
               String.valueOf(var4).length();
               Log.e("ImageManager", "OOM while loading bitmap for uri: ".concat(String.valueOf(var4)), var7);
               var1 = true;
               break label26;
            }

            var2 = var9;
         }

         try {
            this.zac.close();
         } catch (IOException var6) {
            Log.e("ImageManager", "closed failed", var6);
         }
      } else {
         var2 = null;
         var1 = false;
      }

      CountDownLatch var10 = new CountDownLatch(1);
      ImageManager var11 = this.zaa;
      ImageManager.zab(var11).post(new zac(var11, this.zab, var2, var1, var10));

      try {
         var10.await();
      } catch (InterruptedException var5) {
         String var8 = String.valueOf(this.zab);
         String.valueOf(var8).length();
         Log.w("ImageManager", "Latch interrupted while posting ".concat(String.valueOf(var8)));
      }
   }
}
