package com.google.ar.core;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.ServiceConnection;
import android.content.IntentSender.SendIntentException;
import android.content.pm.PackageInstaller;
import android.content.pm.ResolveInfo;
import android.content.pm.PackageInstaller.SessionCallback;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.google.ar.core.exceptions.FatalException;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;

final class u {
   private final Queue a;
   private Context b;
   private com.google.ar.core.dependencies.i c;
   private final ServiceConnection d;
   private BroadcastReceiver e;
   private Context f;
   private PackageInstaller g;
   private SessionCallback h;
   private volatile int i;

   u() {
   }

   u(byte[] var1) {
      this();
      this.a = new ArrayDeque();
      this.i = 1;
      this.d = new v(this);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final void l(IBinder var1) {
      synchronized (this){} // $VF: monitorenter 

      label60: {
         Throwable var10000;
         label59: {
            try {
               com.google.ar.core.dependencies.i var8 = com.google.ar.core.dependencies.h.b(var1);
               Log.i("ARCore-InstallService", "Install service connected");
               this.c = var8;
               this.i = 3;
               var9 = this.a.iterator();
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label59;
            }

            while (true) {
               try {
                  if (!var9.hasNext()) {
                     break label60;
                  }

                  ((Runnable)var9.next()).run();
               } catch (Throwable var6) {
                  var10000 = var6;
                  boolean var11 = false;
                  break;
               }
            }
         }

         Throwable var10 = var10000;
         // $VF: monitorexit
         throw var10;
      }

      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final void m() {
      synchronized (this){} // $VF: monitorenter 

      try {
         Log.i("ARCore-InstallService", "Install service disconnected");
         this.i = 1;
         this.c = null;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final void n(Runnable var1) throws ad {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label177: {
         int var3;
         try {
            var3 = this.i;
         } catch (Throwable var33) {
            var10000 = var33;
            boolean var10001 = false;
            break label177;
         }

         int var2 = var3 - 1;
         if (var3 != 0) {
            if (var2 != 0) {
               label168:
               if (var2 != 1) {
                  if (var2 != 2) {
                     // $VF: monitorexit
                     return;
                  }

                  try {
                     var1.run();
                  } catch (Throwable var29) {
                     var10000 = var29;
                     boolean var36 = false;
                     break label168;
                  }

                  // $VF: monitorexit
                  return;
               } else {
                  label167: {
                     try {
                        this.a.offer(var1);
                     } catch (Throwable var30) {
                        var10000 = var30;
                        boolean var37 = false;
                        break label167;
                     }

                     // $VF: monitorexit
                     return;
                  }
               }
            } else {
               label170:
               try {
                  ad var34 = new ad();
                  throw var34;
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var38 = false;
                  break label170;
               }
            }
         } else {
            label173:
            try {
               throw null;
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var39 = false;
               break label173;
            }
         }
      }

      Throwable var35 = var10000;
      // $VF: monitorexit
      throw var35;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static void o(Activity var0, s var1) {
      ActivityNotFoundException var10000;
      label40: {
         j var4;
         Intent var5;
         Iterator var6;
         try {
            var5 = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.google.ar.core"));
            var4 = j.a();
            var6 = var0.getPackageManager().queryIntentActivities(var5, 65536).iterator();
         } catch (ActivityNotFoundException var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label40;
         }

         boolean var2;
         label36: {
            label35: {
               try {
                  while (var6.hasNext()) {
                     ResolveInfo var3 = (ResolveInfo)var6.next();
                     if (var3.activityInfo != null && var3.activityInfo.name.equals("com.sec.android.app.samsungapps.MainForChina")) {
                        break label35;
                     }
                  }
               } catch (ActivityNotFoundException var9) {
                  var10000 = var9;
                  boolean var11 = false;
                  break label40;
               }

               var2 = false;
               break label36;
            }

            var2 = true;
         }

         try {
            var4.b = var2 ^ true;
            var0.startActivity(var5);
            return;
         } catch (ActivityNotFoundException var7) {
            var10000 = var7;
            boolean var12 = false;
         }
      }

      ActivityNotFoundException var10 = var10000;
      var1.b(new FatalException("Failed to launch installer.", var10));
   }

   private static void p(Activity var0, Bundle var1, s var2) {
      PendingIntent var5 = (PendingIntent)var1.getParcelable("resolution.intent");
      if (var5 != null) {
         try {
            IntentSender var6 = var5.getIntentSender();
            Intent var3 = new Intent(var0, var0.getClass());
            var0.startIntentSenderForResult(var6, 1234, var3, 0, 0, 0);
         } catch (SendIntentException var4) {
            var2.b(new FatalException("Installation Intent failed", var4));
         }
      } else {
         Log.e("ARCore-InstallService", "Did not get pending intent.");
         var2.b(new FatalException("Installation intent failed to unparcel."));
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void a(Context var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.b = var1;
         Intent var2 = new Intent("com.google.android.play.core.install.BIND_INSTALL_SERVICE");
         if (!var1.bindService(var2.setPackage("com.android.vending"), this.d, 1)) {
            this.i = 1;
            this.b = null;
            Log.w("ARCore-InstallService", "bindService returned false.");
            var1.unbindService(this.d);
            return;
         }

         this.i = 2;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void b(Context var1, h var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         x var3 = new x(this, var1, var2);
         this.n(var3);
         return;
      } catch (ad var6) {
         Log.e("ARCore-InstallService", "Play Store install service could not be bound.");
         var2.a(ArCoreApk.Availability.UNKNOWN_ERROR);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void c() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label316: {
         int var1;
         try {
            var1 = this.i;
         } catch (Throwable var59) {
            var10000 = var59;
            boolean var10001 = false;
            break label316;
         }

         int var2 = var1 - 1;
         label313:
         if (var1 != 0) {
            if (var2 == 1 || var2 == 2) {
               try {
                  this.b.unbindService(this.d);
                  this.b = null;
                  this.i = 1;
               } catch (Throwable var57) {
                  var10000 = var57;
                  boolean var62 = false;
                  break label313;
               }
            }

            BroadcastReceiver var3;
            try {
               var3 = this.e;
            } catch (Throwable var56) {
               var10000 = var56;
               boolean var63 = false;
               break label313;
            }

            if (var3 != null) {
               try {
                  this.f.unregisterReceiver(var3);
               } catch (Throwable var55) {
                  var10000 = var55;
                  boolean var64 = false;
                  break label313;
               }
            }

            try {
               var60 = this.h;
            } catch (Throwable var54) {
               var10000 = var54;
               boolean var65 = false;
               break label313;
            }

            if (var60 == null) {
               // $VF: monitorexit
               return;
            }

            try {
               this.g.unregisterSessionCallback(var60);
               this.h = null;
            } catch (Throwable var53) {
               var10000 = var53;
               boolean var66 = false;
               break label313;
            }

            // $VF: monitorexit
            return;
         } else {
            label312:
            try {
               throw null;
            } catch (Throwable var58) {
               var10000 = var58;
               boolean var67 = false;
               break label312;
            }
         }
      }

      Throwable var61 = var10000;
      // $VF: monitorexit
      throw var61;
   }

   public final void d(Activity var1, s var2) {
      if (this.h == null) {
         this.g = var1.getPackageManager().getPackageInstaller();
         y var3 = new y(this, var2);
         this.h = var3;
         this.g.registerSessionCallback(var3);
      }

      if (this.e == null) {
         z var5 = new z(var2);
         this.e = var5;
         this.f = var1;
         var1.registerReceiver(var5, new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS"));
      }

      try {
         ac var6 = new ac(this, var1, var2);
         this.n(var6);
      } catch (ad var4) {
         Log.w("ARCore-InstallService", "requestInstall bind failed, launching fullscreen.");
         o(var1, var2);
      }
   }
}
