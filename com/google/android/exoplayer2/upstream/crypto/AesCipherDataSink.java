package com.google.android.exoplayer2.upstream.crypto;

import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

public final class AesCipherDataSink implements DataSink {
   private AesFlushingCipher cipher;
   private final byte[] scratch;
   private final byte[] secretKey;
   private final DataSink wrappedDataSink;

   public AesCipherDataSink(byte[] var1, DataSink var2) {
      this(var1, var2, null);
   }

   public AesCipherDataSink(byte[] var1, DataSink var2, byte[] var3) {
      this.wrappedDataSink = var2;
      this.secretKey = var1;
      this.scratch = var3;
   }

   @Override
   public void close() throws IOException {
      this.cipher = null;
      this.wrappedDataSink.close();
   }

   @Override
   public void open(DataSpec var1) throws IOException {
      this.wrappedDataSink.open(var1);
      byte[] var5 = this.secretKey;
      String var4 = var1.key;
      long var2 = var1.uriPositionOffset;
      this.cipher = new AesFlushingCipher(1, var5, var4, var1.position + var2);
   }

   @Override
   public void write(byte[] var1, int var2, int var3) throws IOException {
      if (this.scratch == null) {
         Util.castNonNull(this.cipher).updateInPlace(var1, var2, var3);
         this.wrappedDataSink.write(var1, var2, var3);
      } else {
         int var4 = 0;

         while (var4 < var3) {
            int var5 = Math.min(var3 - var4, this.scratch.length);
            Util.castNonNull(this.cipher).update(var1, var2 + var4, var5, this.scratch, 0);
            this.wrappedDataSink.write(this.scratch, 0, var5);
            var4 += var5;
         }
      }
   }
}
