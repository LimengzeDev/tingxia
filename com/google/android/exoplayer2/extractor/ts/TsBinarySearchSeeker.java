package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

final class TsBinarySearchSeeker extends BinarySearchSeeker {
   private static final int MINIMUM_SEARCH_RANGE_BYTES = 940;
   private static final long SEEK_TOLERANCE_US = 100000L;

   public TsBinarySearchSeeker(TimestampAdjuster var1, long var2, long var4, int var6, int var7) {
      super(
         new BinarySearchSeeker.DefaultSeekTimestampConverter(),
         new TsBinarySearchSeeker.TsPcrSeeker(var6, var1, var7),
         var2,
         0L,
         var2 + 1L,
         0L,
         var4,
         188L,
         940
      );
   }

   private static final class TsPcrSeeker implements BinarySearchSeeker.TimestampSeeker {
      private final ParsableByteArray packetBuffer;
      private final int pcrPid;
      private final TimestampAdjuster pcrTimestampAdjuster;
      private final int timestampSearchBytes;

      public TsPcrSeeker(int var1, TimestampAdjuster var2, int var3) {
         this.pcrPid = var1;
         this.pcrTimestampAdjuster = var2;
         this.timestampSearchBytes = var3;
         this.packetBuffer = new ParsableByteArray();
      }

      private BinarySearchSeeker.TimestampSearchResult searchForPcrValueInBuffer(ParsableByteArray var1, long var2, long var4) {
         int var8 = var1.limit();
         long var17 = -1L;
         long var13 = -1L;
         long var9 = -9223372036854775807L;

         while (var1.bytesLeft() >= 188) {
            int var6 = TsUtil.findSyncBytePosition(var1.getData(), var1.getPosition(), var8);
            int var7 = var6 + 188;
            if (var7 > var8) {
               break;
            }

            var17 = TsUtil.readPcrFromPacket(var1, var6, this.pcrPid);
            long var15 = var13;
            long var11 = var9;
            if (var17 != -9223372036854775807L) {
               var11 = this.pcrTimestampAdjuster.adjustTsTimestamp(var17);
               if (var11 > var2) {
                  if (var9 == -9223372036854775807L) {
                     return BinarySearchSeeker.TimestampSearchResult.overestimatedResult(var11, var4);
                  }

                  return BinarySearchSeeker.TimestampSearchResult.targetFoundResult(var4 + var13);
               }

               if (100000L + var11 > var2) {
                  return BinarySearchSeeker.TimestampSearchResult.targetFoundResult(var4 + (long)var6);
               }

               var15 = (long)var6;
            }

            var1.setPosition(var7);
            var17 = (long)var7;
            var13 = var15;
            var9 = var11;
         }

         return var9 != -9223372036854775807L
            ? BinarySearchSeeker.TimestampSearchResult.underestimatedResult(var9, var4 + var17)
            : BinarySearchSeeker.TimestampSearchResult.NO_TIMESTAMP_IN_RANGE_RESULT;
      }

      @Override
      public void onSeekFinished() {
         this.packetBuffer.reset(Util.EMPTY_BYTE_ARRAY);
      }

      @Override
      public BinarySearchSeeker.TimestampSearchResult searchForTimestamp(ExtractorInput var1, long var2) throws IOException {
         long var5 = var1.getPosition();
         int var4 = (int)Math.min((long)this.timestampSearchBytes, var1.getLength() - var5);
         this.packetBuffer.reset(var4);
         var1.peekFully(this.packetBuffer.getData(), 0, var4);
         return this.searchForPcrValueInBuffer(this.packetBuffer, var2, var5);
      }
   }
}
