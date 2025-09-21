package com.google.android.exoplayer2.decoder;

import android.media.MediaCodec.CryptoInfo.Pattern;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

public final class CryptoInfo {
   public int clearBlocks;
   public int encryptedBlocks;
   private final android.media.MediaCodec.CryptoInfo frameworkCryptoInfo;
   public byte[] iv;
   public byte[] key;
   public int mode;
   public int[] numBytesOfClearData;
   public int[] numBytesOfEncryptedData;
   public int numSubSamples;
   private final CryptoInfo.PatternHolderV24 patternHolder;

   public CryptoInfo() {
      android.media.MediaCodec.CryptoInfo var3 = new android.media.MediaCodec.CryptoInfo();
      this.frameworkCryptoInfo = var3;
      int var1 = Util.SDK_INT;
      CryptoInfo.PatternHolderV24 var2 = null;
      if (var1 >= 24) {
         var2 = new CryptoInfo.PatternHolderV24(var3);
      }

      this.patternHolder = var2;
   }

   public android.media.MediaCodec.CryptoInfo getFrameworkCryptoInfo() {
      return this.frameworkCryptoInfo;
   }

   public void increaseClearDataFirstSubSampleBy(int var1) {
      if (var1 != 0) {
         if (this.numBytesOfClearData == null) {
            int[] var2 = new int[1];
            this.numBytesOfClearData = var2;
            this.frameworkCryptoInfo.numBytesOfClearData = var2;
         }

         int[] var3 = this.numBytesOfClearData;
         var3[0] += var1;
      }
   }

   public void set(int var1, int[] var2, int[] var3, byte[] var4, byte[] var5, int var6, int var7, int var8) {
      this.numSubSamples = var1;
      this.numBytesOfClearData = var2;
      this.numBytesOfEncryptedData = var3;
      this.key = var4;
      this.iv = var5;
      this.mode = var6;
      this.encryptedBlocks = var7;
      this.clearBlocks = var8;
      this.frameworkCryptoInfo.numSubSamples = var1;
      this.frameworkCryptoInfo.numBytesOfClearData = var2;
      this.frameworkCryptoInfo.numBytesOfEncryptedData = var3;
      this.frameworkCryptoInfo.key = var4;
      this.frameworkCryptoInfo.iv = var5;
      this.frameworkCryptoInfo.mode = var6;
      if (Util.SDK_INT >= 24) {
         ((CryptoInfo.PatternHolderV24)Assertions.checkNotNull(this.patternHolder)).set(var7, var8);
      }
   }

   private static final class PatternHolderV24 {
      private final android.media.MediaCodec.CryptoInfo frameworkCryptoInfo;
      private final Pattern pattern;

      private PatternHolderV24(android.media.MediaCodec.CryptoInfo var1) {
         this.frameworkCryptoInfo = var1;
         this.pattern = new Pattern(0, 0);
      }

      private void set(int var1, int var2) {
         this.pattern.set(var1, var2);
         this.frameworkCryptoInfo.setPattern(this.pattern);
      }
   }
}
