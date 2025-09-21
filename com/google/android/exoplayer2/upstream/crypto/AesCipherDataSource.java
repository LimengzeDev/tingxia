package com.google.android.exoplayer2.upstream.crypto;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class AesCipherDataSource implements DataSource {
   private AesFlushingCipher cipher;
   private final byte[] secretKey;
   private final DataSource upstream;

   public AesCipherDataSource(byte[] var1, DataSource var2) {
      this.upstream = var2;
      this.secretKey = var1;
   }

   public void addTransferListener(TransferListener var1) {
      Assertions.checkNotNull(var1);
      this.upstream.addTransferListener(var1);
   }

   public void close() throws IOException {
      this.cipher = null;
      this.upstream.close();
   }

   public Map<String, List<String>> getResponseHeaders() {
      return this.upstream.getResponseHeaders();
   }

   public Uri getUri() {
      return this.upstream.getUri();
   }

   public long open(DataSpec var1) throws IOException {
      long var2 = this.upstream.open(var1);
      byte[] var7 = this.secretKey;
      String var6 = var1.key;
      long var4 = var1.uriPositionOffset;
      this.cipher = new AesFlushingCipher(2, var7, var6, var1.position + var4);
      return var2;
   }

   public int read(byte[] var1, int var2, int var3) throws IOException {
      if (var3 == 0) {
         return 0;
      } else {
         var3 = this.upstream.read(var1, var2, var3);
         if (var3 == -1) {
            return -1;
         } else {
            Util.castNonNull(this.cipher).updateInPlace(var1, var2, var3);
            return var3;
         }
      }
   }
}
