package com.efs.sdk.base.core.util.a;

import android.os.HandlerThread;

public final class a {
   public static HandlerThread a;

   static {
      HandlerThread var0 = new HandlerThread("efs-base", 10);
      a = var0;
      var0.start();
   }
}
