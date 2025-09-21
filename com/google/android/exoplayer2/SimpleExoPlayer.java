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
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.source.DefaultMediaSourceFactory;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.ConditionVariable;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.video.VideoFrameMetadataListener;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.android.exoplayer2.video.spherical.CameraMotionListener;
import java.util.List;

@Deprecated
public class SimpleExoPlayer
   extends BasePlayer
   implements ExoPlayer,
   ExoPlayer.AudioComponent,
   ExoPlayer.VideoComponent,
   ExoPlayer.TextComponent,
   ExoPlayer.DeviceComponent {
   private final ConditionVariable constructorFinished;
   private final ExoPlayerImpl player;

   @Deprecated
   protected SimpleExoPlayer(
      Context var1,
      RenderersFactory var2,
      TrackSelector var3,
      MediaSource.Factory var4,
      LoadControl var5,
      BandwidthMeter var6,
      AnalyticsCollector var7,
      boolean var8,
      Clock var9,
      Looper var10
   ) {
      this(new ExoPlayer.Builder(var1, var2, var4, var3, var5, var6, var7).setUseLazyPreparation(var8).setClock(var9).setLooper(var10));
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   SimpleExoPlayer(ExoPlayer.Builder var1) {
      ConditionVariable var2 = new ConditionVariable();
      this.constructorFinished = var2;
      boolean var5 = false /* VF: Semaphore variable */;

      try {
         var5 = true;
         ExoPlayerImpl var3 = new ExoPlayerImpl(var1, this);
         this.player = var3;
         var5 = false;
      } finally {
         if (var5) {
            this.constructorFinished.open();
         }
      }

      var2.open();
   }

   protected SimpleExoPlayer(SimpleExoPlayer.Builder var1) {
      this(var1.wrappedBuilder);
   }

   private void blockUntilConstructorFinished() {
      this.constructorFinished.blockUninterruptible();
   }

   @Override
   public void addAnalyticsListener(AnalyticsListener var1) {
      this.blockUntilConstructorFinished();
      this.player.addAnalyticsListener(var1);
   }

   @Override
   public void addAudioOffloadListener(ExoPlayer.AudioOffloadListener var1) {
      this.blockUntilConstructorFinished();
      this.player.addAudioOffloadListener(var1);
   }

   @Override
   public void addListener(Player.Listener var1) {
      this.blockUntilConstructorFinished();
      this.player.addListener(var1);
   }

   @Override
   public void addMediaItems(int var1, List<MediaItem> var2) {
      this.blockUntilConstructorFinished();
      this.player.addMediaItems(var1, var2);
   }

   @Override
   public void addMediaSource(int var1, MediaSource var2) {
      this.blockUntilConstructorFinished();
      this.player.addMediaSource(var1, var2);
   }

   @Override
   public void addMediaSource(MediaSource var1) {
      this.blockUntilConstructorFinished();
      this.player.addMediaSource(var1);
   }

   @Override
   public void addMediaSources(int var1, List<MediaSource> var2) {
      this.blockUntilConstructorFinished();
      this.player.addMediaSources(var1, var2);
   }

   @Override
   public void addMediaSources(List<MediaSource> var1) {
      this.blockUntilConstructorFinished();
      this.player.addMediaSources(var1);
   }

   @Override
   public void clearAuxEffectInfo() {
      this.blockUntilConstructorFinished();
      this.player.clearAuxEffectInfo();
   }

   @Override
   public void clearCameraMotionListener(CameraMotionListener var1) {
      this.blockUntilConstructorFinished();
      this.player.clearCameraMotionListener(var1);
   }

   @Override
   public void clearVideoFrameMetadataListener(VideoFrameMetadataListener var1) {
      this.blockUntilConstructorFinished();
      this.player.clearVideoFrameMetadataListener(var1);
   }

   @Override
   public void clearVideoSurface() {
      this.blockUntilConstructorFinished();
      this.player.clearVideoSurface();
   }

   @Override
   public void clearVideoSurface(Surface var1) {
      this.blockUntilConstructorFinished();
      this.player.clearVideoSurface(var1);
   }

   @Override
   public void clearVideoSurfaceHolder(SurfaceHolder var1) {
      this.blockUntilConstructorFinished();
      this.player.clearVideoSurfaceHolder(var1);
   }

   @Override
   public void clearVideoSurfaceView(SurfaceView var1) {
      this.blockUntilConstructorFinished();
      this.player.clearVideoSurfaceView(var1);
   }

   @Override
   public void clearVideoTextureView(TextureView var1) {
      this.blockUntilConstructorFinished();
      this.player.clearVideoTextureView(var1);
   }

   @Override
   public PlayerMessage createMessage(PlayerMessage.Target var1) {
      this.blockUntilConstructorFinished();
      return this.player.createMessage(var1);
   }

   @Override
   public void decreaseDeviceVolume() {
      this.blockUntilConstructorFinished();
      this.player.decreaseDeviceVolume();
   }

   @Override
   public boolean experimentalIsSleepingForOffload() {
      this.blockUntilConstructorFinished();
      return this.player.experimentalIsSleepingForOffload();
   }

   @Override
   public void experimentalSetOffloadSchedulingEnabled(boolean var1) {
      this.blockUntilConstructorFinished();
      this.player.experimentalSetOffloadSchedulingEnabled(var1);
   }

   @Override
   public AnalyticsCollector getAnalyticsCollector() {
      this.blockUntilConstructorFinished();
      return this.player.getAnalyticsCollector();
   }

   @Override
   public Looper getApplicationLooper() {
      this.blockUntilConstructorFinished();
      return this.player.getApplicationLooper();
   }

   @Override
   public AudioAttributes getAudioAttributes() {
      this.blockUntilConstructorFinished();
      return this.player.getAudioAttributes();
   }

   @Override
   public ExoPlayer.AudioComponent getAudioComponent() {
      return this;
   }

   @Override
   public DecoderCounters getAudioDecoderCounters() {
      this.blockUntilConstructorFinished();
      return this.player.getAudioDecoderCounters();
   }

   @Override
   public Format getAudioFormat() {
      this.blockUntilConstructorFinished();
      return this.player.getAudioFormat();
   }

   @Override
   public int getAudioSessionId() {
      this.blockUntilConstructorFinished();
      return this.player.getAudioSessionId();
   }

   @Override
   public Player.Commands getAvailableCommands() {
      this.blockUntilConstructorFinished();
      return this.player.getAvailableCommands();
   }

   @Override
   public long getBufferedPosition() {
      this.blockUntilConstructorFinished();
      return this.player.getBufferedPosition();
   }

   @Override
   public Clock getClock() {
      this.blockUntilConstructorFinished();
      return this.player.getClock();
   }

   @Override
   public long getContentBufferedPosition() {
      this.blockUntilConstructorFinished();
      return this.player.getContentBufferedPosition();
   }

   @Override
   public long getContentPosition() {
      this.blockUntilConstructorFinished();
      return this.player.getContentPosition();
   }

   @Override
   public int getCurrentAdGroupIndex() {
      this.blockUntilConstructorFinished();
      return this.player.getCurrentAdGroupIndex();
   }

   @Override
   public int getCurrentAdIndexInAdGroup() {
      this.blockUntilConstructorFinished();
      return this.player.getCurrentAdIndexInAdGroup();
   }

   @Override
   public List<Cue> getCurrentCues() {
      this.blockUntilConstructorFinished();
      return this.player.getCurrentCues();
   }

   @Override
   public int getCurrentMediaItemIndex() {
      this.blockUntilConstructorFinished();
      return this.player.getCurrentMediaItemIndex();
   }

   @Override
   public int getCurrentPeriodIndex() {
      this.blockUntilConstructorFinished();
      return this.player.getCurrentPeriodIndex();
   }

   @Override
   public long getCurrentPosition() {
      this.blockUntilConstructorFinished();
      return this.player.getCurrentPosition();
   }

   @Override
   public Timeline getCurrentTimeline() {
      this.blockUntilConstructorFinished();
      return this.player.getCurrentTimeline();
   }

   @Override
   public TrackGroupArray getCurrentTrackGroups() {
      this.blockUntilConstructorFinished();
      return this.player.getCurrentTrackGroups();
   }

   @Override
   public TrackSelectionArray getCurrentTrackSelections() {
      this.blockUntilConstructorFinished();
      return this.player.getCurrentTrackSelections();
   }

   @Override
   public TracksInfo getCurrentTracksInfo() {
      this.blockUntilConstructorFinished();
      return this.player.getCurrentTracksInfo();
   }

   @Override
   public ExoPlayer.DeviceComponent getDeviceComponent() {
      return this;
   }

   @Override
   public DeviceInfo getDeviceInfo() {
      this.blockUntilConstructorFinished();
      return this.player.getDeviceInfo();
   }

   @Override
   public int getDeviceVolume() {
      this.blockUntilConstructorFinished();
      return this.player.getDeviceVolume();
   }

   @Override
   public long getDuration() {
      this.blockUntilConstructorFinished();
      return this.player.getDuration();
   }

   @Override
   public long getMaxSeekToPreviousPosition() {
      this.blockUntilConstructorFinished();
      return this.player.getMaxSeekToPreviousPosition();
   }

   @Override
   public MediaMetadata getMediaMetadata() {
      this.blockUntilConstructorFinished();
      return this.player.getMediaMetadata();
   }

   @Override
   public boolean getPauseAtEndOfMediaItems() {
      this.blockUntilConstructorFinished();
      return this.player.getPauseAtEndOfMediaItems();
   }

   @Override
   public boolean getPlayWhenReady() {
      this.blockUntilConstructorFinished();
      return this.player.getPlayWhenReady();
   }

   @Override
   public Looper getPlaybackLooper() {
      this.blockUntilConstructorFinished();
      return this.player.getPlaybackLooper();
   }

   @Override
   public PlaybackParameters getPlaybackParameters() {
      this.blockUntilConstructorFinished();
      return this.player.getPlaybackParameters();
   }

   @Override
   public int getPlaybackState() {
      this.blockUntilConstructorFinished();
      return this.player.getPlaybackState();
   }

   @Override
   public int getPlaybackSuppressionReason() {
      this.blockUntilConstructorFinished();
      return this.player.getPlaybackSuppressionReason();
   }

   @Override
   public ExoPlaybackException getPlayerError() {
      this.blockUntilConstructorFinished();
      return this.player.getPlayerError();
   }

   @Override
   public MediaMetadata getPlaylistMetadata() {
      this.blockUntilConstructorFinished();
      return this.player.getPlaylistMetadata();
   }

   @Override
   public Renderer getRenderer(int var1) {
      this.blockUntilConstructorFinished();
      return this.player.getRenderer(var1);
   }

   @Override
   public int getRendererCount() {
      this.blockUntilConstructorFinished();
      return this.player.getRendererCount();
   }

   @Override
   public int getRendererType(int var1) {
      this.blockUntilConstructorFinished();
      return this.player.getRendererType(var1);
   }

   @Override
   public int getRepeatMode() {
      this.blockUntilConstructorFinished();
      return this.player.getRepeatMode();
   }

   @Override
   public long getSeekBackIncrement() {
      this.blockUntilConstructorFinished();
      return this.player.getSeekBackIncrement();
   }

   @Override
   public long getSeekForwardIncrement() {
      this.blockUntilConstructorFinished();
      return this.player.getSeekForwardIncrement();
   }

   @Override
   public SeekParameters getSeekParameters() {
      this.blockUntilConstructorFinished();
      return this.player.getSeekParameters();
   }

   @Override
   public boolean getShuffleModeEnabled() {
      this.blockUntilConstructorFinished();
      return this.player.getShuffleModeEnabled();
   }

   @Override
   public boolean getSkipSilenceEnabled() {
      this.blockUntilConstructorFinished();
      return this.player.getSkipSilenceEnabled();
   }

   @Override
   public ExoPlayer.TextComponent getTextComponent() {
      return this;
   }

   @Override
   public long getTotalBufferedDuration() {
      this.blockUntilConstructorFinished();
      return this.player.getTotalBufferedDuration();
   }

   @Override
   public TrackSelectionParameters getTrackSelectionParameters() {
      this.blockUntilConstructorFinished();
      return this.player.getTrackSelectionParameters();
   }

   @Override
   public TrackSelector getTrackSelector() {
      this.blockUntilConstructorFinished();
      return this.player.getTrackSelector();
   }

   @Override
   public int getVideoChangeFrameRateStrategy() {
      this.blockUntilConstructorFinished();
      return this.player.getVideoChangeFrameRateStrategy();
   }

   @Override
   public ExoPlayer.VideoComponent getVideoComponent() {
      return this;
   }

   @Override
   public DecoderCounters getVideoDecoderCounters() {
      this.blockUntilConstructorFinished();
      return this.player.getVideoDecoderCounters();
   }

   @Override
   public Format getVideoFormat() {
      this.blockUntilConstructorFinished();
      return this.player.getVideoFormat();
   }

   @Override
   public int getVideoScalingMode() {
      this.blockUntilConstructorFinished();
      return this.player.getVideoScalingMode();
   }

   @Override
   public VideoSize getVideoSize() {
      this.blockUntilConstructorFinished();
      return this.player.getVideoSize();
   }

   @Override
   public float getVolume() {
      this.blockUntilConstructorFinished();
      return this.player.getVolume();
   }

   @Override
   public void increaseDeviceVolume() {
      this.blockUntilConstructorFinished();
      this.player.increaseDeviceVolume();
   }

   @Override
   public boolean isDeviceMuted() {
      this.blockUntilConstructorFinished();
      return this.player.isDeviceMuted();
   }

   @Override
   public boolean isLoading() {
      this.blockUntilConstructorFinished();
      return this.player.isLoading();
   }

   @Override
   public boolean isPlayingAd() {
      this.blockUntilConstructorFinished();
      return this.player.isPlayingAd();
   }

   @Override
   public void moveMediaItems(int var1, int var2, int var3) {
      this.blockUntilConstructorFinished();
      this.player.moveMediaItems(var1, var2, var3);
   }

   @Override
   public void prepare() {
      this.blockUntilConstructorFinished();
      this.player.prepare();
   }

   @Deprecated
   @Override
   public void prepare(MediaSource var1) {
      this.blockUntilConstructorFinished();
      this.player.prepare(var1);
   }

   @Deprecated
   @Override
   public void prepare(MediaSource var1, boolean var2, boolean var3) {
      this.blockUntilConstructorFinished();
      this.player.prepare(var1, var2, var3);
   }

   @Override
   public void release() {
      this.blockUntilConstructorFinished();
      this.player.release();
   }

   @Override
   public void removeAnalyticsListener(AnalyticsListener var1) {
      this.blockUntilConstructorFinished();
      this.player.removeAnalyticsListener(var1);
   }

   @Override
   public void removeAudioOffloadListener(ExoPlayer.AudioOffloadListener var1) {
      this.blockUntilConstructorFinished();
      this.player.removeAudioOffloadListener(var1);
   }

   @Override
   public void removeListener(Player.Listener var1) {
      this.blockUntilConstructorFinished();
      this.player.removeListener(var1);
   }

   @Override
   public void removeMediaItems(int var1, int var2) {
      this.blockUntilConstructorFinished();
      this.player.removeMediaItems(var1, var2);
   }

   @Deprecated
   @Override
   public void retry() {
      this.blockUntilConstructorFinished();
      this.player.retry();
   }

   @Override
   public void seekTo(int var1, long var2) {
      this.blockUntilConstructorFinished();
      this.player.seekTo(var1, var2);
   }

   @Override
   public void setAudioAttributes(AudioAttributes var1, boolean var2) {
      this.blockUntilConstructorFinished();
      this.player.setAudioAttributes(var1, var2);
   }

   @Override
   public void setAudioSessionId(int var1) {
      this.blockUntilConstructorFinished();
      this.player.setAudioSessionId(var1);
   }

   @Override
   public void setAuxEffectInfo(AuxEffectInfo var1) {
      this.blockUntilConstructorFinished();
      this.player.setAuxEffectInfo(var1);
   }

   @Override
   public void setCameraMotionListener(CameraMotionListener var1) {
      this.blockUntilConstructorFinished();
      this.player.setCameraMotionListener(var1);
   }

   @Override
   public void setDeviceMuted(boolean var1) {
      this.blockUntilConstructorFinished();
      this.player.setDeviceMuted(var1);
   }

   @Override
   public void setDeviceVolume(int var1) {
      this.blockUntilConstructorFinished();
      this.player.setDeviceVolume(var1);
   }

   @Override
   public void setForegroundMode(boolean var1) {
      this.blockUntilConstructorFinished();
      this.player.setForegroundMode(var1);
   }

   @Override
   public void setHandleAudioBecomingNoisy(boolean var1) {
      this.blockUntilConstructorFinished();
      this.player.setHandleAudioBecomingNoisy(var1);
   }

   @Deprecated
   @Override
   public void setHandleWakeLock(boolean var1) {
      this.blockUntilConstructorFinished();
      this.player.setHandleWakeLock(var1);
   }

   @Override
   public void setMediaItems(List<MediaItem> var1, int var2, long var3) {
      this.blockUntilConstructorFinished();
      this.player.setMediaItems(var1, var2, var3);
   }

   @Override
   public void setMediaItems(List<MediaItem> var1, boolean var2) {
      this.blockUntilConstructorFinished();
      this.player.setMediaItems(var1, var2);
   }

   @Override
   public void setMediaSource(MediaSource var1) {
      this.blockUntilConstructorFinished();
      this.player.setMediaSource(var1);
   }

   @Override
   public void setMediaSource(MediaSource var1, long var2) {
      this.blockUntilConstructorFinished();
      this.player.setMediaSource(var1, var2);
   }

   @Override
   public void setMediaSource(MediaSource var1, boolean var2) {
      this.blockUntilConstructorFinished();
      this.player.setMediaSource(var1, var2);
   }

   @Override
   public void setMediaSources(List<MediaSource> var1) {
      this.blockUntilConstructorFinished();
      this.player.setMediaSources(var1);
   }

   @Override
   public void setMediaSources(List<MediaSource> var1, int var2, long var3) {
      this.blockUntilConstructorFinished();
      this.player.setMediaSources(var1, var2, var3);
   }

   @Override
   public void setMediaSources(List<MediaSource> var1, boolean var2) {
      this.blockUntilConstructorFinished();
      this.player.setMediaSources(var1, var2);
   }

   @Override
   public void setPauseAtEndOfMediaItems(boolean var1) {
      this.blockUntilConstructorFinished();
      this.player.setPauseAtEndOfMediaItems(var1);
   }

   @Override
   public void setPlayWhenReady(boolean var1) {
      this.blockUntilConstructorFinished();
      this.player.setPlayWhenReady(var1);
   }

   @Override
   public void setPlaybackParameters(PlaybackParameters var1) {
      this.blockUntilConstructorFinished();
      this.player.setPlaybackParameters(var1);
   }

   @Override
   public void setPlaylistMetadata(MediaMetadata var1) {
      this.blockUntilConstructorFinished();
      this.player.setPlaylistMetadata(var1);
   }

   @Override
   public void setPriorityTaskManager(PriorityTaskManager var1) {
      this.blockUntilConstructorFinished();
      this.player.setPriorityTaskManager(var1);
   }

   @Override
   public void setRepeatMode(int var1) {
      this.blockUntilConstructorFinished();
      this.player.setRepeatMode(var1);
   }

   @Override
   public void setSeekParameters(SeekParameters var1) {
      this.blockUntilConstructorFinished();
      this.player.setSeekParameters(var1);
   }

   @Override
   public void setShuffleModeEnabled(boolean var1) {
      this.blockUntilConstructorFinished();
      this.player.setShuffleModeEnabled(var1);
   }

   @Override
   public void setShuffleOrder(ShuffleOrder var1) {
      this.blockUntilConstructorFinished();
      this.player.setShuffleOrder(var1);
   }

   @Override
   public void setSkipSilenceEnabled(boolean var1) {
      this.blockUntilConstructorFinished();
      this.player.setSkipSilenceEnabled(var1);
   }

   void setThrowsWhenUsingWrongThread(boolean var1) {
      this.blockUntilConstructorFinished();
      this.player.setThrowsWhenUsingWrongThread(var1);
   }

   @Override
   public void setTrackSelectionParameters(TrackSelectionParameters var1) {
      this.blockUntilConstructorFinished();
      this.player.setTrackSelectionParameters(var1);
   }

   @Override
   public void setVideoChangeFrameRateStrategy(int var1) {
      this.blockUntilConstructorFinished();
      this.player.setVideoChangeFrameRateStrategy(var1);
   }

   @Override
   public void setVideoFrameMetadataListener(VideoFrameMetadataListener var1) {
      this.blockUntilConstructorFinished();
      this.player.setVideoFrameMetadataListener(var1);
   }

   @Override
   public void setVideoScalingMode(int var1) {
      this.blockUntilConstructorFinished();
      this.player.setVideoScalingMode(var1);
   }

   @Override
   public void setVideoSurface(Surface var1) {
      this.blockUntilConstructorFinished();
      this.player.setVideoSurface(var1);
   }

   @Override
   public void setVideoSurfaceHolder(SurfaceHolder var1) {
      this.blockUntilConstructorFinished();
      this.player.setVideoSurfaceHolder(var1);
   }

   @Override
   public void setVideoSurfaceView(SurfaceView var1) {
      this.blockUntilConstructorFinished();
      this.player.setVideoSurfaceView(var1);
   }

   @Override
   public void setVideoTextureView(TextureView var1) {
      this.blockUntilConstructorFinished();
      this.player.setVideoTextureView(var1);
   }

   @Override
   public void setVolume(float var1) {
      this.blockUntilConstructorFinished();
      this.player.setVolume(var1);
   }

   @Override
   public void setWakeMode(int var1) {
      this.blockUntilConstructorFinished();
      this.player.setWakeMode(var1);
   }

   @Override
   public void stop() {
      this.blockUntilConstructorFinished();
      this.player.stop();
   }

   @Deprecated
   @Override
   public void stop(boolean var1) {
      this.blockUntilConstructorFinished();
      this.player.stop(var1);
   }

   @Deprecated
   public static final class Builder {
      private final ExoPlayer.Builder wrappedBuilder;

      @Deprecated
      public Builder(Context var1) {
         this.wrappedBuilder = new ExoPlayer.Builder(var1);
      }

      @Deprecated
      public Builder(Context var1, RenderersFactory var2) {
         this.wrappedBuilder = new ExoPlayer.Builder(var1, var2);
      }

      @Deprecated
      public Builder(Context var1, RenderersFactory var2, ExtractorsFactory var3) {
         this.wrappedBuilder = new ExoPlayer.Builder(var1, var2, new DefaultMediaSourceFactory(var1, var3));
      }

      @Deprecated
      public Builder(
         Context var1, RenderersFactory var2, TrackSelector var3, MediaSource.Factory var4, LoadControl var5, BandwidthMeter var6, AnalyticsCollector var7
      ) {
         this.wrappedBuilder = new ExoPlayer.Builder(var1, var2, var4, var3, var5, var6, var7);
      }

      @Deprecated
      public Builder(Context var1, ExtractorsFactory var2) {
         this.wrappedBuilder = new ExoPlayer.Builder(var1, new DefaultMediaSourceFactory(var1, var2));
      }

      @Deprecated
      public SimpleExoPlayer build() {
         return this.wrappedBuilder.buildSimpleExoPlayer();
      }

      @Deprecated
      public SimpleExoPlayer.Builder experimentalSetForegroundModeTimeoutMs(long var1) {
         this.wrappedBuilder.experimentalSetForegroundModeTimeoutMs(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setAnalyticsCollector(AnalyticsCollector var1) {
         this.wrappedBuilder.setAnalyticsCollector(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setAudioAttributes(AudioAttributes var1, boolean var2) {
         this.wrappedBuilder.setAudioAttributes(var1, var2);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setBandwidthMeter(BandwidthMeter var1) {
         this.wrappedBuilder.setBandwidthMeter(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setClock(Clock var1) {
         this.wrappedBuilder.setClock(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setDetachSurfaceTimeoutMs(long var1) {
         this.wrappedBuilder.setDetachSurfaceTimeoutMs(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setHandleAudioBecomingNoisy(boolean var1) {
         this.wrappedBuilder.setHandleAudioBecomingNoisy(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setLivePlaybackSpeedControl(LivePlaybackSpeedControl var1) {
         this.wrappedBuilder.setLivePlaybackSpeedControl(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setLoadControl(LoadControl var1) {
         this.wrappedBuilder.setLoadControl(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setLooper(Looper var1) {
         this.wrappedBuilder.setLooper(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setMediaSourceFactory(MediaSource.Factory var1) {
         this.wrappedBuilder.setMediaSourceFactory(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setPauseAtEndOfMediaItems(boolean var1) {
         this.wrappedBuilder.setPauseAtEndOfMediaItems(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setPriorityTaskManager(PriorityTaskManager var1) {
         this.wrappedBuilder.setPriorityTaskManager(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setReleaseTimeoutMs(long var1) {
         this.wrappedBuilder.setReleaseTimeoutMs(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setSeekBackIncrementMs(long var1) {
         this.wrappedBuilder.setSeekBackIncrementMs(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setSeekForwardIncrementMs(long var1) {
         this.wrappedBuilder.setSeekForwardIncrementMs(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setSeekParameters(SeekParameters var1) {
         this.wrappedBuilder.setSeekParameters(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setSkipSilenceEnabled(boolean var1) {
         this.wrappedBuilder.setSkipSilenceEnabled(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setTrackSelector(TrackSelector var1) {
         this.wrappedBuilder.setTrackSelector(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setUseLazyPreparation(boolean var1) {
         this.wrappedBuilder.setUseLazyPreparation(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setVideoChangeFrameRateStrategy(int var1) {
         this.wrappedBuilder.setVideoChangeFrameRateStrategy(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setVideoScalingMode(int var1) {
         this.wrappedBuilder.setVideoScalingMode(var1);
         return this;
      }

      @Deprecated
      public SimpleExoPlayer.Builder setWakeMode(int var1) {
         this.wrappedBuilder.setWakeMode(var1);
         return this;
      }
   }
}
