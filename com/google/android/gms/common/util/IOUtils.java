package com.google.android.gms.common.util;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.common.internal.Preconditions;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.annotation.Nullable;

@Deprecated
public final class IOUtils {
   private IOUtils() {
   }

   public static void closeQuietly(@Nullable ParcelFileDescriptor var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (IOException var1) {
         }
      }
   }

   public static void closeQuietly(@Nullable Closeable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (IOException var1) {
         }
      }
   }

   @Deprecated
   public static long copyStream(InputStream var0, OutputStream var1) throws IOException {
      return copyStream(var0, var1, false, 1024);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Deprecated
   public static long copyStream(InputStream var0, OutputStream var1, boolean var2, int var3) throws IOException {
      byte[] var7 = new byte[var3];
      long var5 = 0L;

      while (true) {
         Throwable var10000;
         label93: {
            int var4;
            try {
               var4 = var0.read(var7, 0, var3);
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label93;
            }

            if (var4 == -1) {
               if (var2) {
                  closeQuietly(var0);
                  closeQuietly(var1);
               }

               return var5;
            }

            var5 += (long)var4;

            label81:
            try {
               var1.write(var7, 0, var4);
               continue;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label81;
            }
         }

         Throwable var14 = var10000;
         if (var2) {
            closeQuietly(var0);
            closeQuietly(var1);
         }

         throw var14;
      }
   }

   public static boolean isGzipByteBuffer(byte[] var0) {
      if (var0.length > 1) {
         byte var1 = var0[0];
         if (((var0[1] & 255) << 8 | var1 & 255) == 35615) {
            return true;
         }
      }

      return false;
   }

   @Deprecated
   public static byte[] readInputStreamFully(InputStream var0) throws IOException {
      return readInputStreamFully(var0, true);
   }

   @Deprecated
   public static byte[] readInputStreamFully(InputStream var0, boolean var1) throws IOException {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      copyStream(var0, var2, var1, 1024);
      return var2.toByteArray();
   }

   @Deprecated
   public static byte[] toByteArray(InputStream var0) throws IOException {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var2);
      byte[] var3 = new byte[4096];

      while (true) {
         int var1 = var0.read(var3);
         if (var1 == -1) {
            return var2.toByteArray();
         }

         var2.write(var3, 0, var1);
      }
   }
}
