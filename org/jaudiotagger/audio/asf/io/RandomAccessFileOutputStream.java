package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;

public final class RandomAccessFileOutputStream extends OutputStream {
   private final RandomAccessFile targetFile;

   public RandomAccessFileOutputStream(RandomAccessFile var1) {
      this.targetFile = var1;
   }

   @Override
   public void write(int var1) throws IOException {
      this.targetFile.write(var1);
   }

   @Override
   public void write(byte[] var1, int var2, int var3) throws IOException {
      this.targetFile.write(var1, var2, var3);
   }
}
