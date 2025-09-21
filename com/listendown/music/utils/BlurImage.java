package com.listendown.music.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.listendown.music.animation.ImageAnimation;
import com.nmmedit.protect.NativeUtil;

public class BlurImage {
   public static int IO_BUFFER_SIZE;
   private static final ImageAnimation imageAnimation = new ImageAnimation();

   static {
      NativeUtil.classes2Init0(296);
   }

   public static native void blurImage(Context var0, byte[] var1, int var2, BlurImage.CallbackListener var3);

   public static native void blurImage2(Activity var0, ImageView var1, byte[] var2, int var3);

   public static native void blurImage2(ImageView var0, byte[] var1, int var2);

   public static native void blurImage3(Activity var0, ImageView var1, String var2, int var3);

   public static native Bitmap doBlur(Bitmap var0, int var1, boolean var2);

   public static native Bitmap drawableToBitmap(Drawable var0);

   public static native Bitmap resizeImage(Bitmap var0, int var1, int var2);

   public static native Bitmap rsBlur(Context var0, Bitmap var1, int var2);

   public static native Bitmap toBlur(Bitmap var0, int var1);

   public static native Bitmap zoomBitmap(Bitmap var0, int var1);

   public interface CallbackListener {
      void onBlurFinish(Bitmap var1);
   }
}
