package org.jaudiotagger.audio.asf.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class FullRequestInputStream extends FilterInputStream {
   public FullRequestInputStream(InputStream var1) {
      super(var1);
   }

   @Override
   public int read(byte[] var1) throws IOException {
      return this.read(var1, 0, var1.length);
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      int var4 = 0;

      while (var4 < var3) {
         int var6 = super.read(var1, var2 + var4, var3 - var4);
         int var5 = var4;
         if (var6 >= 0) {
            var5 = var4 + var6;
         }

         if (var6 == -1) {
            StringBuilder var7 = new StringBuilder();
            var7.append(var3 - var5);
            var7.append(" more bytes expected.");
            throw new IOException(var7.toString());
         }

         var4 = var5;
      }

      return var4;
   }

   @Override
   public long skip(long var1) throws IOException {
      int var4 = 0;
      long var5 = 0L;

      while (var5 < var1) {
         long var7 = super.skip(var1 - var5);
         int var3 = var4;
         if (var7 == 0L) {
            var3 = ++var4;
            if (var4 == 2) {
               break;
            }
         }

         var5 += var7;
         var4 = var3;
      }

      return var5;
   }
}
