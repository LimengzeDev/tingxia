package com.google.ar.core;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

final class v implements ServiceConnection {
   final u a;

   v(u var1) {
      this.a = var1;
   }

   public final void onServiceConnected(ComponentName var1, IBinder var2) {
      u.g(this.a, var2);
   }

   public final void onServiceDisconnected(ComponentName var1) {
      u.h(this.a);
   }
}
