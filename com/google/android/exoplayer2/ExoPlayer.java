package com.google.android.exoplayer2;

import android.content.Context;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.audio.AuxEffectInfo;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoFrameMetadataListener;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.android.exoplayer2.video.spherical.CameraMotionListener;
import com.google.common.base.Function;
import com.google.common.base.Supplier;
import java.util.List;

public interface ExoPlayer extends Player {
   long DEFAULT_DETACH_SURFACE_TIMEOUT_MS = 2000L;
   long DEFAULT_RELEASE_TIMEOUT_MS = 500L;

   void addAnalyticsListener(AnalyticsListener var1);

   void addAudioOffloadListener(ExoPlayer.AudioOffloadListener var1);

   void addMediaSource(int var1, MediaSource var2);

   void addMediaSource(MediaSource var1);

   void addMediaSources(int var1, List<MediaSource> var2);

   void addMediaSources(List<MediaSource> var1);

   void clearAuxEffectInfo();

   void clearCameraMotionListener(CameraMotionListener var1);

   void clearVideoFrameMetadataListener(VideoFrameMetadataListener var1);

   PlayerMessage createMessage(PlayerMessage.Target var1);

   boolean experimentalIsSleepingForOffload();

   void experimentalSetOffloadSchedulingEnabled(boolean var1);

   AnalyticsCollector getAnalyticsCollector();

   @Deprecated
   ExoPlayer.AudioComponent getAudioComponent();

   DecoderCounters getAudioDecoderCounters();

   Format getAudioFormat();

   int getAudioSessionId();

   Clock getClock();

   @Deprecated
   ExoPlayer.DeviceComponent getDeviceComponent();

   boolean getPauseAtEndOfMediaItems();

   Looper getPlaybackLooper();

   ExoPlaybackException getPlayerError();

   Renderer getRenderer(int var1);

   int getRendererCount();

   int getRendererType(int var1);

   SeekParameters getSeekParameters();

   boolean getSkipSilenceEnabled();

   @Deprecated
   ExoPlayer.TextComponent getTextComponent();

   TrackSelector getTrackSelector();

   int getVideoChangeFrameRateStrategy();

   @Deprecated
   ExoPlayer.VideoComponent getVideoComponent();

   DecoderCounters getVideoDecoderCounters();

   Format getVideoFormat();

   int getVideoScalingMode();

   @Deprecated
   void prepare(MediaSource var1);

   @Deprecated
   void prepare(MediaSource var1, boolean var2, boolean var3);

   void removeAnalyticsListener(AnalyticsListener var1);

   void removeAudioOffloadListener(ExoPlayer.AudioOffloadListener var1);

   @Deprecated
   void retry();

   void setAudioAttributes(AudioAttributes var1, boolean var2);

   void setAudioSessionId(int var1);

   void setAuxEffectInfo(AuxEffectInfo var1);

   void setCameraMotionListener(CameraMotionListener var1);

   void setForegroundMode(boolean var1);

   void setHandleAudioBecomingNoisy(boolean var1);

   @Deprecated
   void setHandleWakeLock(boolean var1);

   void setMediaSource(MediaSource var1);

   void setMediaSource(MediaSource var1, long var2);

   void setMediaSource(MediaSource var1, boolean var2);

   void setMediaSources(List<MediaSource> var1);

   void setMediaSources(List<MediaSource> var1, int var2, long var3);

   void setMediaSources(List<MediaSource> var1, boolean var2);

   void setPauseAtEndOfMediaItems(boolean var1);

   void setPriorityTaskManager(PriorityTaskManager var1);

   void setSeekParameters(SeekParameters var1);

   void setShuffleOrder(ShuffleOrder var1);

   void setSkipSilenceEnabled(boolean var1);

   void setVideoChangeFrameRateStrategy(int var1);

   void setVideoFrameMetadataListener(VideoFrameMetadataListener var1);

   void setVideoScalingMode(int var1);

   void setWakeMode(int var1);

   @Deprecated
   public interface AudioComponent {
      @Deprecated
      void clearAuxEffectInfo();

