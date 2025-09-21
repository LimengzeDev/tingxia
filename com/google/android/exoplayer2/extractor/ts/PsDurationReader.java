package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

final class PsDurationReader {
   private static final String TAG = "PsDurationReader";
   private static final int TIMESTAMP_SEARCH_BYTES = 20000;
   private long durationUs;
   private long firstScrValue;
   private boolean isDurationRead;
   private boolean isFirstScrValueRead;
   private boolean isLastScrValueRead;
   private long lastScrValue;
   private final ParsableByteArray packetBuffer;
   private final TimestampAdjuster scrTimestampAdjuster = new TimestampAdjuster(0L);

   PsDurationReader() {
      this.firstScrValue = -9223372036854775807L;
      this.lastScrValue = -9223372036854775807L;
      this.durationUs = -9223372036854775807L;
      this.packetBuffer = new ParsableByteArray();
   }

   private static boolean checkMarkerBits(byte[] var0) {
      boolean var1 = false;
      if ((var0[0] & 196) != 68) {
         return false;
      } else if ((var0[2] & 4) != 4) {
         return false;
      } else if ((var0[4] & 4) != 4) {
         return false;
      } else if ((var0[5] & 1) != 1) {
         return false;
      } else {
         if ((var0[8] & 3) == 3) {
            var1 = true;
         }

         return var1;
      }
   }

   private int finishReadDuration(ExtractorInput var1) {
      this.packetBuffer.reset(Util.EMPTY_BYTE_ARRAY);
      this.isDurationRead = true;
      var1.resetPeekPosition();
      return 0;
   }

   private int peekIntAtPosition(byte[] var1, int var2) {
      byte var4 = var1[var2];
      byte var5 = var1[var2 + 1];
      byte var3 = var1[var2 + 2];
      return var1[var2 + 3] & 0xFF | (var4 & 0xFF) << 24 | (var5 & 0xFF) << 16 | (var3 & 0xFF) << 8;
   }

   private int readFirstScrValue(ExtractorInput var1, PositionHolder var2) throws IOException {
      int var3 = (int)Math.min(20000L, var1.getLength());
      long var6 = var1.getPosition();
      long var4 = (long)0;
      if (var6 != var4) {
         var2.position = var4;
         return 1;
      } else {
         this.packetBuffer.reset(var3);
         var1.resetPeekPosition();
         var1.peekFully(this.packetBuffer.getData(), 0, var3);
         this.firstScrValue = this.readFirstScrValueFromBuffer(this.packetBuffer);
         this.isFirstScrValueRead = true;
         return 0;
      }
   }

   private long readFirstScrValueFromBuffer(ParsableByteArray var1) {
      int var2 = var1.getPosition();

      for (int var3 = var1.limit(); var2 < var3 - 3; var2++) {
         if (this.peekIntAtPosition(var1.getData(), var2) == 442) {
            var1.setPosition(var2 + 4);
            long var4 = readScrValueFromPack(var1);
            if (var4 != -9223372036854775807L) {
               return var4;
            }
         }
      }

      return -9223372036854775807L;
   }

   private int readLastScrValue(ExtractorInput var1, PositionHolder var2) throws IOException {
      long var4 = var1.getLength();
      int var3 = (int)Math.min(20000L, var4);
      var4 -= (long)var3;
      if (var1.getPosition() != var4) {
         var2.position = var4;
         return 1;
      } else {
         this.packetBuffer.reset(var3);
         var1.resetPeekPosition();
         var1.peekFully(this.packetBuffer.getData(), 0, var3);
         this.lastScrValue = this.readLastScrValueFromBuffer(this.packetBuffer);
         this.isLastScrValueRead = true;
         return 0;
      }
   }

   private long readLastScrValueFromBuffer(ParsableByteArray var1) {
      int var3 = var1.getPosition();

      for (int var2 = var1.limit() - 4; var2 >= var3; var2--) {
         if (this.peekIntAtPosition(var1.getData(), var2) == 442) {
            var1.setPosition(var2 + 4);
            long var4 = readScrValueFromPack(var1);
            if (var4 != -9223372036854775807L) {
               return var4;
            }
         }
      }

      return -9223372036854775807L;
   }

   public static long readScrValueFromPack(ParsableByteArray var0) {
      int var1 = var0.getPosition();
      if (var0.bytesLeft() < 9) {
         return -9223372036854775807L;
      } else {
         byte[] var2 = new byte[9];
         var0.readBytes(var2, 0, 9);
         var0.setPosition(var1);
         return !checkMarkerBits(var2) ? -9223372036854775807L : readScrValueFromPackHeader(var2);
      }
   }

   private static long readScrValueFromPackHeader(byte[] var0) {
      return ((long)var0[0] & 56L) >> 3 << 30
         | ((long)var0[0] & 3L) << 28
         | ((long)var0[1] & 255L) << 20
         | ((long)var0[2] & 248L) >> 3 << 15
         | ((long)var0[2] & 3L) << 13
         | ((long)var0[3] & 255L) << 5
         | ((long)var0[4] & 248L) >> 3;
   }

   public long getDurationUs() {
      return this.durationUs;
   }

   public TimestampAdjuster getScrTimestampAdjuster() {
      return this.scrTimestampAdjuster;
   }

   public boolean isDurationReadFinished() {
      return this.isDurationRead;
   }

   public int readDuration(ExtractorInput var1, PositionHolder var2) throws IOException {
      if (!this.isLastScrValueRead) {
         return this.readLastScrValue(var1, var2);
      } else if (this.lastScrValue == -9223372036854775807L) {
         return this.finishReadDuration(var1);
      } else if (!this.isFirstScrValueRead) {
         return this.readFirstScrValue(var1, var2);
      } else {
         long var3 = this.firstScrValue;
         if (var3 == -9223372036854775807L) {
            return this.finishReadDuration(var1);
         } else {
            var3 = this.scrTimestampAdjuster.adjustTsTimestamp(var3);
            var3 = this.scrTimestampAdjuster.adjustTsTimestamp(this.lastScrValue) - var3;
            this.durationUs = var3;
            if (var3 < 0L) {
               StringBuilder var5 = new StringBuilder(65);
               var5.append("Invalid duration: ");
               var5.append(var3);
               var5.append(". Using TIME_UNSET instead.");
               Log.w("PsDurationReader", var5.toString());
               this.durationUs = -9223372036854775807L;
            }

            return this.finishReadDuration(var1);
         }
      }
   }
}
