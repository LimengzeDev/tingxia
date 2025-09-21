package com.google.android.exoplayer2.video;

import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.util.Assertions;

public final class VideoRendererEventListener$EventDispatcher {
   private final Handler handler;
   private final VideoRendererEventListener listener;

   public VideoRendererEventListener$EventDispatcher(Handler var1, VideoRendererEventListener var2) {
      if (var2 != null) {
         var1 = Assertions.checkNotNull(var1);
      } else {
         var1 = null;
      }

      this.handler = var1;
      this.listener = var2;
   }

   public void decoderInitialized(String var1, long var2, long var4) {
      Handler var6 = this.handler;
      if (var6 != null) {
         var6.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda9(this, var1, var2, var4));
      }
   }

   public void decoderReleased(String var1) {
      Handler var2 = this.handler;
      if (var2 != null) {
         var2.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda8(this, var1));
      }
   }

   public void disabled(DecoderCounters var1) {
      var1.ensureUpdated();
      Handler var2 = this.handler;
      if (var2 != null) {
         var2.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda3(this, var1));
      }
   }

   public void droppedFrames(int var1, long var2) {
      Handler var4 = this.handler;
      if (var4 != null) {
         var4.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(this, var1, var2));
      }
   }

   public void enabled(DecoderCounters var1) {
      Handler var2 = this.handler;
      if (var2 != null) {
         var2.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda4(this, var1));
      }
   }

   public void inputFormatChanged(Format var1, DecoderReuseEvaluation var2) {
      Handler var3 = this.handler;
      if (var3 != null) {
         var3.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda2(this, var1, var2));
      }
   }

   public void renderedFirstFrame(Object var1) {
      if (this.handler != null) {
         long var2 = SystemClock.elapsedRealtime();
         this.handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda7(this, var1, var2));
      }
   }

   public void reportVideoFrameProcessingOffset(long var1, int var3) {
      Handler var4 = this.handler;
      if (var4 != null) {
         var4.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda1(this, var1, var3));
      }
   }

   public void videoCodecError(Exception var1) {
      Handler var2 = this.handler;
      if (var2 != null) {
         var2.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda6(this, var1));
      }
   }

   public void videoSizeChanged(VideoSize var1) {
      Handler var2 = this.handler;
      if (var2 != null) {
         var2.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda5(this, var1));
      }
   }
}