      @Deprecated
      AudioAttributes getAudioAttributes();

      @Deprecated
      int getAudioSessionId();

      @Deprecated
      boolean getSkipSilenceEnabled();

      @Deprecated
      float getVolume();

      @Deprecated
      void setAudioAttributes(AudioAttributes var1, boolean var2);

      @Deprecated
      void setAudioSessionId(int var1);

      @Deprecated
      void setAuxEffectInfo(AuxEffectInfo var1);

      @Deprecated
      void setSkipSilenceEnabled(boolean var1);

      @Deprecated
      void setVolume(float var1);
   }

   public interface AudioOffloadListener {
      void onExperimentalOffloadSchedulingEnabledChanged(boolean var1);

      void onExperimentalSleepingForOffloadChanged(boolean var1);
   }

   public static final class Builder {
      Function<Clock, AnalyticsCollector> analyticsCollectorFunction;
      AudioAttributes audioAttributes;
      Supplier<BandwidthMeter> bandwidthMeterSupplier;
      boolean buildCalled;
      Clock clock;
      final Context context;
      long detachSurfaceTimeoutMs;
      long foregroundModeTimeoutMs;
      boolean handleAudioBecomingNoisy;
      boolean handleAudioFocus;
      LivePlaybackSpeedControl livePlaybackSpeedControl;
      Supplier<LoadControl> loadControlSupplier;
      Looper looper;
      Supplier<MediaSource.Factory> mediaSourceFactorySupplier;
      boolean pauseAtEndOfMediaItems;
      PriorityTaskManager priorityTaskManager;
      long releaseTimeoutMs;
      Supplier<RenderersFactory> renderersFactorySupplier;
      long seekBackIncrementMs;
      long seekForwardIncrementMs;
      SeekParameters seekParameters;
      boolean skipSilenceEnabled;
      Supplier<TrackSelector> trackSelectorSupplier;
      boolean useLazyPreparation;
      int videoChangeFrameRateStrategy;
      int videoScalingMode;
      int wakeMode;

      public Builder(Context var1) {
         this(var1, new ExoPlayer$Builder$$ExternalSyntheticLambda17(var1), new ExoPlayer$Builder$$ExternalSyntheticLambda18(var1));
      }

      public Builder(Context var1, RenderersFactory var2) {
         this(var1, new ExoPlayer$Builder$$ExternalSyntheticLambda2(var2), new ExoPlayer$Builder$$ExternalSyntheticLambda21(var1));
      }

      public Builder(Context var1, RenderersFactory var2, MediaSource.Factory var3) {
         this(var1, new ExoPlayer$Builder$$ExternalSyntheticLambda3(var2), new ExoPlayer$Builder$$ExternalSyntheticLambda7(var3));
      }

      public Builder(
         Context var1, RenderersFactory var2, MediaSource.Factory var3, TrackSelector var4, LoadControl var5, BandwidthMeter var6, AnalyticsCollector var7
      ) {
         this(
            var1,
            new ExoPlayer$Builder$$ExternalSyntheticLambda4(var2),
            new ExoPlayer$Builder$$ExternalSyntheticLambda8(var3),
            new ExoPlayer$Builder$$ExternalSyntheticLambda10(var4),
            new ExoPlayer$Builder$$ExternalSyntheticLambda23(var5),
            new ExoPlayer$Builder$$ExternalSyntheticLambda13(var6),
            new ExoPlayer$Builder$$ExternalSyntheticLambda0(var7)
         );
      }

      public Builder(Context var1, MediaSource.Factory var2) {
         this(var1, new ExoPlayer$Builder$$ExternalSyntheticLambda22(var1), new ExoPlayer$Builder$$ExternalSyntheticLambda6(var2));
      }

      private Builder(Context var1, Supplier<RenderersFactory> var2, Supplier<MediaSource.Factory> var3) {
         this(
            var1,
            var2,
            var3,
            new ExoPlayer$Builder$$ExternalSyntheticLambda19(var1),
            ExoPlayer$Builder$$ExternalSyntheticLambda15.INSTANCE,
            new ExoPlayer$Builder$$ExternalSyntheticLambda20(var1),
            ExoPlayer$Builder$$ExternalSyntheticLambda16.INSTANCE
         );
      }

