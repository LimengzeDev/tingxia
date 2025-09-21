package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.extractor.SeekMap;

interface Seeker extends SeekMap {
   long getDataEndPosition();

   long getTimeUs(long var1);

   public static class UnseekableSeeker extends SeekMap.Unseekable implements Seeker {
      public UnseekableSeeker() {
         super(-9223372036854775807L);
      }

      @Override
      public long getDataEndPosition() {
         return -1L;
      }

      @Override
      public long getTimeUs(long var1) {
         return 0L;
      }
   }
}
