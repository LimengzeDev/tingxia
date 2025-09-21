package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

final class PsBinarySearchSeeker extends BinarySearchSeeker {
   private static final int MINIMUM_SEARCH_RANGE_BYTES = 1000;
   private static final long SEEK_TOLERANCE_US = 100000L;
   private static final int TIMESTAMP_SEARCH_BYTES = 20000;

   public PsBinarySearchSeeker(TimestampAdjuster var1, long var2, long var4) {
      super(new BinarySearchSeeker.DefaultSeekTimestampConverter(), new PsBinarySearchSeeker.PsScrSeeker(var1), var2, 0L, var2 + 1L, 0L, var4, 188L, 1000);
   }

   private static int peekIntAtPosition(byte[] var0, int var1) {
      byte var3 = var0[var1];
      byte var2 = var0[var1 + 1];
      byte var4 = var0[var1 + 2];
      return var0[var1 + 3] & 0xFF | (var3 & 0xFF) << 24 | (var2 & 0xFF) << 16 | (var4 & 0xFF) << 8;
   }

   private static final class PsScrSeeker implements BinarySearchSeeker.TimestampSeeker {
      private final ParsableByteArray packetBuffer;
      private final TimestampAdjuster scrTimestampAdjuster;

      private PsScrSeeker(TimestampAdjuster var1) {
         this.scrTimestampAdjuster = var1;
         this.packetBuffer = new ParsableByteArray();
      }

      private BinarySearchSeeker.TimestampSearchResult searchForScrValueInBuffer(ParsableByteArray var1, long var2, long var4) {
         int var8 = -1;
         long var9 = -9223372036854775807L;
         int var7 = -1;

         while (var1.bytesLeft() >= 4) {
            if (PsBinarySearchSeeker.peekIntAtPosition(var1.getData(), var1.getPosition()) != 442) {
               var1.skipBytes(1);
            } else {
               var1.skipBytes(4);
               long var13 = PsDurationReader.readScrValueFromPack(var1);
               int var6 = var7;
               long var11 = var9;
               if (var13 != -9223372036854775807L) {
                  var11 = this.scrTimestampAdjuster.adjustTsTimestamp(var13);
                  if (var11 > var2) {
                     if (var9 == -9223372036854775807L) {
                        return BinarySearchSeeker.TimestampSearchResult.overestimatedResult(var11, var4);
                     }

                     return BinarySearchSeeker.TimestampSearchResult.targetFoundResult(var4 + (long)var7);
                  }

                  if (100000L + var11 > var2) {
                     return BinarySearchSeeker.TimestampSearchResult.targetFoundResult(var4 + (long)var1.getPosition());
                  }

                  var6 = var1.getPosition();
               }

               skipToEndOfCurrentPack(var1);
               var8 = var1.getPosition();
               var7 = var6;
               var9 = var11;
            }
         }

         return var9 != -9223372036854775807L
            ? BinarySearchSeeker.TimestampSearchResult.underestimatedResult(var9, var4 + (long)var8)
            : BinarySearchSeeker.TimestampSearchResult.NO_TIMESTAMP_IN_RANGE_RESULT;
      }

      private static void skipToEndOfCurrentPack(ParsableByteArray var0) {
         int var1 = var0.limit();
         if (var0.bytesLeft() < 10) {
            var0.setPosition(var1);
         } else {
            var0.skipBytes(9);
            int var2 = var0.readUnsignedByte() & 7;
            if (var0.bytesLeft() < var2) {
               var0.setPosition(var1);
            } else {
               var0.skipBytes(var2);
               if (var0.bytesLeft() < 4) {
                  var0.setPosition(var1);
               } else {
                  if (PsBinarySearchSeeker.peekIntAtPosition(var0.getData(), var0.getPosition()) == 443) {
                     var0.skipBytes(4);
                     var2 = var0.readUnsignedShort();
                     if (var0.bytesLeft() < var2) {
                        var0.setPosition(var1);
                        return;
                     }

                     var0.skipBytes(var2);
                  }

                  while (var0.bytesLeft() >= 4) {
                     var2 = PsBinarySearchSeeker.peekIntAtPosition(var0.getData(), var0.getPosition());
                     if (var2 == 442 || var2 == 441 || var2 >>> 8 != 1) {
                        break;
                     }

                     var0.skipBytes(4);
                     if (var0.bytesLeft() < 2) {
                        var0.setPosition(var1);
                        return;
                     }

                     var2 = var0.readUnsignedShort();
                     var0.setPosition(Math.min(var0.limit(), var0.getPosition() + var2));
                  }
               }
            }
         }
      }

      @Override
      public void onSeekFinished() {
         this.packetBuffer.reset(Util.EMPTY_BYTE_ARRAY);
      }

      @Override
      public BinarySearchSeeker.TimestampSearchResult searchForTimestamp(ExtractorInput var1, long var2) throws IOException {
         long var5 = var1.getPosition();
         int var4 = (int)Math.min(20000L, var1.getLength() - var5);
         this.packetBuffer.reset(var4);
         var1.peekFully(this.packetBuffer.getData(), 0, var4);
         return this.searchForScrValueInBuffer(this.packetBuffer, var2, var5);
      }
   }
}
