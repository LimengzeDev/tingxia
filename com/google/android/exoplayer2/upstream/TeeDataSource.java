package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class TeeDataSource implements DataSource {
   private long bytesRemaining;
   private final DataSink dataSink;
   private boolean dataSinkNeedsClosing;
   private final DataSource upstream;

   public TeeDataSource(DataSource var1, DataSink var2) {
      this.upstream = Assertions.checkNotNull(var1);
      this.dataSink = Assertions.checkNotNull(var2);
   }

   public void addTransferListener(TransferListener var1) {
      Assertions.checkNotNull(var1);
      this.upstream.addTransferListener(var1);
   }

   public void close() throws IOException {
      try {
         this.upstream.close();
      } finally {
         if (this.dataSinkNeedsClosing) {
            this.dataSinkNeedsClosing = false;
            this.dataSink.close();
         }
      }
   }

   public Map<String, List<String>> getResponseHeaders() {
      return this.upstream.getResponseHeaders();
   }

   public Uri getUri() {
      return this.upstream.getUri();
   }

   public long open(DataSpec var1) throws IOException {
      long var2 = this.upstream.open(var1);
      this.bytesRemaining = var2;
      if (var2 == 0L) {
         return 0L;
      } else {
         DataSpec var4 = var1;
         if (var1.length == -1L) {
            var2 = this.bytesRemaining;
            var4 = var1;
            if (var2 != -1L) {
               var4 = var1.subrange(0L, var2);
            }
         }

         this.dataSinkNeedsClosing = true;
         this.dataSink.open(var4);
         return this.bytesRemaining;
      }
   }

   public int read(byte[] var1, int var2, int var3) throws IOException {
      if (this.bytesRemaining == 0L) {
         return -1;
      } else {
         var3 = this.upstream.read(var1, var2, var3);
         if (var3 > 0) {
            this.dataSink.write(var1, var2, var3);
            long var4 = this.bytesRemaining;
            if (var4 != -1L) {
               this.bytesRemaining = var4 - (long)var3;
            }
         }

         return var3;
      }
   }
}
