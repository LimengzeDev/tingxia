package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;

public final class EmptySampleStream implements SampleStream {
   @Override
   public boolean isReady() {
      return true;
   }

   @Override
   public void maybeThrowError() {
   }

   @Override
   public int readData(FormatHolder var1, DecoderInputBuffer var2, int var3) {
      var2.setFlags(4);
      return -4;
   }

   @Override
   public int skipData(long var1) {
      return 0;
   }
}
