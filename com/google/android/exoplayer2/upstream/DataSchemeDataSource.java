package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Charsets;
import java.io.IOException;
import java.net.URLDecoder;

public final class DataSchemeDataSource extends BaseDataSource {
   public static final String SCHEME_DATA = "data";
   private int bytesRemaining;
   private byte[] data;
   private DataSpec dataSpec;
   private int readPosition;

   public DataSchemeDataSource() {
      super(false);
   }

   public void close() {
      if (this.data != null) {
         this.data = null;
         this.transferEnded();
      }

      this.dataSpec = null;
   }

   public Uri getUri() {
      DataSpec var1 = this.dataSpec;
      Uri var2;
      if (var1 != null) {
         var2 = var1.uri;
      } else {
         var2 = null;
      }

      return var2;
   }

   public long open(DataSpec var1) throws IOException {
      this.transferInitializing(var1);
      this.dataSpec = var1;
      Uri var7 = var1.uri;
      String var6 = var7.getScheme();
      boolean var5 = "data".equals(var6);
      var6 = String.valueOf(var6);
      if (var6.length() != 0) {
         var6 = "Unsupported scheme: ".concat(var6);
      } else {
         var6 = new String("Unsupported scheme: ");
      }

      Assertions.checkArgument(var5, var6);
      String[] var14 = Util.split(var7.getSchemeSpecificPart(), ",");
      if (var14.length != 2) {
         var6 = String.valueOf(var7);
         StringBuilder var11 = new StringBuilder(String.valueOf(var6).length() + 23);
         var11.append("Unexpected URI format: ");
         var11.append(var6);
         throw ParserException.createForMalformedDataOfUnknownType(var11.toString(), null);
      } else {
         String var16 = var14[1];
         if (var14[0].contains(";base64")) {
            try {
               this.data = Base64.decode(var16, 0);
            } catch (IllegalArgumentException var8) {
               String var9 = String.valueOf(var16);
               String var10;
               if (var9.length() != 0) {
                  var10 = "Error while parsing Base64 encoded string: ".concat(var9);
               } else {
                  var10 = new String("Error while parsing Base64 encoded string: ");
               }

               throw ParserException.createForMalformedDataOfUnknownType(var10, var8);
            }
         } else {
            this.data = Util.getUtf8Bytes(URLDecoder.decode(var16, Charsets.US_ASCII.name()));
         }

         if (var1.position <= (long)this.data.length) {
            int var2 = (int)var1.position;
            this.readPosition = var2;
            this.bytesRemaining = this.data.length - var2;
            if (var1.length != -1L) {
               this.bytesRemaining = (int)Math.min((long)this.bytesRemaining, var1.length);
            }

            this.transferStarted(var1);
            long var3;
            if (var1.length != -1L) {
               var3 = var1.length;
            } else {
               var3 = (long)this.bytesRemaining;
            }

            return var3;
         } else {
            this.data = null;
            throw new DataSourceException(2008);
         }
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
            System.arraycopy(Util.castNonNull(this.data), this.readPosition, var1, var2, var3);
            this.readPosition += var3;
            this.bytesRemaining -= var3;
            this.bytesTransferred(var3);
            return var3;
         }
      }
   }
}
