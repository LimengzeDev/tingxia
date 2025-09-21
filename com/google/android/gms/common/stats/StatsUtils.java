package com.google.android.gms.common.stats;

import android.os.Process;
import android.os.PowerManager.WakeLock;
import android.text.TextUtils;

@Deprecated
public class StatsUtils {
   public static String getEventKey(WakeLock var0, String var1) {
      String var2 = String.valueOf(String.valueOf((long)Process.myPid() << 32 | (long)System.identityHashCode(var0)));
      if (TextUtils.isEmpty(var1)) {
         var1 = "";
      }

      var1 = String.valueOf(var1);
      String var3;
      if (var1.length() != 0) {
         var3 = var2.concat(var1);
      } else {
         var3 = new String(var2);
      }

      return var3;
   }
}
