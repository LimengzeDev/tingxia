package com.listendown.music.utils;

import android.content.Context;
import com.nmmedit.protect.NativeUtil;

public class ShareUtils {
   static {
      NativeUtil.classes2Init0(310);
   }

   public static native void share(Context var0, String var1, String var2);

   public static native void shareAudio(Context var0, String var1, String var2);

   public static native void shareFileToQQ(Context var0, String var1);

   public static native void shareFileToQQ(Context var0, String... var1);

   public static native void shareFileToWechat(Context var0, String var1);

   public static native void shareFileToWechat(Context var0, String... var1);

   public static native void shareImage(Context var0, String var1, String var2);

   public static native void shareImageToQQ(Context var0, String var1);

   public static native void shareImageToQQ(Context var0, String... var1);

   public static native void shareImageToQzone(Context var0, String var1);

   public static native void shareImageToQzone(Context var0, String... var1);

   public static native void shareImageToWechat(Context var0, String var1);

   public static native void shareImageToWechat(Context var0, String... var1);

   public static native void shareImageToWechatCircle(Context var0, String var1);

   public static native void shareImageToWechatCircle(Context var0, String... var1);

   public static native void shareTextToQQ(Context var0, String var1);

   public static native void shareTextToWechat(Context var0, String var1);

   public static native void shareVideo(Context var0, String var1, String var2);
}
