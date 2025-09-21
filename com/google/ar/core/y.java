package com.google.ar.core;

import android.content.pm.PackageInstaller.SessionCallback;
import android.content.pm.PackageInstaller.SessionInfo;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;

final class y extends SessionCallback {
   final Map a;
   final s b;
   final u c;

   y(u var1, s var2) {
      this.c = var1;
      this.b = var2;
      this.a = new HashMap();
   }

   public final void onActiveChanged(int var1, boolean var2) {
   }

   public final void onBadgingChanged(int var1) {
   }

   public final void onCreated(int var1) {
      SessionInfo var2 = u.e(this.c).getSessionInfo(var1);
      this.a.put(var1, var2);
   }

   public final void onFinished(int var1, boolean var2) {
      SessionInfo var3 = (SessionInfo)this.a.remove(var1);
      if (var3 != null && "com.google.ar.core".equals(var3.getAppPackageName())) {
         Log.i("ARCore-InstallService", "Detected ARCore install completion");
         this.b.a(t.c);
      }
   }

   public final void onProgressChanged(int var1, float var2) {
   }
}