      private Builder(
         Context var1,
         Supplier<RenderersFactory> var2,
         Supplier<MediaSource.Factory> var3,
         Supplier<TrackSelector> var4,
         Supplier<LoadControl> var5,
         Supplier<BandwidthMeter> var6,
         Function<Clock, AnalyticsCollector> var7
      ) {
         this.context = var1;
         this.renderersFactorySupplier = var2;
         this.mediaSourceFactorySupplier = var3;
         this.trackSelectorSupplier = var4;
         this.loadControlSupplier = var5;
         this.bandwidthMeterSupplier = var6;
         this.analyticsCollectorFunction = var7;
         this.looper = Util.getCurrentOrMainLooper();
         this.audioAttributes = AudioAttributes.DEFAULT;
         this.wakeMode = 0;
         this.videoScalingMode = 1;
         this.videoChangeFrameRateStrategy = 0;
         this.useLazyPreparation = true;
         this.seekParameters = SeekParameters.DEFAULT;
         this.seekBackIncrementMs = 5000L;
         this.seekForwardIncrementMs = 15000L;
         this.livePlaybackSpeedControl = new DefaultLivePlaybackSpeedControl.Builder().build();
         this.clock = Clock.DEFAULT;
         this.releaseTimeoutMs = 500L;
         this.detachSurfaceTimeoutMs = 2000L;
      }

      public ExoPlayer build() {
         Assertions.checkState(this.buildCalled ^ true);
         this.buildCalled = true;
         return new ExoPlayerImpl(this, null);
      }

      SimpleExoPlayer buildSimpleExoPlayer() {
         Assertions.checkState(this.buildCalled ^ true);
         this.buildCalled = true;
         return new SimpleExoPlayer(this);
      }

      public ExoPlayer.Builder experimentalSetForegroundModeTimeoutMs(long var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.foregroundModeTimeoutMs = var1;
         return this;
      }

      public ExoPlayer.Builder setAnalyticsCollector(AnalyticsCollector var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.analyticsCollectorFunction = new ExoPlayer$Builder$$ExternalSyntheticLambda11(var1);
         return this;
      }

      public ExoPlayer.Builder setAudioAttributes(AudioAttributes var1, boolean var2) {
         Assertions.checkState(this.buildCalled ^ true);
         this.audioAttributes = var1;
         this.handleAudioFocus = var2;
         return this;
      }

      public ExoPlayer.Builder setBandwidthMeter(BandwidthMeter var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.bandwidthMeterSupplier = new ExoPlayer$Builder$$ExternalSyntheticLambda14(var1);
         return this;
      }

      public ExoPlayer.Builder setClock(Clock var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.clock = var1;
         return this;
      }

      public ExoPlayer.Builder setDetachSurfaceTimeoutMs(long var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.detachSurfaceTimeoutMs = var1;
         return this;
      }

      public ExoPlayer.Builder setHandleAudioBecomingNoisy(boolean var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.handleAudioBecomingNoisy = var1;
         return this;
      }

      public ExoPlayer.Builder setLivePlaybackSpeedControl(LivePlaybackSpeedControl var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.livePlaybackSpeedControl = var1;
         return this;
      }

      public ExoPlayer.Builder setLoadControl(LoadControl var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.loadControlSupplier = new ExoPlayer$Builder$$ExternalSyntheticLambda1(var1);
         return this;
      }

      public ExoPlayer.Builder setLooper(Looper var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.looper = var1;
         return this;
      }

      public ExoPlayer.Builder setMediaSourceFactory(MediaSource.Factory var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.mediaSourceFactorySupplier = new ExoPlayer$Builder$$ExternalSyntheticLambda9(var1);
         return this;
      }

      public ExoPlayer.Builder setPauseAtEndOfMediaItems(boolean var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.pauseAtEndOfMediaItems = var1;
         return this;
      }

      public ExoPlayer.Builder setPriorityTaskManager(PriorityTaskManager var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.priorityTaskManager = var1;
         return this;
      }

