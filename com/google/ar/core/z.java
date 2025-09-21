package com.google.ar.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

final class z extends BroadcastReceiver {
   final s a;

   z(s var1) {
      this.a = var1;
   }

   public final void onReceive(Context var1, Intent var2) {
      String var4 = var2.getAction();
      Bundle var5 = var2.getExtras();
      if ("com.google.android.play.core.install.ACTION_INSTALL_STATUS".equals(var4) && var5 != null && var5.containsKey("install.status")) {
         int var3 = var5.getInt("install.status");
         if (var3 != 1 && var3 != 2 && var3 != 3) {
            if (var3 == 4) {
               this.a.a(t.c);
               return;
            }

            if (var3 == 6) {
               this.a.a(t.b);
               return;
            }
         } else {
            this.a.a(t.a);
         }
      }
   }
}
