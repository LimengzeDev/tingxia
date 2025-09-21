package org.jaudiotagger.audio.aiff;

import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

public class AiffInputStream extends InputStream {
   private static final int BUFSIZE = 2048;
   private boolean eof;
   private byte[] fileBuf;
   private int fileBufOffset;
   private int fileBufSize;
   private RandomAccessFile raf;

   public AiffInputStream(RandomAccessFile var1) {
      this.raf = var1;
      this.eof = false;
      this.fileBuf = new byte[2048];
      this.fileBufSize = 0;
      this.fileBufOffset = 0;
   }

   private void fillBuf() throws IOException {
      int var1 = this.raf.read(this.fileBuf, 0, 2048);
      this.fileBufOffset = 0;
      this.fileBufSize = var1;
      if (var1 == 0) {
         this.eof = true;
      }
   }

   @Override
   public int read() throws IOException {
      while (!this.eof) {
         int var1 = this.fileBufOffset;
         if (var1 < this.fileBufSize) {
            byte[] var2 = this.fileBuf;
            this.fileBufOffset = var1 + 1;
            return var2[var1] & 0xFF;
         }

         this.fillBuf();
      }

      return -1;
   }
}
