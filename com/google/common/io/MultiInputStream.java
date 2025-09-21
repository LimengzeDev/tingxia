package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class MultiInputStream extends InputStream {
   @CheckForNull
   private InputStream in;
   private Iterator<? extends ByteSource> it;

   public MultiInputStream(Iterator<? extends ByteSource> var1) throws IOException {
      this.it = Preconditions.checkNotNull(var1);
      this.advance();
   }

   private void advance() throws IOException {
      this.close();
      if (this.it.hasNext()) {
         this.in = this.it.next().openStream();
      }
   }

   @Override
   public int available() throws IOException {
      InputStream var1 = this.in;
      return var1 == null ? 0 : var1.available();
   }

   @Override
   public void close() throws IOException {
      InputStream var1 = this.in;
      if (var1 != null) {
         try {
            var1.close();
         } finally {
            this.in = null;
         }
      }
   }

   @Override
   public boolean markSupported() {
      return false;
   }

   @Override
   public int read() throws IOException {
      while (true) {
         InputStream var2 = this.in;
         if (var2 == null) {
            return -1;
         }

         int var1 = var2.read();
         if (var1 != -1) {
            return var1;
         }

         this.advance();
      }
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      Preconditions.checkNotNull(var1);

      while (true) {
         InputStream var5 = this.in;
         if (var5 == null) {
            return -1;
         }

         int var4 = var5.read(var1, var2, var3);
         if (var4 != -1) {
            return var4;
         }

         this.advance();
      }
   }

   @Override
   public long skip(long var1) throws IOException {
      InputStream var5 = this.in;
      if (var5 != null && var1 > 0L) {
         long var3 = var5.skip(var1);
         if (var3 != 0L) {
            return var3;
         } else {
            return this.read() == -1 ? 0L : this.in.skip(var1 - 1L) + 1L;
         }
      } else {
         return 0L;
      }
   }
}
