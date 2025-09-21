package com.google.android.exoplayer2.extractor;

public final class DummyExtractorOutput implements ExtractorOutput {
   @Override
   public void endTracks() {
   }

   @Override
   public void seekMap(SeekMap var1) {
   }

   @Override
   public TrackOutput track(int var1, int var2) {
      return new DummyTrackOutput();
   }
}
