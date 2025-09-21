package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.ConstantBitrateSeekMap;

final class ConstantBitrateSeeker extends ConstantBitrateSeekMap implements Seeker {
   public ConstantBitrateSeeker(long var1, long var3, MpegAudioUtil.Header var5, boolean var6) {
      super(var1, var3, var5.bitrate, var5.frameSize, var6);
   }

   @Override
   public long getDataEndPosition() {
      return -1L;
   }

   @Override
   public long getTimeUs(long var1) {
      return this.getTimeUsAtPosition(var1);
   }
}
