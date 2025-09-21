package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

public class f extends a {
   private static final String a = "imei";
   private Context b;

   public f(Context var1) {
      super("imei");
      this.b = var1;
   }

   @Override
   public String f() {
      return DeviceConfig.getImeiNew(this.b);
   }
}
