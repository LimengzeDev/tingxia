package com.listendown.music.utils;

import android.app.Application;
import android.content.Context;
import com.nmmedit.protect.NativeUtil;

public class DarkThemeUtil {
   public static final DarkThemeUtil INSTANCE = new DarkThemeUtil();
   public static final String KEY_MODE = "white_night_mode_sp";

   static {
      NativeUtil.classes2Init0(926);
   }

   private DarkThemeUtil() {
   }

   public static native void applyDayMode(Context var0);

   public static native void applyNightMode(Context var0);

   public static native void applySystemMode(Context var0);

   private static native int getNightModel(Context var0);

   public static native void init(Application var0);

   public static native boolean isDarkMode(Context var0);

   public static native boolean isDarkTheme(Context var0);

   public static native void restartApp(Context var0);

   public static native void setDarkTheme(boolean var0);

   public static native void setNightModel(Context var0, int var1);

   public static native boolean systemIsInDarkMode(Context var0);
}
