package com.listendown.music.utils;

import android.content.Context;
import com.nmmedit.protect.NativeUtil;

public class TextUtil {
   private static final String TAG = "TextUtil";

   static {
      NativeUtil.classes2Init0(919);
   }

   public static native int DaoZhaoText(String var0, String var1, int var2);

   public static native String FilteringSuffix(String var0);

   public static native String ReadTextFile(String var0, String var1);

   public static native String covertSize(Context var0, long var1);

   public static native String covertSpeed(Context var0, long var1);

   public static native String filterText(String var0, String var1, String var2);

   public static native String filteringIllegalText(String var0);

   public static native String filtration(String var0, String var1, String var2);

   public static native String[] getCentreText(String var0, String var1, String var2);

   public static native String getCentreText2(String var0, String var1, String var2);

   public static native String getFileName(String var0);

   public static native String getFileNameSuffix(String var0);

   public static native String getMagnetHash(String var0);

   public static native String getTextCenter(String var0, int var1, int var2);

   public static native String getTextLeft(String var0, int var1);

   public static native String getTextRight(String var0, int var1);

   public static native String md5(String var0);

   public static native String[] regex(String var0, String var1);

   public static native double round(double var0, int var2);

   public static native int searchText(String var0, String var1, int var2);

   public static native String secToTime(int var0);

   public static native String timestamp2timeText(String var0);

   public static native String unitFormat(int var0);

   public native void TextArraySort(String[] var1);
}
