package com.google.android.exoplayer2.extractor.flac;

import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.extractor.FlacStreamMetadata;

// $VF: synthetic class
public final class FlacBinarySearchSeeker$$ExternalSyntheticLambda0 implements BinarySearchSeeker.SeekTimestampConverter {
   public final FlacStreamMetadata f$0;

   @Override
   public final long timeUsToTargetTime(long var1) {
      return this.f$0.getSampleNumber(var1);
   }
}
