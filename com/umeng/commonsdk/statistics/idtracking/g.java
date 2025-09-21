package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

public class g extends a {
   private static final String a = "mac";
   private Context b;

   public g(Context var1) {
      super("mac");
      this.b = var1;
   }

   @Override
   public String f() {
      String var1;
      try {
         var1 = DeviceConfig.getMac(this.b);
      } catch (Exception var2) {
         if (AnalyticsConstants.UM_DEBUG) {
            var2.printStackTrace();
         }

         UMCrashManager.reportCrash(this.b, var2);
         var1 = null;
      }

      return var1;
   }
}
