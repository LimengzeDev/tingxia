package com.google.android.exoplayer2;

import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.MediaClock;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public interface Renderer extends PlayerMessage.Target {
   int MSG_CUSTOM_BASE = 10000;
   int MSG_SET_AUDIO_ATTRIBUTES = 3;
   int MSG_SET_AUDIO_SESSION_ID = 10;
   int MSG_SET_AUX_EFFECT_INFO = 6;
   int MSG_SET_CAMERA_MOTION_LISTENER = 8;
   int MSG_SET_CHANGE_FRAME_RATE_STRATEGY = 5;
   int MSG_SET_SCALING_MODE = 4;
   int MSG_SET_SKIP_SILENCE_ENABLED = 9;
   int MSG_SET_VIDEO_FRAME_METADATA_LISTENER = 7;
   int MSG_SET_VIDEO_OUTPUT = 1;
   int MSG_SET_VOLUME = 2;
   int MSG_SET_WAKEUP_LISTENER = 11;
   int STATE_DISABLED = 0;
   int STATE_ENABLED = 1;
   int STATE_STARTED = 2;

   void disable();

   void enable(RendererConfiguration var1, Format[] var2, SampleStream var3, long var4, boolean var6, boolean var7, long var8, long var10) throws ExoPlaybackException;

   RendererCapabilities getCapabilities();

   MediaClock getMediaClock();

   String getName();

   long getReadingPositionUs();

   int getState();

   SampleStream getStream();

   int getTrackType();

   boolean hasReadStreamToEnd();

   void init(int var1, PlayerId var2);

   boolean isCurrentStreamFinal();

   boolean isEnded();

   boolean isReady();

   void maybeThrowStreamError() throws IOException;

   void render(long var1, long var3) throws ExoPlaybackException;

   void replaceStream(Format[] var1, SampleStream var2, long var3, long var5) throws ExoPlaybackException;

   void reset();

   void resetPosition(long var1) throws ExoPlaybackException;

   void setCurrentStreamFinal();

   void setPlaybackSpeed(float var1, float var2) throws ExoPlaybackException;

   void start() throws ExoPlaybackException;

   void stop();

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface MessageType {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface State {
   }

   public interface WakeupListener {
      void onSleep(long var1);

      void onWakeup();
   }
}
