package org.greenrobot.essentials.io;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStreamWriter;
import java.util.zip.Checksum;

public class FileUtils {
   public static void appendUtf8(File var0, CharSequence var1) throws IOException {
      writeChars(var0, "UTF-8", var1, true);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void copyFile(File var0, File var1) throws IOException {
      BufferedInputStream var22 = new BufferedInputStream(new FileInputStream(var0));

      label105: {
         Throwable var10000;
         label104: {
            BufferedOutputStream var2;
            try {
               FileOutputStream var3 = new FileOutputStream(var1);
               var2 = new BufferedOutputStream(var3);
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var10001 = false;
               break label104;
            }

            try {
               IoUtils.copyAllBytes(var22, var2);
               break label105;
            } finally {
               label98:
               try {
                  IoUtils.safeClose(var2);
               } catch (Throwable var19) {
                  var10000 = var19;
                  boolean var24 = false;
                  break label98;
               }
            }
         }

         Throwable var23 = var10000;
         IoUtils.safeClose(var22);
         throw var23;
      }

      IoUtils.safeClose(var22);
   }

   public static void copyFile(String var0, String var1) throws IOException {
      copyFile(new File(var0), new File(var1));
   }

   public static void deleteDirRecursive(File var0) throws IOException {
      var0 = deleteDirRecursiveInternal(var0, true);
      if (var0 != null) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Could not delete file: ");
         var1.append(var0.getPath());
         throw new IOException(var1.toString());
      }
   }

   public static boolean deleteDirRecursiveBestEffort(File var0) {
      deleteDirRecursiveInternal(var0, false);
      return var0.exists() ^ true;
   }

   private static File deleteDirRecursiveInternal(File var0, boolean var1) {
      if (!var0.exists()) {
         return null;
      } else {
         File[] var4 = var0.listFiles();
         if (var4 == null) {
            return null;
         } else {
            for (File var5 : var4) {
               if (var5.isDirectory()) {
                  File var6 = deleteDirRecursiveInternal(var5, var1);
                  if (var1 && var6 != null) {
                     return var6;
                  }
               }

               if (!var5.delete() && var1 && var5.exists()) {
                  return var5;
               }
            }

            return !var0.delete() && var1 && var0.exists() ? var0 : null;
         }
      }
   }

   public static String getMd5(File var0) throws IOException {
      BufferedInputStream var4 = new BufferedInputStream(new FileInputStream(var0));

      String var1;
      try {
         var1 = IoUtils.getMd5(var4);
      } finally {
         IoUtils.safeClose(var4);
      }

      return var1;
   }

   public static String getSha1(File var0) throws IOException {
      BufferedInputStream var4 = new BufferedInputStream(new FileInputStream(var0));

      String var1;
      try {
         var1 = IoUtils.getSha1(var4);
      } finally {
         IoUtils.safeClose(var4);
      }

      return var1;
   }

   public static String getSha256(File var0) throws IOException {
      BufferedInputStream var4 = new BufferedInputStream(new FileInputStream(var0));

      String var1;
      try {
         var1 = IoUtils.getSha256(var4);
      } finally {
         IoUtils.safeClose(var4);
      }

      return var1;
   }

   public static byte[] readBytes(File var0) throws IOException {
      return IoUtils.readAllBytesAndClose(new FileInputStream(var0));
   }

   public static String readChars(File var0, String var1) throws IOException {
      return IoUtils.readAllCharsAndClose(new InputStreamReader(new FileInputStream(var0), var1));
   }

   public static <T> T readObject(File var0) throws IOException, ClassNotFoundException {
      ObjectInputStream var4 = new ObjectInputStream(new BufferedInputStream(new FileInputStream(var0)));

      Object var1;
      try {
         var1 = var4.readObject();
      } finally {
         IoUtils.safeClose(var4);
      }

      return (T)var1;
   }

   public static String readUtf8(File var0) throws IOException {
      return readChars(var0, "UTF-8");
   }

   public static void updateChecksum(File var0, Checksum var1) throws IOException {
      BufferedInputStream var4 = new BufferedInputStream(new FileInputStream(var0));

      try {
         IoUtils.updateChecksum(var4, var1);
      } finally {
         IoUtils.safeClose(var4);
      }
   }

   public static void writeBytes(File var0, byte[] var1) throws IOException {
      FileOutputStream var4 = new FileOutputStream(var0);

      try {
         var4.write(var1);
      } finally {
         IoUtils.safeClose(var4);
      }
   }

   public static void writeChars(File var0, String var1, CharSequence var2, boolean var3) throws IOException {
      IoUtils.writeAllCharsAndClose(new OutputStreamWriter(new FileOutputStream(var0, var3), var1), var2);
   }

   public static void writeObject(File var0, Object var1) throws IOException {
      FileOutputStream var2 = new FileOutputStream(var0);
      ObjectOutputStream var5 = new ObjectOutputStream(new BufferedOutputStream(var2));

      try {
         var5.writeObject(var1);
         var5.flush();
         var2.getFD().sync();
      } finally {
         IoUtils.safeClose(var5);
      }
   }

   public static void writeUtf8(File var0, CharSequence var1) throws IOException {
      writeChars(var0, "UTF-8", var1, false);
   }
}
