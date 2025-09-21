package com.luck.picture.lib.app;

import android.content.Context;
import com.luck.picture.lib.engine.PictureSelectorEngine;

public class PictureAppMaster implements IApp {
   private static PictureAppMaster mInstance;
   private IApp app;

   private PictureAppMaster() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static PictureAppMaster getInstance() {
      if (mInstance == null) {
         Class<PictureAppMaster> var0 = PictureAppMaster.class;
         synchronized (var0){} // $VF: monitorenter 

         Throwable var10000;
         label108: {
            try {
               if (mInstance == null) {
                  PictureAppMaster var1 = new PictureAppMaster();
                  mInstance = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label108;
            }

            label105:
            try {
               // $VF: monitorexit
               return mInstance;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label105;
            }
         }

         while (true) {
            Throwable var14 = var10000;

            try {
               // $VF: monitorexit
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var16 = false;
               continue;
            }
         }
      } else {
         return mInstance;
      }
   }

   public IApp getApp() {
      return this.app;
   }

   @Override
   public Context getAppContext() {
      IApp var1 = this.app;
      return var1 == null ? null : var1.getAppContext();
   }

   @Override
   public PictureSelectorEngine getPictureSelectorEngine() {
      IApp var1 = this.app;
      return var1 == null ? null : var1.getPictureSelectorEngine();
   }

   public void setApp(IApp var1) {
      this.app = var1;
   }
}
