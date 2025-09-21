package com.listendown.music.utils;

import android.content.Context;
import com.nmmedit.protect.NativeUtil;

public class SizeUtils {
   static {
      NativeUtil.classes2Init0(802);
   }

   public static native int dp2px(Context var0, float var1);

   public static native int getScreenWidth();

   public static native int px2dp(Context var0, float var1);

   public static native float px2sp(Context var0, float var1);

   public static native float sp2px(Context var0, float var1);
}
