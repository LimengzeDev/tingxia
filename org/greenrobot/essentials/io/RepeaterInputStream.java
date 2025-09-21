package org.greenrobot.essentials.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class RepeaterInputStream extends FilterInputStream {
   private final OutputStream out;

   public RepeaterInputStream(InputStream var1, OutputStream var2) {
      super(var1);
      this.out = var2;
   }

   @Override
   public void mark(int var1) {
   }

   @Override
   public boolean markSupported() {
      return false;
   }

   @Override
   public int read() throws IOException {
      int var1 = this.in.read();
      if (var1 > 0) {
         this.out.write(var1);
      }

      return var1;
   }

   @Override
   public int read(byte[] var1) throws IOException {
      return this.read(var1, 0, var1.length);
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      var3 = this.in.read(var1, var2, var3);
      if (var3 > 0) {
         this.out.write(var1, var2, var3);
      }

      return var3;
   }

   @Override
   public void reset() throws IOException {
      throw new IOException("Unsupported");
   }
}
