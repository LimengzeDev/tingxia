package com.google.android.exoplayer2.upstream;

import java.io.IOException;
import java.util.Arrays;

public final class DataSourceUtil {
   private DataSourceUtil() {
   }

   public static void closeQuietly(DataSource var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (IOException var1) {
         }
      }
   }

   public static byte[] readExactly(DataSource var0, int var1) throws IOException {
      byte[] var4 = new byte[var1];
      int var2 = 0;

      while (var2 < var1) {
         int var3 = var0.read(var4, var2, var1 - var2);
         if (var3 == -1) {
            StringBuilder var5 = new StringBuilder(56);
            var5.append("Not enough data could be read: ");
            var5.append(var2);
            var5.append(" < ");
            var5.append(var1);
            throw new IllegalStateException(var5.toString());
         }

         var2 += var3;
      }

      return var4;
   }

   public static byte[] readToEnd(DataSource var0) throws IOException {
      byte[] var4 = new byte[1024];
      int var2 = 0;
      int var1 = 0;

      while (var2 != -1) {
         byte[] var5 = var4;
         if (var1 == var4.length) {
            var5 = Arrays.copyOf(var4, var4.length * 2);
         }

         int var3 = var0.read(var5, var1, var5.length - var1);
         var4 = var5;
         var2 = var3;
         if (var3 != -1) {
            var1 += var3;
            var4 = var5;
            var2 = var3;
         }
      }

      return Arrays.copyOf(var4, var1);
   }
}
