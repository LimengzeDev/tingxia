package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

public class d extends a {
   private static final String a = "idmd5";
   private Context b;

   public d(Context var1) {
      super("idmd5");
      this.b = var1;
   }

   @Override
   public String f() {
      return DeviceConfig.getDeviceIdUmengMD5(this.b);
   }
}
