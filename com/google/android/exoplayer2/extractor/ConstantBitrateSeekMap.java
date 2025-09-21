package com.google.android.exoplayer2.extractor;

public class ConstantBitrateSeekMap implements SeekMap {
   private final boolean allowSeeksIfLengthUnknown;
   private final int bitrate;
   private final long dataSize;
   private final long durationUs;
   private final long firstFrameBytePosition;
   private final int frameSize;
   private final long inputLength;

   public ConstantBitrateSeekMap(long var1, long var3, int var5, int var6) {
      this(var1, var3, var5, var6, false);
   }

   public ConstantBitrateSeekMap(long var1, long var3, int var5, int var6, boolean var7) {
      this.inputLength = var1;
      this.firstFrameBytePosition = var3;
      int var8 = var6;
      if (var6 == -1) {
         var8 = 1;
      }

      this.frameSize = var8;
      this.bitrate = var5;
      this.allowSeeksIfLengthUnknown = var7;
      if (var1 == -1L) {
         this.dataSize = -1L;
         this.durationUs = -9223372036854775807L;
      } else {
         this.dataSize = var1 - var3;
         this.durationUs = getTimeUsAtPosition(var1, var3, var5);
      }
   }

   private long getFramePositionForTimeUs(long var1) {
      var1 = var1 * (long)this.bitrate / 8000000L;
      int var3 = this.frameSize;
      long var4 = var1 / (long)var3 * (long)var3;
      long var6 = this.dataSize;
      var1 = var4;
      if (var6 != -1L) {
         var1 = Math.min(var4, var6 - (long)var3);
      }

      var1 = Math.max(var1, 0L);
      return this.firstFrameBytePosition + var1;
   }

   private static long getTimeUsAtPosition(long var0, long var2, int var4) {
      return Math.max(0L, var0 - var2) * 8L * 1000000L / (long)var4;
   }

   @Override
   public long getDurationUs() {
      return this.durationUs;
   }

   @Override
   public SeekMap.SeekPoints getSeekPoints(long var1) {
      if (this.dataSize == -1L && !this.allowSeeksIfLengthUnknown) {
         return new SeekMap.SeekPoints(new SeekPoint(0L, this.firstFrameBytePosition));
      } else {
         long var6 = this.getFramePositionForTimeUs(var1);
         long var4 = this.getTimeUsAtPosition(var6);
         SeekPoint var8 = new SeekPoint(var4, var6);
         if (this.dataSize != -1L && var4 < var1) {
            int var3 = this.frameSize;
            if ((long)var3 + var6 < this.inputLength) {
               var1 = var6 + (long)var3;
               return new SeekMap.SeekPoints(var8, new SeekPoint(this.getTimeUsAtPosition(var1), var1));
            }
         }

         return new SeekMap.SeekPoints(var8);
      }
   }

   public long getTimeUsAtPosition(long var1) {
      return getTimeUsAtPosition(var1, this.firstFrameBytePosition, this.bitrate);
   }

   @Override
   public boolean isSeekable() {
      boolean var1;
      if (this.dataSize == -1L && !this.allowSeeksIfLengthUnknown) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }
}
