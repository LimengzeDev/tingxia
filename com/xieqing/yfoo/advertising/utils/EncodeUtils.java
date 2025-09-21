package com.xieqing.yfoo.advertising.utils;

import com.nmmedit.protect.NativeUtil;

public final class EncodeUtils {
   static {
      NativeUtil.classes2Init0(604);
   }

   private EncodeUtils() {
      throw new UnsupportedOperationException("u can't instantiate me...");
   }

   public static native byte[] base64Decode(String var0);

   public static native byte[] base64Decode(byte[] var0);

   public static native byte[] base64Encode(String var0);

   public static native byte[] base64Encode(byte[] var0);

   public static native String base64Encode2String(byte[] var0);

   public static native String binDecode(String var0);

   public static native String binEncode(String var0);

   public static native CharSequence htmlDecode(String var0);

   public static native String htmlEncode(CharSequence var0);

   public static native String urlDecode(String var0);

   public static native String urlDecode(String var0, String var1);

   public static native String urlEncode(String var0);

   public static native String urlEncode(String var0, String var1);
}
