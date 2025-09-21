package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

public final class RandomAccessFileInputstream extends InputStream {
   private final RandomAccessFile source;

   public RandomAccessFileInputstream(RandomAccessFile var1) {
      if (var1 != null) {
         this.source = var1;
      } else {
         throw new IllegalArgumentException("null");
      }
   }

   @Override
   public int read() throws IOException {
      return this.source.read();
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      return this.source.read(var1, var2, var3);
   }

   @Override
   public long skip(long var1) throws IOException {
      if (var1 < 0L) {
         throw new IllegalArgumentException("invalid negative value");
      } else {
         while (var1 > 2147483647L) {
            this.source.skipBytes(Integer.MAX_VALUE);
            var1 -= 2147483647L;
         }

         return (long)this.source.skipBytes((int)var1);
      }
   }
}
