package org.jaudiotagger.audio.aiff;

import java.io.IOException;
import java.io.RandomAccessFile;

public abstract class Chunk {
   protected long bytesLeft;
   protected RandomAccessFile raf;

   public Chunk(RandomAccessFile var1, ChunkHeader var2) {
      this.raf = var1;
      this.bytesLeft = var2.getSize();
   }

   protected String byteBufString(byte[] var1) {
      StringBuffer var4 = new StringBuffer(var1.length);

      for (int var2 = 0; var2 < var1.length; var2++) {
         byte var3 = var1[var2];
         if (var3 == 0) {
            break;
         }

         var4.append((char)var3);
      }

      return var4.toString();
   }

   public abstract boolean readChunk() throws IOException;
}
