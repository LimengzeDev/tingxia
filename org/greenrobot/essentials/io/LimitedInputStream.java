package org.greenrobot.essentials.io;

import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

public class LimitedInputStream extends InputStream {
   private int bytesLeft;
   private final InputStream in;

   public LimitedInputStream(InputStream var1, int var2) {
      this.in = var1;
      this.bytesLeft = var2;
   }

   public static GZIPInputStream createGZIPInputStream(InputStream var0, int var1) throws IOException {
      return new GZIPInputStream(new LimitedInputStream(var0, var1));
   }

   @Override
   public int available() throws IOException {
      return Math.min(this.in.available(), this.bytesLeft);
   }

   @Override
   public void close() throws IOException {
   }

   public int getBytesLeft() {
      return this.bytesLeft;
   }

   @Override
   public int read() throws IOException {
      if (this.bytesLeft <= 0) {
         return -1;
      } else {
         int var1 = this.in.read();
         if (var1 != -1) {
            this.bytesLeft--;
         }

         return var1;
      }
   }

   @Override
   public int read(byte[] var1) throws IOException {
      return this.read(var1, 0, var1.length);
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      int var4 = this.bytesLeft;
      if (var4 <= 0) {
         return -1;
      } else {
         var3 = Math.min(var4, var3);
         var2 = this.in.read(var1, var2, var3);
         if (var2 > 0) {
            this.bytesLeft -= var2;
         }

         return var2;
      }
   }

   @Override
   public long skip(long var1) throws IOException {
      if (var1 <= 0L) {
         return 0L;
      } else {
         var1 = Math.min((long)this.bytesLeft, var1);
         var1 = this.in.skip(var1);
         if (var1 > 0L) {
            this.bytesLeft = (int)((long)this.bytesLeft - var1);
         }

         return var1;
      }
   }
}
