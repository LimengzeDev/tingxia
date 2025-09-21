package com.google.android.exoplayer2.extractor.wav;

final class WavFormat {
   public final int averageBytesPerSecond;
   public final int bitsPerSample;
   public final int blockSize;
   public final byte[] extraData;
   public final int formatType;
   public final int frameRateHz;
   public final int numChannels;

   public WavFormat(int var1, int var2, int var3, int var4, int var5, int var6, byte[] var7) {
      this.formatType = var1;
      this.numChannels = var2;
      this.frameRateHz = var3;
      this.averageBytesPerSecond = var4;
      this.blockSize = var5;
      this.bitsPerSample = var6;
      this.extraData = var7;
   }
}
