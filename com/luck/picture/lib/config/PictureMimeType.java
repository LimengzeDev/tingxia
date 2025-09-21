package com.luck.picture.lib.config;

import android.text.TextUtils;

public final class PictureMimeType {
   public static final String AMR = ".amr";
   public static final String AMR_Q = "audio/amr";
   public static final String AVI = ".avi";
   public static final String AVI_Q = "video/avi";
   public static final String BMP = ".bmp";
   public static final String CAMERA = "Camera";
   public static final String DCIM = "DCIM/Camera";
   public static final String GIF = ".gif";
   public static final String JPEG = ".jpeg";
   public static final String JPEG_Q = "image/jpeg";
   public static final String JPG = ".jpg";
   private static final String MIME_TYPE_3GP = "video/3gp";
   public static final String MIME_TYPE_AUDIO = "audio/mpeg";
   public static final String MIME_TYPE_AUDIO_AMR = "audio/amr";
   private static final String MIME_TYPE_AVI = "video/avi";
   private static final String MIME_TYPE_BMP = "image/bmp";
   private static final String MIME_TYPE_GIF = "image/gif";
   public static final String MIME_TYPE_IMAGE = "image/jpeg";
   public static final String MIME_TYPE_JPEG = "image/jpeg";
   private static final String MIME_TYPE_JPG = "image/jpg";
   private static final String MIME_TYPE_MP4 = "video/mp4";
   private static final String MIME_TYPE_MPEG = "video/mpeg";
   private static final String MIME_TYPE_PNG = "image/png";
   public static final String MIME_TYPE_PREFIX_AUDIO = "audio";
   public static final String MIME_TYPE_PREFIX_IMAGE = "image";
   public static final String MIME_TYPE_PREFIX_VIDEO = "video";
   public static final String MIME_TYPE_VIDEO = "video/mp4";
   private static final String MIME_TYPE_WAP_BMP = "image/vnd.wap.wbmp";
   private static final String MIME_TYPE_WEBP = "image/webp";
   private static final String MIME_TYPE_XMS_BMP = "image/x-ms-bmp";
   public static final String MP3 = ".mp3";
   public static final String MP3_Q = "audio/mpeg";
   public static final String MP4 = ".mp4";
   public static final String MP4_Q = "video/mp4";
   public static final String PNG = ".png";
   public static final String PNG_Q = "image/png";
   public static final String WAV = ".wav";
   public static final String WAV_Q = "audio/x-wav";
   public static final String WEBP = ".webp";

   public static String getLastImgSuffix(String var0) {
      try {
         return var0.substring(var0.lastIndexOf("/")).replace("/", ".");
      } catch (Exception var1) {
         var1.printStackTrace();
         return ".jpg";
      }
   }

   public static int getMimeType(String var0) {
      if (TextUtils.isEmpty(var0)) {
         return 1;
      } else if (var0.startsWith("video")) {
         return 2;
      } else {
         return var0.startsWith("audio") ? 3 : 1;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String getUrlToFileName(String var0) {
      String var3 = "";

      Exception var10000;
      label28: {
         int var1;
         try {
            var1 = var0.lastIndexOf("/");
         } catch (Exception var5) {
            var10000 = var5;
            boolean var10001 = false;
            break label28;
         }

         if (var1 == -1) {
            return var3;
         }

         try {
            return var0.substring(var1 + 1);
         } catch (Exception var4) {
            var10000 = var4;
            boolean var7 = false;
         }
      }

      Exception var6 = var10000;
      var6.printStackTrace();
      return var3;
   }

   public static boolean isContent(String var0) {
      return TextUtils.isEmpty(var0) ? false : var0.startsWith("content://");
   }

   public static boolean isHasAudio(String var0) {
      boolean var1;
      if (var0 != null && var0.startsWith("audio")) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isHasBmp(String var0) {
      boolean var2 = TextUtils.isEmpty(var0);
      boolean var1 = false;
      if (var2) {
         return false;
      } else {
         if (var0.startsWith(ofBMP()) || var0.startsWith(ofXmsBMP()) || var0.startsWith(ofWapBMP())) {
            var1 = true;
         }

         return var1;
      }
   }

   public static boolean isHasGif(String var0) {
      boolean var1;
      if (var0 == null || !var0.equals("image/gif") && !var0.equals("image/GIF")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isHasHttp(String var0) {
      boolean var2 = TextUtils.isEmpty(var0);
      boolean var1 = false;
      if (var2) {
         return false;
      } else {
         if (var0.startsWith("http") || var0.startsWith("https")) {
            var1 = true;
         }

         return var1;
      }
   }

   public static boolean isHasImage(String var0) {
      boolean var1;
      if (var0 != null && var0.startsWith("image")) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isHasVideo(String var0) {
      boolean var1;
      if (var0 != null && var0.startsWith("video")) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isHasWebp(String var0) {
      boolean var1;
      if (var0 != null && var0.equalsIgnoreCase("image/webp")) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isJPEG(String var0) {
      boolean var2 = TextUtils.isEmpty(var0);
      boolean var1 = false;
      if (var2) {
         return false;
      } else {
         if (var0.startsWith("image/jpeg") || var0.startsWith("image/jpg")) {
            var1 = true;
         }

         return var1;
      }
   }

   public static boolean isJPG(String var0) {
      return TextUtils.isEmpty(var0) ? false : var0.startsWith("image/jpg");
   }

   public static boolean isMimeTypeSame(String var0, String var1) {
      boolean var3 = TextUtils.isEmpty(var0);
      boolean var2 = true;
      if (var3) {
         return true;
      } else {
         if (getMimeType(var0) != getMimeType(var1)) {
            var2 = false;
         }

         return var2;
      }
   }

   public static boolean isUrlHasAudio(String var0) {
      boolean var1;
      if (!var0.toLowerCase().endsWith(".amr") && !var0.toLowerCase().endsWith(".mp3")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isUrlHasGif(String var0) {
      return var0.toLowerCase().endsWith(".gif");
   }

   public static boolean isUrlHasImage(String var0) {
      boolean var1;
      if (!var0.toLowerCase().endsWith(".jpg")
         && !var0.toLowerCase().endsWith(".jpeg")
         && !var0.toLowerCase().endsWith(".png")
         && !var0.toLowerCase().endsWith(".heic")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isUrlHasVideo(String var0) {
      return var0.toLowerCase().endsWith(".mp4");
   }

   public static boolean isUrlHasWebp(String var0) {
      return var0.toLowerCase().endsWith(".webp");
   }

   public static String of3GP() {
      return "video/3gp";
   }

   public static String ofAVI() {
      return "video/avi";
   }

   public static String ofBMP() {
      return "image/bmp";
   }

   public static String ofGIF() {
      return "image/gif";
   }

   public static String ofJPEG() {
      return "image/jpeg";
   }

   public static String ofMP4() {
      return "video/mp4";
   }

   public static String ofMPEG() {
      return "video/mpeg";
   }

   public static String ofPNG() {
      return "image/png";
   }

   public static String ofWEBP() {
      return "image/webp";
   }

   public static String ofWapBMP() {
      return "image/vnd.wap.wbmp";
   }

   public static String ofXmsBMP() {
      return "image/x-ms-bmp";
   }
}
