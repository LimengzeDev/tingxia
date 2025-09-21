package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

final class ReusableBufferedOutputStream extends BufferedOutputStream {
   private boolean closed;

   public ReusableBufferedOutputStream(OutputStream var1) {
      super(var1);
   }

   public ReusableBufferedOutputStream(OutputStream var1, int var2) {
      super(var1, var2);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() throws IOException {
      this.closed = true;

      Object var1;
      label65: {
         try {
            this.flush();
         } finally {
            break label65;
         }

         var1 = null;
      }

      Throwable var2;
      label61: {
         try {
            this.out.close();
         } catch (Throwable var8) {
            var2 = (Throwable)var1;
            if (var1 == null) {
               var2 = var8;
            }
            break label61;
         }

         var2 = (Throwable)var1;
      }

      if (var2 != null) {
         Util.sneakyThrow(var2);
      }
   }

   public void reset(OutputStream var1) {
      Assertions.checkState(this.closed);
      this.out = var1;
      this.count = 0;
      this.closed = false;
   }
}
