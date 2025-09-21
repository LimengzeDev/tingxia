package com.google.ar.core;

import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;

final class s {
   boolean a;
   final InstallActivity b;

   s(InstallActivity var1) {
      this.b = var1;
      this.a = false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void a(t var1) {
      InstallActivity var3 = this.b;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label407: {
         try {
            if (this.a) {
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var76) {
            var10000 = var76;
            boolean var10001 = false;
            break label407;
         }

         int var2;
         try {
            InstallActivity.-$$Nest$fputlastEvent(this.b, var1);
            t var4 = t.a;
            ArCoreApk.UserMessageType var79 = ArCoreApk.UserMessageType.APPLICATION;
            ArCoreApk.Availability var80 = ArCoreApk.Availability.UNKNOWN_ERROR;
            var2 = var1.ordinal();
         } catch (Throwable var75) {
            var10000 = var75;
            boolean var82 = false;
            break label407;
         }

         label394:
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 == 2) {
                  try {
                     if (!InstallActivity.-$$Nest$fgetwaitingForCompletion(this.b) && j.a().b) {
                        InstallActivity.-$$Nest$mcloseInstaller(this.b);
                     }
                  } catch (Throwable var73) {
                     var10000 = var73;
                     boolean var83 = false;
                     break label394;
                  }

                  try {
                     InstallActivity.-$$Nest$mfinishWithFailure(this.b, null);
                  } catch (Throwable var72) {
                     var10000 = var72;
                     boolean var84 = false;
                     break label394;
                  }
               }
            } else {
               try {
                  InstallActivity var81 = this.b;
                  UnavailableUserDeclinedInstallationException var77 = new UnavailableUserDeclinedInstallationException();
                  InstallActivity.-$$Nest$mfinishWithFailure(var81, var77);
               } catch (Throwable var71) {
                  var10000 = var71;
                  boolean var85 = false;
                  break label394;
               }
            }

            label379:
            try {
               this.a = true;
               // $VF: monitorexit
               return;
            } catch (Throwable var70) {
               var10000 = var70;
               boolean var86 = false;
               break label379;
            }
         } else {
            label393:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var74) {
               var10000 = var74;
               boolean var87 = false;
               break label393;
            }
         }
      }

      while (true) {
         Throwable var78 = var10000;

         try {
            // $VF: monitorexit
            throw var78;
         } catch (Throwable var69) {
            var10000 = var69;
            boolean var88 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void b(Exception var1) {
      InstallActivity var2 = this.b;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label97: {
         try {
            if (this.a) {
               // $VF: monitorexit
               return;
            }

            this.a = true;
            InstallActivity.-$$Nest$fputlastEvent(this.b, t.b);
            InstallActivity.-$$Nest$mfinishWithFailure(this.b, var1);
            // $VF: monitorexit
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label97;
         }

         label90:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label90;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }
}
