package com.google.android.exoplayer2.extractor.flac;

import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.FlacFrameReader;
import com.google.android.exoplayer2.extractor.FlacStreamMetadata;
import java.io.IOException;

final class FlacBinarySearchSeeker extends BinarySearchSeeker {
   public FlacBinarySearchSeeker(FlacStreamMetadata var1, int var2, long var3, long var5) {
      super(
         new FlacBinarySearchSeeker$$ExternalSyntheticLambda0(var1),
         new FlacBinarySearchSeeker.FlacTimestampSeeker(var1, var2),
         var1.getDurationUs(),
         0L,
         var1.totalSamples,
         var3,
         var5,
         var1.getApproxBytesPerFrame(),
         Math.max(6, var1.minFrameSize)
      );
   }

   private static final class FlacTimestampSeeker implements BinarySearchSeeker.TimestampSeeker {
      private final FlacStreamMetadata flacStreamMetadata;
      private final int frameStartMarker;
      private final FlacFrameReader.SampleNumberHolder sampleNumberHolder;

      private FlacTimestampSeeker(FlacStreamMetadata var1, int var2) {
         this.flacStreamMetadata = var1;
         this.frameStartMarker = var2;
         this.sampleNumberHolder = new FlacFrameReader.SampleNumberHolder();
      }

      private long findNextFrame(ExtractorInput var1) throws IOException {
         while (
            var1.getPeekPosition() < var1.getLength() - 6L
               && !FlacFrameReader.checkFrameHeaderFromPeek(var1, this.flacStreamMetadata, this.frameStartMarker, this.sampleNumberHolder)
         ) {
            var1.advancePeekPosition(1);
         }

         if (var1.getPeekPosition() >= var1.getLength() - 6L) {
            var1.advancePeekPosition((int)(var1.getLength() - var1.getPeekPosition()));
            return this.flacStreamMetadata.totalSamples;
         } else {
            return this.sampleNumberHolder.sampleNumber;
         }
      }

      @Override
      public BinarySearchSeeker.TimestampSearchResult searchForTimestamp(ExtractorInput var1, long var2) throws IOException {
         long var6 = var1.getPosition();
         long var12 = this.findNextFrame(var1);
         long var4 = var1.getPeekPosition();
         var1.advancePeekPosition(Math.max(6, this.flacStreamMetadata.minFrameSize));
         long var8 = this.findNextFrame(var1);
         long var10 = var1.getPeekPosition();
         if (var12 <= var2 && var8 > var2) {
            return BinarySearchSeeker.TimestampSearchResult.targetFoundResult(var4);
         } else {
            return var8 <= var2
               ? BinarySearchSeeker.TimestampSearchResult.underestimatedResult(var8, var10)
               : BinarySearchSeeker.TimestampSearchResult.overestimatedResult(var12, var6);
         }
      }
   }
}
