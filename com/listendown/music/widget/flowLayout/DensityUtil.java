package com.listendown.music.widget.flowLayout;

import android.content.Context;
import com.nmmedit.protect.NativeUtil;

public class DensityUtil {
   static {
      NativeUtil.classes2Init0(270);
   }

   public static native int dp2px(Context var0, float var1);

   public static native int getPx(Context var0, int var1);

   public static native float px2dp(Context var0, float var1);

   public static native float px2sp(Context var0, float var1);

   public static native int sp2px(Context var0, float var1);
}
