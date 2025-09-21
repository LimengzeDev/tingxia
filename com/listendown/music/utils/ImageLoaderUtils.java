package com.listendown.music.utils;

import android.app.Activity;
import android.content.Context;
import com.nmmedit.protect.NativeUtil;

public class ImageLoaderUtils {
   static {
      NativeUtil.classes2Init0(522);
   }

   public static native boolean assertValidRequest(Context var0);

   private static native boolean isDestroy(Activity var0);
}
