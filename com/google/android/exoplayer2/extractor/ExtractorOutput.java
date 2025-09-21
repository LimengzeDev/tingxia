package com.google.android.exoplayer2.extractor;

public interface ExtractorOutput {
   ExtractorOutput PLACEHOLDER = new ExtractorOutput() {
      @Override
      public void endTracks() {
         throw new UnsupportedOperationException();
      }

      @Override
      public void seekMap(SeekMap var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public TrackOutput track(int var1, int var2) {
         throw new UnsupportedOperationException();
      }
   };

   void endTracks();

   void seekMap(SeekMap var1);

   TrackOutput track(int var1, int var2);
}
