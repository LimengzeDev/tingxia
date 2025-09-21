package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

public class c extends a {
   private static final String a = "idfa";
   private Context b;

   public c(Context var1) {
      super("idfa");
      this.b = var1;
   }

   @Override
   public String f() {
      return DeviceConfig.getIdfa(this.b);
   }
}
