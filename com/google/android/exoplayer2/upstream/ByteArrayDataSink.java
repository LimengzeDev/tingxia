package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

public final class ByteArrayDataSink implements DataSink {
   private ByteArrayOutputStream stream;

   @Override
   public void close() throws IOException {
      Util.castNonNull(this.stream).close();
   }

   public byte[] getData() {
      ByteArrayOutputStream var1 = this.stream;
      byte[] var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = var1.toByteArray();
      }

      return var2;
   }

   @Override
   public void open(DataSpec var1) {
      if (var1.length == -1L) {
         this.stream = new ByteArrayOutputStream();
      } else {
         boolean var2;
         if (var1.length <= 2147483647L) {
            var2 = true;
         } else {
            var2 = false;
         }

         Assertions.checkArgument(var2);
         this.stream = new ByteArrayOutputStream((int)var1.length);
      }
   }

   @Override
   public void write(byte[] var1, int var2, int var3) {
      Util.castNonNull(this.stream).write(var1, var2, var3);
   }
}
