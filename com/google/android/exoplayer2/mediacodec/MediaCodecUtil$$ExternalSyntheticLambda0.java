package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.Format;

// $VF: synthetic class
public final class MediaCodecUtil$$ExternalSyntheticLambda0 implements MediaCodecUtil.ScoreProvider {
   public final Format f$0;

   @Override
   public final int getScore(Object var1) {
      return MediaCodecUtil.lambda$getDecoderInfosSortedByFormatSupport$0(this.f$0, (MediaCodecInfo)var1);
   }
}
