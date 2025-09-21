package com.umeng.commonsdk.framework;

import org.json.JSONObject;

public interface UMLogDataProtocol {
   void removeCacheData(Object var1);

   JSONObject setupReportData(long var1);

   void workEvent(Object var1, int var2);

   public static enum UMBusinessType {
      U_APP,
      U_INTERNAL,
      U_ZeroEnv;
      private static final UMLogDataProtocol.UMBusinessType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         UMLogDataProtocol.UMBusinessType var0 = new UMLogDataProtocol.UMBusinessType();
         U_APP = var0;
         UMLogDataProtocol.UMBusinessType var1 = new UMLogDataProtocol.UMBusinessType();
         U_INTERNAL = var1;
         UMLogDataProtocol.UMBusinessType var2 = new UMLogDataProtocol.UMBusinessType();
         U_ZeroEnv = var2;
         $VALUES = new UMLogDataProtocol.UMBusinessType[]{var0, var1, var2};
      }
   }
}
