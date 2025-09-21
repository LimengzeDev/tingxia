package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

public final class PassthroughSectionPayloadReader implements SectionPayloadReader {
   private Format format;
   private TrackOutput output;
   private TimestampAdjuster timestampAdjuster;

   public PassthroughSectionPayloadReader(String var1) {
      this.format = new Format.Builder().setSampleMimeType(var1).build();
   }

   @EnsuresNonNull({"timestampAdjuster", "output"})
   private void assertInitialized() {
      Assertions.checkStateNotNull(this.timestampAdjuster);
      Util.castNonNull(this.output);
   }

   @Override
   public void consume(ParsableByteArray var1) {
      this.assertInitialized();
      long var3 = this.timestampAdjuster.getLastAdjustedTimestampUs();
      long var5 = this.timestampAdjuster.getTimestampOffsetUs();
      if (var3 != -9223372036854775807L && var5 != -9223372036854775807L) {
         if (var5 != this.format.subsampleOffsetUs) {
            Format var7 = this.format.buildUpon().setSubsampleOffsetUs(var5).build();
            this.format = var7;
            this.output.format(var7);
         }

         int var2 = var1.bytesLeft();
         this.output.sampleData(var1, var2);
         this.output.sampleMetadata(var3, 1, var2, 0, null);
      }
   }

   @Override
   public void init(TimestampAdjuster var1, ExtractorOutput var2, TsPayloadReader.TrackIdGenerator var3) {
      this.timestampAdjuster = var1;
      var3.generateNewId();
      TrackOutput var4 = var2.track(var3.getTrackId(), 5);
      this.output = var4;
      var4.format(this.format);
   }
}
