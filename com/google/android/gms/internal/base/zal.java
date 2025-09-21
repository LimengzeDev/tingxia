package com.google.android.gms.internal.base;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;

public final class zal {
   public static final int zaa;

   static {
      int var1 = VERSION.SDK_INT;
      int var0 = 33554432;
      if (var1 < 31 && (VERSION.SDK_INT < 30 || VERSION.CODENAME.length() != 1 || VERSION.CODENAME.charAt(0) < 'S' || VERSION.CODENAME.charAt(0) > 'Z')) {
         var0 = 0;
      }

      zaa = var0;
   }

   public static PendingIntent zaa(Context var0, int var1, Intent var2, int var3) {
      return PendingIntent.getActivity(var0, var1, var2, var3);
   }
}
