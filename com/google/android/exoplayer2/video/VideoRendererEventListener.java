package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;

public interface VideoRendererEventListener {
   void onDroppedFrames(int var1, long var2);

   void onRenderedFirstFrame(Object var1, long var2);

   void onVideoCodecError(Exception var1);

   void onVideoDecoderInitialized(String var1, long var2, long var4);

   void onVideoDecoderReleased(String var1);

   void onVideoDisabled(DecoderCounters var1);

   void onVideoEnabled(DecoderCounters var1);

   void onVideoFrameProcessingOffset(long var1, int var3);

   @Deprecated
   void onVideoInputFormatChanged(Format var1);

   void onVideoInputFormatChanged(Format var1, DecoderReuseEvaluation var2);

   void onVideoSizeChanged(VideoSize var1);
}
