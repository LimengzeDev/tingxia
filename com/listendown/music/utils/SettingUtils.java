package com.listendown.music.utils;

import com.nmmedit.protect.NativeUtil;

public class SettingUtils {
   static {
      NativeUtil.classes2Init0(743);
   }

   public static native boolean getBooleanSetting(String var0, boolean var1);

   public static native int getIntSetting(String var0, int var1);

   public static native long getLongSetting(String var0, long var1);

   public static native String getStringSetting(String var0, String var1);

   public static native void putBooleanSetting(String var0, boolean var1);

   public static native void putIntSetting(String var0, int var1);

   public static native void putLongSetting(String var0, long var1);

   public static native void putStringSetting(String var0, String var1);
}
