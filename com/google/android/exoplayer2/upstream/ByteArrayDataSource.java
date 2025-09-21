package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

public final class ByteArrayDataSource extends BaseDataSource {
   private int bytesRemaining;
   private final byte[] data;
   private boolean opened;
   private int readPosition;
   private Uri uri;

   public ByteArrayDataSource(byte[] var1) {
      boolean var2 = false;
      super(false);
      Assertions.checkNotNull(var1);
      if (var1.length > 0) {
         var2 = true;
      }

      Assertions.checkArgument(var2);
      this.data = var1;
   }

   public void close() {
      if (this.opened) {
         this.opened = false;
         this.transferEnded();
      }

      this.uri = null;
   }

   public Uri getUri() {
      return this.uri;
   }

   public long open(DataSpec var1) throws IOException {
      this.uri = var1.uri;
      this.transferInitializing(var1);
      if (var1.position <= (long)this.data.length) {
         this.readPosition = (int)var1.position;
         this.bytesRemaining = this.data.length - (int)var1.position;
         if (var1.length != -1L) {
            this.bytesRemaining = (int)Math.min((long)this.bytesRemaining, var1.length);
         }

         this.opened = true;
         this.transferStarted(var1);
         long var2;
         if (var1.length != -1L) {
            var2 = var1.length;
         } else {
            var2 = (long)this.bytesRemaining;
         }

         return var2;
      } else {
         throw new DataSourceException(2008);
      }
   }

   public int read(byte[] var1, int var2, int var3) {
      if (var3 == 0) {
         return 0;
      } else {
         int var4 = this.bytesRemaining;
         if (var4 == 0) {
            return -1;
         } else {
            var3 = Math.min(var3, var4);
            System.arraycopy(this.data, this.readPosition, var1, var2, var3);
            this.readPosition += var3;
            this.bytesRemaining -= var3;
            this.bytesTransferred(var3);
            return var3;
         }
      }
   }
}
