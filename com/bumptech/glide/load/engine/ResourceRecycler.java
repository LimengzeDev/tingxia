package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Handler.Callback;

class ResourceRecycler {
   private final Handler handler = new Handler(Looper.getMainLooper(), new ResourceRecycler.ResourceRecyclerCallback());
   private boolean isRecycling;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void recycle(Resource<?> var1, boolean var2) {
      synchronized (this){} // $VF: monitorenter 

      label89: {
         Throwable var10000;
         label88: {
            label87: {
               try {
                  if (this.isRecycling) {
                     break label87;
                  }
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var10001 = false;
                  break label88;
               }

               if (!var2) {
                  try {
                     this.isRecycling = true;
                     var1.recycle();
                     this.isRecycling = false;
                     break label89;
                  } catch (Throwable var12) {
                     var10000 = var12;
                     boolean var16 = false;
                     break label88;
                  }
               }
            }

            label81:
            try {
               this.handler.obtainMessage(1, var1).sendToTarget();
               break label89;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var17 = false;
               break label81;
            }
         }

         Throwable var15 = var10000;
         // $VF: monitorexit
         throw var15;
      }

      // $VF: monitorexit
   }

   private static final class ResourceRecyclerCallback implements Callback {
      static final int RECYCLE_RESOURCE = 1;

      ResourceRecyclerCallback() {
      }

      public boolean handleMessage(Message var1) {
         if (var1.what == 1) {
            ((Resource)var1.obj).recycle();
            return true;
         } else {
            return false;
         }
      }
   }
}
