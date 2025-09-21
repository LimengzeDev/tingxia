package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

final class VbriSeeker implements Seeker {
   private static final String TAG = "VbriSeeker";
   private final long dataEndPosition;
   private final long durationUs;
   private final long[] positions;
   private final long[] timesUs;

   private VbriSeeker(long[] var1, long[] var2, long var3, long var5) {
      this.timesUs = var1;
      this.positions = var2;
      this.durationUs = var3;
      this.dataEndPosition = var5;
   }

   public static VbriSeeker create(long var0, long var2, MpegAudioUtil.Header var4, ParsableByteArray var5) {
      var5.skipBytes(10);
      int var6 = var5.readInt();
      if (var6 <= 0) {
         return null;
      } else {
         int var7 = var4.sampleRate;
         long var11 = (long)var6;
         short var21;
         if (var7 >= 32000) {
            var21 = 1152;
         } else {
            var21 = 576;
         }

         long var15 = Util.scaleLargeTimestamp(var11, 1000000L * (long)var21, (long)var7);
         int var10 = var5.readUnsignedShort();
         var7 = var5.readUnsignedShort();
         int var9 = var5.readUnsignedShort();
         var5.skipBytes(2);
         long var13 = var2 + (long)var4.frameSize;
         long[] var19 = new long[var10];
         long[] var17 = new long[var10];
         int var8 = 0;
         var11 = var2;

         for (long var18 = var13; var8 < var10; var8++) {
            var19[var8] = (long)var8 * var15 / (long)var10;
            var17[var8] = Math.max(var11, var18);
            if (var9 != 1) {
               if (var9 != 2) {
                  if (var9 != 3) {
                     if (var9 != 4) {
                        return null;
                     }

                     var21 = var5.readUnsignedIntToInt();
                  } else {
                     var21 = var5.readUnsignedInt24();
                  }
               } else {
                  var21 = var5.readUnsignedShort();
               }
            } else {
               var21 = var5.readUnsignedByte();
            }

            var11 += (long)(var21 * var7);
         }

         if (var0 != -1L && var0 != var11) {
            StringBuilder var20 = new StringBuilder(67);
            var20.append("VBRI data size mismatch: ");
            var20.append(var0);
            var20.append(", ");
            var20.append(var11);
            Log.w("VbriSeeker", var20.toString());
         }

         return new VbriSeeker(var19, var17, var15, var11);
      }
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
      int var3 = Util.binarySearchFloor(this.timesUs, var1, true, true);
      SeekPoint var5 = new SeekPoint(this.timesUs[var3], this.positions[var3]);
      if (var5.timeUs < var1 && var3 != this.timesUs.length - 1) {
         long[] var4 = this.timesUs;
         return new SeekMap.SeekPoints(var5, new SeekPoint(var4[++var3], this.positions[var3]));
      } else {
         return new SeekMap.SeekPoints(var5);
      }
   }

   @Override
   public long getTimeUs(long var1) {
      return this.timesUs[Util.binarySearchFloor(this.positions, var1, true, true)];
   }

   @Override
   public boolean isSeekable() {
      return true;
   }
}
