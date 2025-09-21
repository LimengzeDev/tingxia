package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

@ElementTypesAreNonnullByDefault
public final class CountingInputStream extends FilterInputStream {
   private long count;
   private long mark = -1L;

   public CountingInputStream(InputStream var1) {
      super(Preconditions.checkNotNull(var1));
   }

   public long getCount() {
      return this.count;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void mark(int var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.in.mark(var1);
         this.mark = this.count;
      } finally {
         // $VF: monitorexit
      }
   }

   @Override
   public int read() throws IOException {
      int var1 = this.in.read();
      if (var1 != -1) {
         this.count++;
      }

      return var1;
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      var2 = this.in.read(var1, var2, var3);
      if (var2 != -1) {
         this.count += (long)var2;
      }

      return var2;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void reset() throws IOException {
      synchronized (this) {
         if (!this.in.markSupported()) {
            IOException var3 = new IOException("Mark not supported");
            throw var3;
         }

         if (this.mark == -1L) {
            IOException var1 = new IOException("Mark not set");
            throw var1;
         }

         this.in.reset();
         this.count = this.mark;
      }

      // $VF: monitorexit
   }

   @Override
   public long skip(long var1) throws IOException {
      var1 = this.in.skip(var1);
      this.count += var1;
      return var1;
   }
}
