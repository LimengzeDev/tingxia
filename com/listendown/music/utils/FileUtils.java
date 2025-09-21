package com.listendown.music.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.nmmedit.protect.NativeUtil;
import java.io.File;

public class FileUtils {
   static final boolean $assertionsDisabled = false;
   private static final String TAG = "FileUtils";

   static {
      NativeUtil.classes2Init0(262);
   }

   public static native boolean alterFileName(String var0, String var1);

   private static native void checkFileUriExposure();

   public static native String covertSize(Context var0, long var1);

   public static native void createDir(File var0);

   public static native boolean createDir(String var0);

   public static native boolean createOrExistsDir(File var0);

   public static native boolean createOrExistsFile(File var0);

   private static native boolean deleteDir(File var0);

   public static native boolean deleteDirectory(String var0);

   public static native boolean externalAvailable();

   private static native Uri file2Uri(File var0);

   public static native boolean fileIsExits(String var0);

   public static native String findFile(String var0, String var1);

   private static native String findSubFile(String var0, String var1, boolean var2);

   private static native Intent getAllIntent(String var0);

   private static native Intent getApkFileIntent(String var0);

   public static native Intent getAudioFileIntent(String var0);

   private static native Intent getChmFileIntent(String var0);

   private static native Intent getExcelFileIntent(String var0);

   public static native File getExternalDir(Context var0);

   public static native File getExternalDir(Context var0, String var1);

   public static native File getFileDir(Context var0);

   public static native File getFileDir(Context var0, String var1);

   public static native String getFileName(String var0);

   public static native String getFilePath(String var0, String var1);

   public static native String getFileSuffix(String var0);

   public static native String getFormatSize(long var0);

   private static native Intent getHtmlFileIntent(String var0);

   private static native Intent getImageFileIntent(String var0);

   private static native Intent getPdfFileIntent(String var0);

   private static native Intent getPptFileIntent(String var0);

   public static native File getRootDir();

   public static native File getRootDir(String var0);

   public static native String getSubFilePath(String var0, String var1);

   public static native String getSystemPublicDownloadDir();

   private static native Intent getTextFileIntent(String var0, boolean var1);

   public static native String getThisAppInstallDir(Context var0);

   private static native Intent getVideoFileIntent(String var0);

   private static native Intent getWordFileIntent(String var0);

   public static native boolean isAudioFile(String var0);

   public static native boolean isDirtory(String var0);

   public static native boolean isExists(String var0);

   public static native boolean isImageFile(String var0);

   public static native boolean isVideoFile(String var0);

   private static native Intent openFile(String var0);

   public static native void openFile(Context var0, String var1);

   public static native File[] orderByDate(String var0, boolean var1);

   public static native byte[] readFile(File var0);

   public static native String readTextFile(File var0);

   public static native String readTextFile(String var0);

   public static native void shareFile(String var0, Context var1);

   public static native void writeToFile(String var0, Object var1);
}
