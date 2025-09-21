package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;

public final class TrackEncryptionBox {
   private static final String TAG = "TrackEncryptionBox";
   public final TrackOutput.CryptoData cryptoData;
   public final byte[] defaultInitializationVector;
   public final boolean isEncrypted;
   public final int perSampleIvSize;
   public final String schemeType;

   public TrackEncryptionBox(boolean var1, String var2, int var3, byte[] var4, int var5, int var6, byte[] var7) {
      boolean var9 = true;
      boolean var8;
      if (var3 == 0) {
         var8 = true;
      } else {
         var8 = false;
      }

      if (var7 != null) {
         var9 = false;
      }

      Assertions.checkArgument(var9 ^ var8);
      this.isEncrypted = var1;
      this.schemeType = var2;
      this.perSampleIvSize = var3;
      this.defaultInitializationVector = var7;
      this.cryptoData = new TrackOutput.CryptoData(schemeToCryptoMode(var2), var4, var5, var6);
   }

   private static int schemeToCryptoMode(String var0) {
      if (var0 == null) {
         return 1;
      } else {
         var0.hashCode();
         switch (var0) {
            case "cbc1":
            case "cbcs":
               return 2;
            default:
               StringBuilder var2 = new StringBuilder(String.valueOf(var0).length() + 68);
               var2.append("Unsupported protection scheme type '");
               var2.append(var0);
               var2.append("'. Assuming AES-CTR crypto mode.");
               Log.w("TrackEncryptionBox", var2.toString());
            case "cenc":
            case "cens":
               return 1;
         }
      }
   }
}
