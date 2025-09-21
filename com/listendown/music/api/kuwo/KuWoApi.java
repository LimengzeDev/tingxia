package com.listendown.music.api.kuwo;

import com.nmmedit.protect.NativeUtil;

public class KuWoApi {
   private static final String TAG = "KuWoApi";

   static {
      NativeUtil.classes2Init0(256);
   }

   private static native byte[] AesEncrypt(byte[] var0, byte[] var1) throws Exception;

   public static native String base64Encode(byte[] var0);

   private static native String byteToHexString(byte[] var0);

   private static native String[] getCentreText(String var0, String var1, String var2);

   private static native String getCentreText2(String var0, String var1, String var2);

   public static native String getFormat(String var0);

   public static native void getKuWoMusic(String var0, String var1, KuWoApi.Callback var2);

   private static native byte[] gzip(byte[] var0);

   private static native String md5(String var0);

   private static native String[] regex(String var0, String var1);

   private static native byte[] unzip(byte[] var0);

   public interface Callback {
      void onMusicUrl(String var1);
   }

   public static class KuWoBr {
      public static final String _320kmp3 = "320kmp3";
      public static final String hr = "4000kflac";
      public static final String mp3 = "128kmp3";
      public static final String sq = "2000kflac";
   }
}
