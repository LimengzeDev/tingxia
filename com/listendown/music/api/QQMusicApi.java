package com.listendown.music.api;

import com.nmmedit.protect.NativeUtil;

public class QQMusicApi {
   private static final String TAG = "QQMusicApi";

   static {
      NativeUtil.classes2Init0(283);
   }

   public static native byte[] AesEncrypt(byte[] var0, byte[] var1);

   private static native String a();

   public static native String a(String var0);

   public static native String byteToHexString(byte[] var0);

   public static native String d();

   public static native String decodeToString(String var0);

   public static native void getMusic(String var0, String var1, String var2, QQMusicApi.Callback var3);

   public static native void getMusicLyric(String var0, QQMusicApi.LyricCallback var1);

   public static native byte[] gzip(byte[] var0);

   private static native String jsonData1(String var0, String var1, String var2, String var3);

   private static native String jsonData2(String var0, String var1, String var2, String var3, String var4, String var5, String var6);

   public static native String md5(String var0);

   public static native String qqSearchPostData(String var0, int var1);

   public static native byte[] unzip(byte[] var0);

   public interface Callback {
      void onMusicUrl(String var1);
   }

   public interface LyricCallback {
      void onLyric(String var1);
   }

   public static class Tone {
      public static final String _320kmp3 = "320kmp3";
      public static final String hq = "hq";
      public static final String hr = "hr";
      public static final String mp3 = "mp3";
      public static final String sq = "sq";
   }

   public static class Type {
      public static final String ku_gou = "ku_gou";
      public static final String ku_wo = "ku_wo";
      public static final String netease = "netease";
      public static final String qq = "qq";
   }
}
