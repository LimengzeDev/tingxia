package com.google.android.exoplayer2.audio;

import android.os.Handler;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.util.Assertions;

public interface AudioRendererEventListener {
   void onAudioCodecError(Exception var1);

   void onAudioDecoderInitialized(String var1, long var2, long var4);

   void onAudioDecoderReleased(String var1);

   void onAudioDisabled(DecoderCounters var1);

   void onAudioEnabled(DecoderCounters var1);

   @Deprecated
   void onAudioInputFormatChanged(Format var1);

   void onAudioInputFormatChanged(Format var1, DecoderReuseEvaluation var2);

   void onAudioPositionAdvancing(long var1);

   void onAudioSinkError(Exception var1);

   void onAudioUnderrun(int var1, long var2, long var4);

   void onSkipSilenceEnabledChanged(boolean var1);

   public static final class EventDispatcher {
      private final Handler handler;
      private final AudioRendererEventListener listener;

      public EventDispatcher(Handler var1, AudioRendererEventListener var2) {
         if (var2 != null) {
            var1 = (Handler)Assertions.checkNotNull(var1);
         } else {
            var1 = null;
         }

         this.handler = var1;
         this.listener = var2;
      }

      public void audioCodecError(Exception var1) {
         Handler var2 = this.handler;
         if (var2 != null) {
            var2.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda5(this, var1));
         }
      }

      public void audioSinkError(Exception var1) {
         Handler var2 = this.handler;
         if (var2 != null) {
            var2.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda6(this, var1));
         }
      }

      public void decoderInitialized(String var1, long var2, long var4) {
         Handler var6 = this.handler;
         if (var6 != null) {
            var6.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda8(this, var1, var2, var4));
         }
      }

      public void decoderReleased(String var1) {
         Handler var2 = this.handler;
         if (var2 != null) {
            var2.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda7(this, var1));
         }
      }

      public void disabled(DecoderCounters var1) {
         var1.ensureUpdated();
         Handler var2 = this.handler;
         if (var2 != null) {
            var2.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda3(this, var1));
         }
      }

      public void enabled(DecoderCounters var1) {
         Handler var2 = this.handler;
         if (var2 != null) {
            var2.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda4(this, var1));
         }
      }

      public void inputFormatChanged(Format var1, DecoderReuseEvaluation var2) {
         Handler var3 = this.handler;
         if (var3 != null) {
            var3.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda2(this, var1, var2));
         }
      }

      public void positionAdvancing(long var1) {
         Handler var3 = this.handler;
         if (var3 != null) {
            var3.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda1(this, var1));
         }
      }

      public void skipSilenceEnabledChanged(boolean var1) {
         Handler var2 = this.handler;
         if (var2 != null) {
            var2.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda9(this, var1));
         }
      }

      public void underrun(int var1, long var2, long var4) {
         Handler var6 = this.handler;
         if (var6 != null) {
            var6.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(this, var1, var2, var4));
         }
      }
   }
}
