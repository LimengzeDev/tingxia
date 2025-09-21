package com.umeng.commonsdk.statistics;

import com.umeng.commonsdk.statistics.common.ULog;

public class AnalyticsConstants {
   public static String[] APPLOG_URL_LIST = new String[]{UMServerURL.DEFAULT_URL, UMServerURL.SECONDARY_URL};
   public static final String CFG_FIELD_KEY = "cfgfd";
   public static boolean CHECK_DEVICE;
   public static final String LOG_TAG = "MobclickAgent";
   public static final String OS = "Android";
   public static final String SDK_TYPE = "Android";
   public static boolean SUB_PROCESS_EVENT;
   public static final boolean UM_DEBUG = ULog.DEBUG;
   public static final String ZERO_RESPONSE_FLAG = "iscfg";
   private static int commonDeviceType = 1;

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int getDeviceType() {
      Class<AnalyticsConstants> var2 = AnalyticsConstants.class;
      synchronized (var2){} // $VF: monitorenter 

      int var0;
      try {
         var0 = commonDeviceType;
      } finally {
         // $VF: monitorexit
      }

      return var0;
   }

   public static void setDeviceType(int var0) {
      commonDeviceType = var0;
   }
}
