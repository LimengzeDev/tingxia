package com.umeng.commonsdk.statistics.idtracking;

import com.umeng.commonsdk.statistics.common.DeviceConfig;

public class i extends a {
   private static final String a = "serial";

   public i() {
      super("serial");
   }

   @Override
   public String f() {
      return DeviceConfig.getSerial();
   }
}
