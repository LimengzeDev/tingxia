package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.OutputStream;

public class CountingOutputstream extends OutputStream {
   static final boolean $assertionsDisabled = false;
   private long count = 0L;
   private final OutputStream wrapped;

   public CountingOutputstream(OutputStream var1) {
      this.wrapped = var1;
   }

   @Override
   public void close() throws IOException {
      this.wrapped.close();
   }

   @Override
   public void flush() throws IOException {
      this.wrapped.flush();
   }

   public long getCount() {
      return this.count;
   }

   @Override
   public void write(int var1) throws IOException {
      this.wrapped.write(var1);
      this.count++;
   }

   @Override
   public void write(byte[] var1) throws IOException {
      this.wrapped.write(var1);
      this.count += (long)var1.length;
   }

   @Override
   public void write(byte[] var1, int var2, int var3) throws IOException {
      this.wrapped.write(var1, var2, var3);
      this.count += (long)var3;
   }
}
