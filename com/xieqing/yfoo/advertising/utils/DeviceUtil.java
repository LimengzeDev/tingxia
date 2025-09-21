package com.xieqing.yfoo.advertising.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.nmmedit.protect.NativeUtil;

public class DeviceUtil {
   private static long appId;
   private static String deviceId;
   private static SharedPreferences sharedPreferences;

   static {
      NativeUtil.classes2Init0(239);
   }

   private static native String createUUID();

   public static native String getDeviceId();

   public static native void init(long var0, Context var2);
}
