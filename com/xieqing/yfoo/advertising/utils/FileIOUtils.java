package com.xieqing.yfoo.advertising.utils;

import com.nmmedit.protect.NativeUtil;
import java.io.File;
import java.io.InputStream;
import java.util.List;

public final class FileIOUtils {
   private static int sBufferSize;

   static {
      NativeUtil.classes2Init0(960);
   }

   private FileIOUtils() {
      throw new UnsupportedOperationException("u can't instantiate me...");
   }

   private static native boolean createOrExistsDir(File var0);

   private static native boolean createOrExistsFile(File var0);

   private static native boolean createOrExistsFile(String var0);

   private static native File getFileByPath(String var0);

   private static native byte[] is2Bytes(InputStream var0);

   private static native boolean isFileExists(File var0);

   private static native boolean isSpace(String var0);

   public static native byte[] readFile2BytesByChannel(File var0);

   public static native byte[] readFile2BytesByChannel(String var0);

   public static native byte[] readFile2BytesByMap(File var0);

   public static native byte[] readFile2BytesByMap(String var0);

   public static native byte[] readFile2BytesByStream(File var0);

   public static native byte[] readFile2BytesByStream(String var0);

   public static native List<String> readFile2List(File var0);

   public static native List<String> readFile2List(File var0, int var1, int var2);

   public static native List<String> readFile2List(File var0, int var1, int var2, String var3);

   public static native List<String> readFile2List(File var0, String var1);

   public static native List<String> readFile2List(String var0);

   public static native List<String> readFile2List(String var0, int var1, int var2);

   public static native List<String> readFile2List(String var0, int var1, int var2, String var3);

   public static native List<String> readFile2List(String var0, String var1);

   public static native String readFile2String(File var0);

   public static native String readFile2String(File var0, String var1);

   public static native String readFile2String(String var0);

   public static native String readFile2String(String var0, String var1);

   public static native void setBufferSize(int var0);

   public static native boolean writeFileFromBytesByChannel(File var0, byte[] var1, boolean var2);

   public static native boolean writeFileFromBytesByChannel(File var0, byte[] var1, boolean var2, boolean var3);

   public static native boolean writeFileFromBytesByChannel(String var0, byte[] var1, boolean var2);

   public static native boolean writeFileFromBytesByChannel(String var0, byte[] var1, boolean var2, boolean var3);

   public static native boolean writeFileFromBytesByMap(File var0, byte[] var1, boolean var2);

   public static native boolean writeFileFromBytesByMap(File var0, byte[] var1, boolean var2, boolean var3);

   public static native boolean writeFileFromBytesByMap(String var0, byte[] var1, boolean var2);

   public static native boolean writeFileFromBytesByMap(String var0, byte[] var1, boolean var2, boolean var3);

   public static native boolean writeFileFromBytesByStream(File var0, byte[] var1);

   public static native boolean writeFileFromBytesByStream(File var0, byte[] var1, boolean var2);

   public static native boolean writeFileFromBytesByStream(String var0, byte[] var1);

   public static native boolean writeFileFromBytesByStream(String var0, byte[] var1, boolean var2);

   public static native boolean writeFileFromIS(File var0, InputStream var1);

   public static native boolean writeFileFromIS(File var0, InputStream var1, boolean var2);

   public static native boolean writeFileFromIS(String var0, InputStream var1);

   public static native boolean writeFileFromIS(String var0, InputStream var1, boolean var2);

   public static native boolean writeFileFromString(File var0, String var1);

   public static native boolean writeFileFromString(File var0, String var1, boolean var2);

   public static native boolean writeFileFromString(String var0, String var1);

   public static native boolean writeFileFromString(String var0, String var1, boolean var2);
}
