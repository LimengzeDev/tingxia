package com.google.android.gms.dynamite;

import android.os.Process;

final class zza extends Thread {
   zza(ThreadGroup var1, String var2) {
      super(var1, "GmsDynamite");
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void run() {
      Process.setThreadPriority(19);
      synchronized (this){} // $VF: monitorenter 

      while (true) {
         Throwable var10000;
         label96: {
            try {
               try {
                  this.wait();
                  continue;
               } catch (InterruptedException var16) {
               }
            } catch (Throwable var17) {
               var10000 = var17;
               boolean var10001 = false;
               break label96;
            }

            label91:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var18 = false;
               break label91;
            }
         }

         while (true) {
            Throwable var1 = var10000;

            try {
               // $VF: monitorexit
               throw var1;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var19 = false;
               continue;
            }
         }
      }
   }
}
