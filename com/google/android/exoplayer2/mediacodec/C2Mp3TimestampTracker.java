package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import java.nio.ByteBuffer;

final class C2Mp3TimestampTracker {
   private static final long DECODER_DELAY_FRAMES = 529L;
   private static final String TAG = "C2Mp3TimestampTracker";
   private long anchorTimestampUs;
   private long processedFrames;
   private boolean seenInvalidMpegAudioHeader;

   private long getBufferTimestampUs(long var1) {
      return this.anchorTimestampUs + Math.max(0L, (this.processedFrames - 529L) * 1000000L / var1);
   }

   public long getLastOutputBufferPresentationTimeUs(Format var1) {
      return this.getBufferTimestampUs((long)var1.sampleRate);
   }

   public void reset() {
      this.anchorTimestampUs = 0L;
      this.processedFrames = 0L;
      this.seenInvalidMpegAudioHeader = false;
   }

   public long updateAndGetPresentationTimeUs(Format var1, DecoderInputBuffer var2) {
      if (this.processedFrames == 0L) {
         this.anchorTimestampUs = var2.timeUs;
      }

      if (this.seenInvalidMpegAudioHeader) {
         return var2.timeUs;
      } else {
         ByteBuffer var7 = (ByteBuffer)Assertions.checkNotNull(var2.data);
         int var3 = 0;

         int var4;
         for (var4 = 0; var3 < 4; var3++) {
            var4 = var4 << 8 | var7.get(var3) & 255;
         }

         var3 = MpegAudioUtil.parseMpegAudioFrameSampleCount(var4);
         if (var3 == -1) {
            this.seenInvalidMpegAudioHeader = true;
            this.processedFrames = 0L;
            this.anchorTimestampUs = var2.timeUs;
            Log.w("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
            return var2.timeUs;
         } else {
            long var5 = this.getBufferTimestampUs((long)var1.sampleRate);
            this.processedFrames += (long)var3;
            return var5;
         }
      }
   }
}