      public ExoPlayer.Builder setReleaseTimeoutMs(long var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.releaseTimeoutMs = var1;
         return this;
      }

      public ExoPlayer.Builder setRenderersFactory(RenderersFactory var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.renderersFactorySupplier = new ExoPlayer$Builder$$ExternalSyntheticLambda5(var1);
         return this;
      }

      public ExoPlayer.Builder setSeekBackIncrementMs(long var1) {
         boolean var3;
         if (var1 > 0L) {
            var3 = true;
         } else {
            var3 = false;
         }

         Assertions.checkArgument(var3);
         Assertions.checkState(true ^ this.buildCalled);
         this.seekBackIncrementMs = var1;
         return this;
      }

      public ExoPlayer.Builder setSeekForwardIncrementMs(long var1) {
         boolean var3;
         if (var1 > 0L) {
            var3 = true;
         } else {
            var3 = false;
         }

         Assertions.checkArgument(var3);
         Assertions.checkState(true ^ this.buildCalled);
         this.seekForwardIncrementMs = var1;
         return this;
      }

      public ExoPlayer.Builder setSeekParameters(SeekParameters var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.seekParameters = var1;
         return this;
      }

      public ExoPlayer.Builder setSkipSilenceEnabled(boolean var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.skipSilenceEnabled = var1;
         return this;
      }

      public ExoPlayer.Builder setTrackSelector(TrackSelector var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.trackSelectorSupplier = new ExoPlayer$Builder$$ExternalSyntheticLambda12(var1);
         return this;
      }

      public ExoPlayer.Builder setUseLazyPreparation(boolean var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.useLazyPreparation = var1;
         return this;
      }

      public ExoPlayer.Builder setVideoChangeFrameRateStrategy(int var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.videoChangeFrameRateStrategy = var1;
         return this;
      }

      public ExoPlayer.Builder setVideoScalingMode(int var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.videoScalingMode = var1;
         return this;
      }

      public ExoPlayer.Builder setWakeMode(int var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.wakeMode = var1;
         return this;
      }
   }

   @Deprecated
   public interface DeviceComponent {
      @Deprecated
      void decreaseDeviceVolume();

      @Deprecated
      DeviceInfo getDeviceInfo();

      @Deprecated
      int getDeviceVolume();

      @Deprecated
      void increaseDeviceVolume();

      @Deprecated
      boolean isDeviceMuted();

      @Deprecated
      void setDeviceMuted(boolean var1);

      @Deprecated
      void setDeviceVolume(int var1);
   }

   @Deprecated
   public interface TextComponent {
      @Deprecated
      List<Cue> getCurrentCues();
   }

   @Deprecated
   public interface VideoComponent {
      @Deprecated
      void clearCameraMotionListener(CameraMotionListener var1);

      @Deprecated
      void clearVideoFrameMetadataListener(VideoFrameMetadataListener var1);

      @Deprecated
      void clearVideoSurface();

      @Deprecated
      void clearVideoSurface(Surface var1);

      @Deprecated
      void clearVideoSurfaceHolder(SurfaceHolder var1);

      @Deprecated
      void clearVideoSurfaceView(SurfaceView var1);

      @Deprecated
      void clearVideoTextureView(TextureView var1);

      @Deprecated
      int getVideoChangeFrameRateStrategy();

      @Deprecated
      int getVideoScalingMode();

      @Deprecated
      VideoSize getVideoSize();

      @Deprecated
      void setCameraMotionListener(CameraMotionListener var1);

      @Deprecated
      void setVideoChangeFrameRateStrategy(int var1);

      @Deprecated
      void setVideoFrameMetadataListener(VideoFrameMetadataListener var1);

      @Deprecated
      void setVideoScalingMode(int var1);

      @Deprecated
      void setVideoSurface(Surface var1);

      @Deprecated
      void setVideoSurfaceHolder(SurfaceHolder var1);

      @Deprecated
      void setVideoSurfaceView(SurfaceView var1);

      @Deprecated
      void setVideoTextureView(TextureView var1);
   }
}
