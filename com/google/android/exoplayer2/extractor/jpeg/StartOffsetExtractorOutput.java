package com.google.android.exoplayer2.extractor.jpeg;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.TrackOutput;

public final class StartOffsetExtractorOutput implements ExtractorOutput {
   private final ExtractorOutput extractorOutput;
   private final long startOffset;

   public StartOffsetExtractorOutput(long var1, ExtractorOutput var3) {
      this.startOffset = var1;
      this.extractorOutput = var3;
   }

   @Override
   public void endTracks() {
      this.extractorOutput.endTracks();
   }

   @Override
   public void seekMap(SeekMap var1) {
      this.extractorOutput
         .seekMap(
            new SeekMap(this, var1) {
               final StartOffsetExtractorOutput this$0;
               final SeekMap val$seekMap;

               {
                  this.this$0 = var1;
                  this.val$seekMap = var2;
               }

               @Override
               public long getDurationUs() {
                  return this.val$seekMap.getDurationUs();
               }

               @Override
               public SeekMap.SeekPoints getSeekPoints(long var1) {
                  SeekMap.SeekPoints var3 = this.val$seekMap.getSeekPoints(var1);
                  return new SeekMap.SeekPoints(
                     new SeekPoint(var3.first.timeUs, var3.first.position + this.this$0.startOffset),
                     new SeekPoint(var3.second.timeUs, var3.second.position + this.this$0.startOffset)
                  );
               }

               @Override
               public boolean isSeekable() {
                  return this.val$seekMap.isSeekable();
               }
            }
         );
   }

   @Override
   public TrackOutput track(int var1, int var2) {
      return this.extractorOutput.track(var1, var2);
   }
}
