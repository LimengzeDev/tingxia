package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

final class TsDurationReader {
   private static final String TAG = "TsDurationReader";
   private long durationUs;
   private long firstPcrValue;
   private boolean isDurationRead;
   private boolean isFirstPcrValueRead;
   private boolean isLastPcrValueRead;
   private long lastPcrValue;
   private final ParsableByteArray packetBuffer;
   private final TimestampAdjuster pcrTimestampAdjuster;
   private final int timestampSearchBytes;

   TsDurationReader(int var1) {
      this.timestampSearchBytes = var1;
      this.pcrTimestampAdjuster = new TimestampAdjuster(0L);
      this.firstPcrValue = -9223372036854775807L;
      this.lastPcrValue = -9223372036854775807L;
      this.durationUs = -9223372036854775807L;
      this.packetBuffer = new ParsableByteArray();
   }

   private int finishReadDuration(ExtractorInput var1) {
      this.packetBuffer.reset(Util.EMPTY_BYTE_ARRAY);
      this.isDurationRead = true;
      var1.resetPeekPosition();
      return 0;
   }

   private int readFirstPcrValue(ExtractorInput var1, PositionHolder var2, int var3) throws IOException {
      int var4 = (int)Math.min((long)this.timestampSearchBytes, var1.getLength());
      long var5 = var1.getPosition();
      long var7 = (long)0;
      if (var5 != var7) {
         var2.position = var7;
         return 1;
      } else {
         this.packetBuffer.reset(var4);
         var1.resetPeekPosition();
         var1.peekFully(this.packetBuffer.getData(), 0, var4);
         this.firstPcrValue = this.readFirstPcrValueFromBuffer(this.packetBuffer, var3);
         this.isFirstPcrValueRead = true;
         return 0;
      }
   }

   private long readFirstPcrValueFromBuffer(ParsableByteArray var1, int var2) {
      int var3 = var1.getPosition();

      for (int var4 = var1.limit(); var3 < var4; var3++) {
         if (var1.getData()[var3] == 71) {
            long var5 = TsUtil.readPcrFromPacket(var1, var3, var2);
            if (var5 != -9223372036854775807L) {
               return var5;
            }
         }
      }

      return -9223372036854775807L;
   }

   private int readLastPcrValue(ExtractorInput var1, PositionHolder var2, int var3) throws IOException {
      long var5 = var1.getLength();
      int var4 = (int)Math.min((long)this.timestampSearchBytes, var5);
      var5 -= (long)var4;
      if (var1.getPosition() != var5) {
         var2.position = var5;
         return 1;
      } else {
         this.packetBuffer.reset(var4);
         var1.resetPeekPosition();
         var1.peekFully(this.packetBuffer.getData(), 0, var4);
         this.lastPcrValue = this.readLastPcrValueFromBuffer(this.packetBuffer, var3);
         this.isLastPcrValueRead = true;
         return 0;
      }
   }

   private long readLastPcrValueFromBuffer(ParsableByteArray var1, int var2) {
      int var4 = var1.getPosition();
      int var5 = var1.limit();

      for (int var3 = var5 - 188; var3 >= var4; var3--) {
         if (TsUtil.isStartOfTsPacket(var1.getData(), var4, var5, var3)) {
            long var6 = TsUtil.readPcrFromPacket(var1, var3, var2);
            if (var6 != -9223372036854775807L) {
               return var6;
            }
         }
      }

      return -9223372036854775807L;
   }

   public long getDurationUs() {
      return this.durationUs;
   }

   public TimestampAdjuster getPcrTimestampAdjuster() {
      return this.pcrTimestampAdjuster;
   }

   public boolean isDurationReadFinished() {
      return this.isDurationRead;
   }

   public int readDuration(ExtractorInput var1, PositionHolder var2, int var3) throws IOException {
      if (var3 <= 0) {
         return this.finishReadDuration(var1);
      } else if (!this.isLastPcrValueRead) {
         return this.readLastPcrValue(var1, var2, var3);
      } else if (this.lastPcrValue == -9223372036854775807L) {
         return this.finishReadDuration(var1);
      } else if (!this.isFirstPcrValueRead) {
         return this.readFirstPcrValue(var1, var2, var3);
      } else {
         long var4 = this.firstPcrValue;
         if (var4 == -9223372036854775807L) {
            return this.finishReadDuration(var1);
         } else {
            var4 = this.pcrTimestampAdjuster.adjustTsTimestamp(var4);
            var4 = this.pcrTimestampAdjuster.adjustTsTimestamp(this.lastPcrValue) - var4;
            this.durationUs = var4;
            if (var4 < 0L) {
               StringBuilder var6 = new StringBuilder(65);
               var6.append("Invalid duration: ");
               var6.append(var4);
               var6.append(". Using TIME_UNSET instead.");
               Log.w("TsDurationReader", var6.toString());
               this.durationUs = -9223372036854775807L;
            }

            return this.finishReadDuration(var1);
         }
      }
   }
}
