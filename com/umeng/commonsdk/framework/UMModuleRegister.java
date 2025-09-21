package com.umeng.commonsdk.framework;

import android.content.Context;
import java.util.HashMap;

public class UMModuleRegister {
   public static final String ANALYTICS = "analytics";
   public static final String APPSTATUS = "appstatus";
   private static final int APPSTATUS_SWITCH_HIGH = 37136;
   private static final int APPSTATUS_SWITCH_LOW = 37121;
   public static final String INNER = "internal";
   private static final int INNER_EVENT_VALUE_HIGH = 36864;
   private static final int INNER_EVENT_VALUE_LOW = 32769;
   public static final String PROCESS = "process";
   private static final int PROCESS_EVENT_VALUE_HIGH = 37120;
   private static final int PROCESS_EVENT_VALUE_LOW = 36945;
   public static final String PUSH = "push";
   private static final int PUSH_EVENT_VALUE_HIGH = 20480;
   private static final int PUSH_EVENT_VALUE_LOW = 16385;
   public static final String SHARE = "share";
   private static final int SHARE_EVENT_VALUE_HIGH = 28672;
   private static final int SHARE_EVENT_VALUE_LOW = 24577;
   private static Context mModuleAppContext;
   private static HashMap<String, UMLogDataProtocol> mModuleMap;

   public static String eventType2ModuleName(int var0) {
      String var2;
      if (var0 >= 16385 && var0 <= 20480) {
         var2 = "push";
      } else {
         var2 = "analytics";
      }

      String var1 = var2;
      if (var0 >= 24577) {
         var1 = var2;
         if (var0 <= 28672) {
            var1 = "share";
         }
      }

      var2 = var1;
      if (var0 >= 32769) {
         var2 = var1;
         if (var0 <= 36864) {
            var2 = "internal";
         }
      }

      var1 = var2;
      if (var0 >= 36945) {
         var1 = var2;
         if (var0 <= 37120) {
            var1 = "process";
         }
      }

      var2 = var1;
      if (var0 >= 37121) {
         var2 = var1;
         if (var0 <= 37136) {
            var2 = "appstatus";
         }
      }

      return var2;
   }

   public static Context getAppContext() {
      return mModuleAppContext;
   }

   public static UMLogDataProtocol getCallbackFromModuleName(String var0) {
      return mModuleMap.containsKey(var0) ? mModuleMap.get(var0) : null;
   }

   public static void registerAppContext(Context var0) {
      if (mModuleAppContext == null) {
         mModuleAppContext = var0.getApplicationContext();
      }
   }

   public static boolean registerCallback(int var0, UMLogDataProtocol var1) {
      if (mModuleMap == null) {
         mModuleMap = new HashMap<>();
      }

      String var2 = eventType2ModuleName(var0);
      if (!mModuleMap.containsKey(var2)) {
         mModuleMap.put(var2, var1);
      }

      return true;
   }
}
