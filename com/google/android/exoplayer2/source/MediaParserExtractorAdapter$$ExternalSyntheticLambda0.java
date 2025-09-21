package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.analytics.PlayerId;

// $VF: synthetic class
public final class MediaParserExtractorAdapter$$ExternalSyntheticLambda0 implements ProgressiveMediaExtractor.Factory {
   public static final MediaParserExtractorAdapter$$ExternalSyntheticLambda0 INSTANCE = new MediaParserExtractorAdapter$$ExternalSyntheticLambda0();

   @Override
   public final ProgressiveMediaExtractor createProgressiveMediaExtractor(PlayerId var1) {
      return new MediaParserExtractorAdapter(var1);
   }
}
