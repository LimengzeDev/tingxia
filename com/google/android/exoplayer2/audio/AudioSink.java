package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.analytics.PlayerId;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;

public interface AudioSink {
   long CURRENT_POSITION_NOT_SET = Long.MIN_VALUE;
   int SINK_FORMAT_SUPPORTED_DIRECTLY = 2;
   int SINK_FORMAT_SUPPORTED_WITH_TRANSCODING = 1;
   int SINK_FORMAT_UNSUPPORTED = 0;

   void configure(Format var1, int var2, int[] var3) throws AudioSink.ConfigurationException;

   void disableTunneling();

   void enableTunnelingV21();

   void experimentalFlushWithoutAudioTrackRelease();

   void flush();

   AudioAttributes getAudioAttributes();

   long getCurrentPositionUs(boolean var1);

   int getFormatSupport(Format var1);

   PlaybackParameters getPlaybackParameters();

   boolean getSkipSilenceEnabled();

   boolean handleBuffer(ByteBuffer var1, long var2, int var4) throws AudioSink.InitializationException, AudioSink.WriteException;

   void handleDiscontinuity();

   boolean hasPendingData();

   boolean isEnded();

   void pause();

   void play();

   void playToEndOfStream() throws AudioSink.WriteException;

   void reset();

   void setAudioAttributes(AudioAttributes var1);

   void setAudioSessionId(int var1);

   void setAuxEffectInfo(AuxEffectInfo var1);

   void setListener(AudioSink.Listener var1);

   void setPlaybackParameters(PlaybackParameters var1);

   void setPlayerId(PlayerId var1);

   void setSkipSilenceEnabled(boolean var1);

   void setVolume(float var1);

   boolean supportsFormat(Format var1);

   public static final class ConfigurationException extends Exception {
      public final Format format;

      public ConfigurationException(String var1, Format var2) {
         super(var1);
         this.format = var2;
      }

      public ConfigurationException(Throwable var1, Format var2) {
         super(var1);
         this.format = var2;
      }
   }

   public static final class InitializationException extends Exception {
      public final int audioTrackState;
      public final Format format;
      public final boolean isRecoverable;

      public InitializationException(int var1, int var2, int var3, int var4, Format var5, boolean var6, Exception var7) {
         String var8;
         if (var6) {
            var8 = " (recoverable)";
         } else {
            var8 = "";
         }

         StringBuilder var9 = new StringBuilder(var8.length() + 80);
         var9.append("AudioTrack init failed ");
         var9.append(var1);
         var9.append(" ");
         var9.append("Config(");
         var9.append(var2);
         var9.append(", ");
         var9.append(var3);
         var9.append(", ");
         var9.append(var4);
         var9.append(")");
         var9.append(var8);
         super(var9.toString(), var7);
         this.audioTrackState = var1;
         this.isRecoverable = var6;
         this.format = var5;
      }
   }

   public interface Listener {
      void onAudioSinkError(Exception var1);

      void onOffloadBufferEmptying();

      void onOffloadBufferFull(long var1);

      void onPositionAdvancing(long var1);

      void onPositionDiscontinuity();

      void onSkipSilenceEnabledChanged(boolean var1);

      void onUnderrun(int var1, long var2, long var4);
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface SinkFormatSupport {
   }

   public static final class UnexpectedDiscontinuityException extends Exception {
      public final long actualPresentationTimeUs;
      public final long expectedPresentationTimeUs;

      public UnexpectedDiscontinuityException(long var1, long var3) {
         StringBuilder var5 = new StringBuilder(103);
         var5.append("Unexpected audio track timestamp discontinuity: expected ");
         var5.append(var3);
         var5.append(", got ");
         var5.append(var1);
         super(var5.toString());
         this.actualPresentationTimeUs = var1;
         this.expectedPresentationTimeUs = var3;
      }
   }

   public static final class WriteException extends Exception {
      public final int errorCode;
      public final Format format;
      public final boolean isRecoverable;

      public WriteException(int var1, Format var2, boolean var3) {
         StringBuilder var4 = new StringBuilder(36);
         var4.append("AudioTrack write failed: ");
         var4.append(var1);
         super(var4.toString());
         this.isRecoverable = var3;
         this.errorCode = var1;
         this.format = var2;
      }
   }
}
