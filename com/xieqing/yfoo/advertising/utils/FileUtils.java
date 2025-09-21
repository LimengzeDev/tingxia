package com.xieqing.yfoo.advertising.utils;

import com.nmmedit.protect.NativeUtil;
import java.io.File;
import java.io.FileFilter;
import java.io.InputStream;
import java.util.List;

public final class FileUtils {
   private static final char[] HEX_DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
   private static final String LINE_SEP = System.getProperty("line.separator");

   static {
      NativeUtil.classes2Init0(153);
   }

   private FileUtils() {
      throw new UnsupportedOperationException("u can't instantiate me...");
   }

   private static native String byte2FitMemorySize(long var0);

   private static native String bytes2HexString(byte[] var0);

   public static native boolean copyDir(File var0, File var1);

   public static native boolean copyDir(File var0, File var1, FileUtils.OnReplaceListener var2);

   public static native boolean copyDir(String var0, String var1);

   public static native boolean copyDir(String var0, String var1, FileUtils.OnReplaceListener var2);

   public static native boolean copyFile(File var0, File var1);

   public static native boolean copyFile(File var0, File var1, FileUtils.OnReplaceListener var2);

   public static native boolean copyFile(String var0, String var1);

   public static native boolean copyFile(String var0, String var1, FileUtils.OnReplaceListener var2);

   private static native boolean copyOrMoveDir(File var0, File var1, FileUtils.OnReplaceListener var2, boolean var3);

   private static native boolean copyOrMoveDir(File var0, File var1, boolean var2);

   private static native boolean copyOrMoveFile(File var0, File var1, FileUtils.OnReplaceListener var2, boolean var3);

   private static native boolean copyOrMoveFile(File var0, File var1, boolean var2);

   public static native boolean createFileByDeleteOldFile(File var0);

   public static native boolean createFileByDeleteOldFile(String var0);

   public static native void createOrExistsDir(File... var0);

   public static native void createOrExistsDir(String... var0);

   public static native boolean createOrExistsDir(File var0);

   public static native boolean createOrExistsDir(String var0);

   public static native boolean createOrExistsFile(File var0);

   public static native boolean createOrExistsFile(String var0);

   public static native boolean delete(File var0);

   public static native boolean delete(String var0);

   public static native boolean deleteAllInDir(File var0);

   public static native boolean deleteAllInDir(String var0);

   public static native boolean deleteDir(File var0);

   public static native boolean deleteDir(String var0);

   public static native boolean deleteFile(File var0);

   public static native boolean deleteFile(String var0);

   public static native boolean deleteFilesInDir(File var0);

   public static native boolean deleteFilesInDir(String var0);

   public static native boolean deleteFilesInDirWithFilter(File var0, FileFilter var1);

   public static native boolean deleteFilesInDirWithFilter(String var0, FileFilter var1);

   public static native String getContentType(String var0);

   public static native long getDirLength(File var0);

   public static native long getDirLength(String var0);

   public static native String getDirName(File var0);

   public static native String getDirName(String var0);

   public static native String getDirSize(File var0);

   public static native String getDirSize(String var0);

   public static native File getFileByPath(String var0);

   public static native String getFileCharsetSimple(File var0);

   public static native String getFileCharsetSimple(String var0);

   public static native String getFileExtension(File var0);

   public static native String getFileExtension(String var0);

   public static native long getFileLastModified(File var0);

   public static native long getFileLastModified(String var0);

   public static native long getFileLength(File var0);

   public static native long getFileLength(String var0);

   public static native int getFileLines(File var0);

   public static native int getFileLines(String var0);

   public static native byte[] getFileMD5(File var0);

   public static native byte[] getFileMD5(String var0);

   public static native String getFileMD5ToString(File var0);

   public static native String getFileMD5ToString(String var0);

   public static native String getFileName(File var0);

   public static native String getFileName(String var0);

   public static native String getFileNameNoExtension(File var0);

   public static native String getFileNameNoExtension(String var0);

   public static native String getFileSize(File var0);

   public static native String getFileSize(String var0);

   public static native boolean isDir(File var0);

   public static native boolean isDir(String var0);

   public static native boolean isFile(File var0);

   public static native boolean isFile(String var0);

   public static native boolean isFileExists(File var0);

   public static native boolean isFileExists(String var0);

   private static native boolean isSpace(String var0);

   public static native List<File> listFilesInDir(File var0);

   public static native List<File> listFilesInDir(File var0, boolean var1);

   public static native List<File> listFilesInDir(String var0);

   public static native List<File> listFilesInDir(String var0, boolean var1);

   public static native List<File> listFilesInDirWithFilter(File var0, FileFilter var1);

   public static native List<File> listFilesInDirWithFilter(File var0, FileFilter var1, boolean var2);

   public static native List<File> listFilesInDirWithFilter(String var0, FileFilter var1);

   public static native List<File> listFilesInDirWithFilter(String var0, FileFilter var1, boolean var2);

   public static native boolean moveDir(File var0, File var1);

   public static native boolean moveDir(File var0, File var1, FileUtils.OnReplaceListener var2);

   public static native boolean moveDir(String var0, String var1);

   public static native boolean moveDir(String var0, String var1, FileUtils.OnReplaceListener var2);

   public static native boolean moveFile(File var0, File var1);

   public static native boolean moveFile(File var0, File var1, FileUtils.OnReplaceListener var2);

   public static native boolean moveFile(String var0, String var1);

   public static native boolean moveFile(String var0, String var1, FileUtils.OnReplaceListener var2);

   public static native boolean rename(File var0, String var1);

   public static native boolean rename(String var0, String var1);

   private static native boolean writeFileFromIS(File var0, InputStream var1);

   public interface OnReplaceListener {
      boolean onReplace();
   }
}
