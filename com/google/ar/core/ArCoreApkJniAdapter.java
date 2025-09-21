package com.google.ar.core;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.google.ar.core.exceptions.ResourceExhaustedException;
import com.google.ar.core.exceptions.UnavailableApkTooOldException;
import com.google.ar.core.exceptions.UnavailableArcoreNotInstalledException;
import com.google.ar.core.exceptions.UnavailableDeviceNotCompatibleException;
import com.google.ar.core.exceptions.UnavailableSdkTooOldException;
import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;
import java.util.HashMap;
import java.util.Map;

final class ArCoreApkJniAdapter {
   private static final Map a;

   static {
      HashMap var0 = new HashMap();
      a = var0;
      var0.put(IllegalArgumentException.class, ae.b.E);
      var0.put(ResourceExhaustedException.class, ae.l.E);
      var0.put(UnavailableArcoreNotInstalledException.class, ae.z.E);
      var0.put(UnavailableDeviceNotCompatibleException.class, ae.A.E);
      var0.put(UnavailableApkTooOldException.class, ae.B.E);
      var0.put(UnavailableSdkTooOldException.class, ae.C.E);
      var0.put(UnavailableUserDeclinedInstallationException.class, ae.D.E);
   }

   private ArCoreApkJniAdapter() {
   }

   private static int a(Throwable var0) {
      Log.e("ARCore-ArCoreApkJniAdapter", "Exception details:", var0);
      Class var1 = var0.getClass();
      Map var2 = a;
      return var2.containsKey(var1) ? (Integer)var2.get(var1) : ae.c.E;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static int checkAvailability(Context var0) {
      try {
         return ArCoreApk.getInstance().checkAvailability(var0).nativeCode;
      } catch (Throwable var3) {
         a(var3);
         return ArCoreApk.Availability.UNKNOWN_ERROR.nativeCode;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static int requestInstall(Activity var0, boolean var1, int[] var2) throws UnavailableDeviceNotCompatibleException, UnavailableUserDeclinedInstallationException {
      try {
         var2[0] = ArCoreApk.getInstance().requestInstall(var0, var1).nativeCode;
         return ae.a.E;
      } catch (Throwable var5) {
         return a(var5);
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static int requestInstallCustom(Activity var0, boolean var1, int var2, int var3, int[] var4) throws UnavailableDeviceNotCompatibleException, UnavailableUserDeclinedInstallationException {
      try {
         var4[0] = ArCoreApk.getInstance().requestInstall(var0, var1, ArCoreApk.InstallBehavior.forNumber(var2), ArCoreApk.UserMessageType.forNumber(var3)).nativeCode;
         return ae.a.E;
      } catch (Throwable var6) {
         return a(var6);
      }
   }
}
