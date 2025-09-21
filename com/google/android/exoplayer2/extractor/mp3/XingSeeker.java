package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

final class XingSeeker implements Seeker {
   private static final String TAG = "XingSeeker";
   private final long dataEndPosition;
   private final long dataSize;
   private final long dataStartPosition;
   private final long durationUs;
   private final long[] tableOfContents;
   private final int xingFrameSize;

   private XingSeeker(long var1, int var3, long var4) {
      this(var1, var3, var4, -1L, null);
   }

   private XingSeeker(long var1, int var3, long var4, long var6, long[] var8) {
      this.dataStartPosition = var1;
      this.xingFrameSize = var3;
      this.durationUs = var4;
      this.tableOfContents = var8;
      this.dataSize = var6;
      var4 = -1L;
      if (var6 == -1L) {
         var1 = var4;
      } else {
         var1 += var6;
      }

      this.dataEndPosition = var1;
   }

   public static XingSeeker create(long var0, long var2, MpegAudioUtil.Header var4, ParsableByteArray var5) {
      int var6 = var4.samplesPerFrame;
      int var8 = var4.sampleRate;
      int var9 = var5.readInt();
      if ((var9 & 1) == 1) {
         int var7 = var5.readUnsignedIntToInt();
         if (var7 != 0) {
            long var14 = Util.scaleLargeTimestamp((long)var7, (long)var6 * 1000000L, (long)var8);
            if ((var9 & 6) != 6) {
               return new XingSeeker(var2, var4.frameSize, var14);
            }

            long var10 = var5.readUnsignedInt();
            long[] var16 = new long[100];

            for (int var18 = 0; var18 < 100; var18++) {
               var16[var18] = (long)var5.readUnsignedByte();
            }

            if (var0 != -1L) {
               long var12 = var2 + var10;
               if (var0 != var12) {
                  StringBuilder var17 = new StringBuilder(67);
                  var17.append("XING data size mismatch: ");
                  var17.append(var0);
                  var17.append(", ");
                  var17.append(var12);
                  Log.w("XingSeeker", var17.toString());
               }
            }

            return new XingSeeker(var2, var4.frameSize, var14, var10, var16);
         }
      }

      return null;
   }

   private long getTimeUsForTableIndex(int var1) {
      return this.durationUs * (long)var1 / 100L;
   }

   @Override
   public long getDataEndPosition() {
      return this.dataEndPosition;
   }

   @Override
   public long getDurationUs() {
      return this.durationUs;
   }

   @Override
   public SeekMap.SeekPoints getSeekPoints(long var1) {
      if (!this.isSeekable()) {
         return new SeekMap.SeekPoints(new SeekPoint(0L, this.dataStartPosition + (long)this.xingFrameSize));
      } else {
         var1 = Util.constrainValue(var1, 0L, this.durationUs);
         double var5 = (double)var1 * 100.0 / (double)this.durationUs;
         double var3 = 0.0;
         if (!(var5 <= 0.0)) {
            if (var5 >= 100.0) {
               var3 = 256.0;
            } else {
               int var9 = (int)var5;
               long[] var12 = (long[])Assertions.checkStateNotNull(this.tableOfContents);
               double var7 = (double)var12[var9];
               if (var9 == 99) {
                  var3 = 256.0;
               } else {
                  var3 = (double)var12[var9 + 1];
               }

               var3 = var7 + (var5 - (double)var9) * (var3 - var7);
            }
         }

         long var10 = Util.constrainValue(Math.round(var3 / 256.0 * (double)this.dataSize), (long)this.xingFrameSize, this.dataSize - 1L);
         return new SeekMap.SeekPoints(new SeekPoint(var1, this.dataStartPosition + var10));
      }
   }

   @Override
   public long getTimeUs(long var1) {
      var1 -= this.dataStartPosition;
      if (this.isSeekable() && var1 > (long)this.xingFrameSize) {
         long[] var13 = (long[])Assertions.checkStateNotNull(this.tableOfContents);
         double var3 = (double)var1 * 256.0 / (double)this.dataSize;
         int var6 = Util.binarySearchFloor(var13, (long)var3, true, true);
         long var11 = this.getTimeUsForTableIndex(var6);
         long var7 = var13[var6];
         int var5 = var6 + 1;
         long var9 = this.getTimeUsForTableIndex(var5);
         if (var6 == 99) {
            var1 = 256L;
         } else {
            var1 = var13[var5];
         }

         if (var7 == var1) {
            var3 = 0.0;
         } else {
            var3 = (var3 - (double)var7) / (double)(var1 - var7);
         }

         return var11 + Math.round(var3 * (double)(var9 - var11));
      } else {
         return 0L;
      }
   }

   @Override
   public boolean isSeekable() {
      boolean var1;
      if (this.tableOfContents != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
