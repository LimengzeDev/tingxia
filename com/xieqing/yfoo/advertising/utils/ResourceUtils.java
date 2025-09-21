package com.xieqing.yfoo.advertising.utils;

import android.content.Context;
import com.nmmedit.protect.NativeUtil;

public class ResourceUtils {
   private static Context sContext;

   static {
      NativeUtil.classes2Init0(552);
   }

   public static native int getAnimId(String var0);

   public static native int getColorId(String var0);

   public static native int getDimenId(String var0);

   public static native int getDrawableId(String var0);

   public static native int getId(String var0);

   public static native int getLayoutId(String var0);

   public static native int getStringId(String var0);

   public static native int getStyleId(String var0);

   public static final native int[] getStyleableIntArray(String var0);

   public static final native int getStyleableIntArrayIndex(String var0);

   public static native void init(Context var0);
}
