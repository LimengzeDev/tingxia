package com.listendown.music.help;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.luck.picture.lib.engine.ImageEngine;
import com.luck.picture.lib.interfaces.OnCallbackListener;
import com.nmmedit.protect.NativeUtil;

public class GlideEngine implements ImageEngine {
   private static GlideEngine instance;

   static {
      NativeUtil.classes2Init0(361);
   }

   private GlideEngine() {
   }

   public static native boolean assertValidRequest(Context var0);

   public static native GlideEngine createGlideEngine();

   private static native boolean isDestroy(Activity var0);

   @Override
   public native void loadAlbumCover(Context var1, String var2, ImageView var3);

   @Override
   public native void loadGridImage(Context var1, String var2, ImageView var3);

   @Override
   public native void loadImage(Context var1, String var2, ImageView var3);

   @Override
   public native void loadImageBitmap(Context var1, String var2, int var3, int var4, OnCallbackListener<Bitmap> var5);

   @Override
   public native void pauseRequests(Context var1);

   @Override
   public native void resumeRequests(Context var1);
}
