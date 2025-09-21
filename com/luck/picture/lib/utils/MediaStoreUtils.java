package com.luck.picture.lib.utils;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore.Images.Media;
import android.text.TextUtils;
import com.luck.picture.lib.config.PictureSelectionConfig;
import java.io.File;

public class MediaStoreUtils {
   public static ContentValues buildImageContentValues(String var0, String var1) {
      String var2 = ValueOf.toString(System.currentTimeMillis());
      ContentValues var3 = new ContentValues(3);
      if (TextUtils.isEmpty(var0)) {
         var3.put("_display_name", DateUtils.getCreateFileName("IMG_"));
      } else if (var0.lastIndexOf(".") == -1) {
         var3.put("_display_name", DateUtils.getCreateFileName("IMG_"));
      } else {
         var3.put("_display_name", var0.replaceAll(var0.substring(var0.lastIndexOf(".")), ""));
      }

      label22: {
         if (!TextUtils.isEmpty(var1)) {
            var0 = var1;
            if (!var1.startsWith("video")) {
               break label22;
            }
         }

         var0 = "image/jpeg";
      }

      var3.put("mime_type", var0);
      if (SdkVersionUtils.isQ()) {
         var3.put("datetaken", var2);
         var3.put("relative_path", "DCIM/Camera");
      }

      return var3;
   }

   public static ContentValues buildVideoContentValues(String var0, String var1) {
      String var2 = ValueOf.toString(System.currentTimeMillis());
      ContentValues var3 = new ContentValues(3);
      if (TextUtils.isEmpty(var0)) {
         var3.put("_display_name", DateUtils.getCreateFileName("VID_"));
      } else if (var0.lastIndexOf(".") == -1) {
         var3.put("_display_name", DateUtils.getCreateFileName("VID_"));
      } else {
         var3.put("_display_name", var0.replaceAll(var0.substring(var0.lastIndexOf(".")), ""));
      }

      label22: {
         if (!TextUtils.isEmpty(var1)) {
            var0 = var1;
            if (!var1.startsWith("image")) {
               break label22;
            }
         }

         var0 = "video/mp4";
      }

      var3.put("mime_type", var0);
      if (SdkVersionUtils.isQ()) {
         var3.put("datetaken", var2);
         var3.put("relative_path", Environment.DIRECTORY_MOVIES);
      }

      return var3;
   }

   public static Uri createCameraOutImageUri(Context var0, PictureSelectionConfig var1) {
      String var2;
      if (TextUtils.isEmpty(var1.outPutCameraImageFileName)) {
         var2 = "";
      } else if (var1.isOnlyCamera) {
         var2 = var1.outPutCameraImageFileName;
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append(System.currentTimeMillis());
         var5.append("_");
         var5.append(var1.outPutCameraImageFileName);
         var2 = var5.toString();
      }

      Uri var3;
      if (SdkVersionUtils.isQ() && TextUtils.isEmpty(var1.outPutCameraDir)) {
         Uri var7 = createImageUri(var0, var2, var1.cameraImageFormatForQ);
         String var4;
         if (var7 != null) {
            var4 = var7.toString();
         } else {
            var4 = null;
         }

         var1.cameraPath = var4;
         var3 = var7;
      } else {
         File var6 = PictureFileUtils.createCameraFile(var0, 1, var2, var1.cameraImageFormat, var1.outPutCameraDir);
         var1.cameraPath = var6.getAbsolutePath();
         var3 = PictureFileUtils.parUri(var0, var6);
      }

      return var3;
   }

   public static Uri createCameraOutVideoUri(Context var0, PictureSelectionConfig var1) {
      boolean var2 = TextUtils.isEmpty(var1.outPutCameraVideoFileName);
      String var4 = "";
      String var3;
      if (var2) {
         var3 = "";
      } else if (var1.isOnlyCamera) {
         var3 = var1.outPutCameraVideoFileName;
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append(System.currentTimeMillis());
         var7.append("_");
         var7.append(var1.outPutCameraVideoFileName);
         var3 = var7.toString();
      }

      Uri var5;
      if (SdkVersionUtils.isQ() && TextUtils.isEmpty(var1.outPutCameraDir)) {
         Uri var9 = createVideoUri(var0, var3, var1.cameraVideoFormatForQ);
         String var6 = var4;
         if (var9 != null) {
            var6 = var9.toString();
         }

         var1.cameraPath = var6;
         var5 = var9;
      } else {
         File var8 = PictureFileUtils.createCameraFile(var0, 2, var3, var1.cameraVideoFormat, var1.outPutCameraDir);
         var1.cameraPath = var8.getAbsolutePath();
         var5 = PictureFileUtils.parUri(var0, var8);
      }

      return var5;
   }

   public static Uri createImageUri(Context var0, String var1, String var2) {
      Context var3 = var0.getApplicationContext();
      Uri[] var5 = new Uri[]{null};
      String var4 = Environment.getExternalStorageState();
      ContentValues var6 = buildImageContentValues(var1, var2);
      if (var4.equals("mounted")) {
         var5[0] = var3.getContentResolver().insert(Media.EXTERNAL_CONTENT_URI, var6);
      } else {
         var5[0] = var3.getContentResolver().insert(Media.INTERNAL_CONTENT_URI, var6);
      }

      return var5[0];
   }

   public static Uri createVideoUri(Context var0, String var1, String var2) {
      var0 = var0.getApplicationContext();
      Uri[] var3 = new Uri[]{null};
      String var4 = Environment.getExternalStorageState();
      ContentValues var6 = buildVideoContentValues(var1, var2);
      if (var4.equals("mounted")) {
         var3[0] = var0.getContentResolver().insert(android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI, var6);
      } else {
         var3[0] = var0.getContentResolver().insert(android.provider.MediaStore.Video.Media.INTERNAL_CONTENT_URI, var6);
      }

      return var3[0];
   }
}
