package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Asserts;

final class zab implements Runnable {
   final ImageManager zaa;
   private final zag zab;

   public zab(ImageManager var1, zag var2) {
      this.zaa = var1;
      this.zab = var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void run() {
      Asserts.checkMainThread("LoadImageRunnable must be executed on the main thread");
      ImageManager.ImageReceiver var1 = (ImageManager.ImageReceiver)ImageManager.zag(this.zaa).get(this.zab);
      if (var1 != null) {
         ImageManager.zag(this.zaa).remove(this.zab);
         var1.zac(this.zab);
      }

      zag var16 = this.zab;
      zad var3 = var16.zaa;
      Uri var2 = var3.zaa;
      if (var2 == null) {
         ImageManager var25 = this.zaa;
         var16.zab(ImageManager.zaa(var25), ImageManager.zac(var25), true);
      } else {
         Long var17 = (Long)ImageManager.zaf(this.zaa).get(var2);
         if (var17 != null) {
            if (SystemClock.elapsedRealtime() - var17 < 3600000L) {
               zag var20 = this.zab;
               ImageManager var24 = this.zaa;
               var20.zab(ImageManager.zaa(var24), ImageManager.zac(var24), true);
               return;
            }

            ImageManager.zaf(this.zaa).remove(var3.zaa);
         }

         this.zab.zaa(null, false, true, false);
         ImageManager.ImageReceiver var21 = (ImageManager.ImageReceiver)ImageManager.zah(this.zaa).get(var3.zaa);
         var1 = var21;
         if (var21 == null) {
            var1 = this.zaa.new ImageReceiver(this.zaa, var3.zaa);
            ImageManager.zah(this.zaa).put(var3.zaa, var1);
         }

         var1.zab(this.zab);
         zag var22 = this.zab;
         if (!(var22 instanceof zaf)) {
            ImageManager.zag(this.zaa).put(var22, var1);
         }

         var2 = (Uri)ImageManager.zad();
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label148: {
            try {
               if (!ImageManager.zae().contains(var3.zaa)) {
                  ImageManager.zae().add(var3.zaa);
                  var1.zad();
               }
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label148;
            }

            label145:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var26 = false;
               break label145;
            }
         }

         while (true) {
            Throwable var19 = var10000;

            try {
               // $VF: monitorexit
               throw var19;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var27 = false;
               continue;
            }
         }
      }
   }
}
