package org.greenrobot.essentials.io;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.Checksum;
import org.greenrobot.essentials.StringUtils;

public class IoUtils {
   private static final int BUFFER_SIZE = 8192;

   public static int copyAllBytes(InputStream var0, OutputStream var1) throws IOException {
      byte[] var4 = new byte[8192];
      int var2 = 0;

      while (true) {
         int var3 = var0.read(var4);
         if (var3 == -1) {
            return var2;
         }

         var1.write(var4, 0, var3);
         var2 += var3;
      }
   }

   public static byte[] getDigest(InputStream var0, String var1) throws IOException {
      MessageDigest var3;
      try {
         var3 = MessageDigest.getInstance(var1);
      } catch (NoSuchAlgorithmException var4) {
         throw new RuntimeException(var4);
      }

      byte[] var5 = new byte[8192];

      while (true) {
         int var2 = var0.read(var5);
         if (var2 == -1) {
            return var3.digest();
         }

         var3.update(var5, 0, var2);
      }
   }

   public static String getMd5(InputStream var0) throws IOException {
      return StringUtils.hex(getDigest(var0, "MD5"));
   }

   public static String getSha1(InputStream var0) throws IOException {
      return StringUtils.hex(getDigest(var0, "SHA-1"));
   }

   public static String getSha256(InputStream var0) throws IOException {
      return StringUtils.hex(getDigest(var0, "SHA-256"));
   }

   public static byte[] readAllBytes(InputStream var0) throws IOException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      copyAllBytes(var0, var1);
      return var1.toByteArray();
   }

   public static byte[] readAllBytesAndClose(InputStream var0) throws IOException {
      byte[] var1;
      try {
         var1 = readAllBytes(var0);
      } finally {
         safeClose(var0);
      }

      return var1;
   }

   public static String readAllChars(Reader var0) throws IOException {
      char[] var3 = new char[4096];
      StringBuilder var2 = new StringBuilder();

      while (true) {
         int var1 = var0.read(var3);
         if (var1 == -1) {
            return var2.toString();
         }

         var2.append(var3, 0, var1);
      }
   }

   public static String readAllCharsAndClose(Reader var0) throws IOException {
      String var1;
      try {
         var1 = readAllChars(var0);
      } finally {
         safeClose(var0);
      }

      return var1;
   }

   public static void safeClose(Closeable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (IOException var1) {
         }
      }
   }

   public static void updateChecksum(InputStream var0, Checksum var1) throws IOException {
      byte[] var3 = new byte[8192];

      while (true) {
         int var2 = var0.read(var3);
         if (var2 == -1) {
            return;
         }

         var1.update(var3, 0, var2);
      }
   }

   public static void writeAllCharsAndClose(Writer var0, CharSequence var1) throws IOException {
      try {
         var0.append(var1);
      } finally {
         safeClose(var0);
      }
   }
}
