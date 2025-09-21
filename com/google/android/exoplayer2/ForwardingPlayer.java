package com.google.android.exoplayer2;

import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.video.VideoSize;
import java.util.List;

public class ForwardingPlayer implements Player {
   private final Player player;

   public ForwardingPlayer(Player var1) {
      this.player = var1;
   }

   @Override
   public void addListener(Player.Listener var1) {
      this.player.addListener(new ForwardingPlayer.ForwardingListener(this, var1));
   }

   @Override
   public void addMediaItem(int var1, MediaItem var2) {
      this.player.addMediaItem(var1, var2);
   }

   @Override
   public void addMediaItem(MediaItem var1) {
      this.player.addMediaItem(var1);
   }

   @Override
   public void addMediaItems(int var1, List<MediaItem> var2) {
      this.player.addMediaItems(var1, var2);
   }

   @Override
   public void addMediaItems(List<MediaItem> var1) {
      this.player.addMediaItems(var1);
   }

   @Override
   public boolean canAdvertiseSession() {
      return this.player.canAdvertiseSession();
   }

   @Override
   public void clearMediaItems() {
      this.player.clearMediaItems();
   }

   @Override
   public void clearVideoSurface() {
      this.player.clearVideoSurface();
   }

   @Override
   public void clearVideoSurface(Surface var1) {
      this.player.clearVideoSurface(var1);
   }

   @Override
   public void clearVideoSurfaceHolder(SurfaceHolder var1) {
      this.player.clearVideoSurfaceHolder(var1);
   }

   @Override
   public void clearVideoSurfaceView(SurfaceView var1) {
      this.player.clearVideoSurfaceView(var1);
   }

   @Override
   public void clearVideoTextureView(TextureView var1) {
      this.player.clearVideoTextureView(var1);
   }

   @Override
   public void decreaseDeviceVolume() {
      this.player.decreaseDeviceVolume();
   }

   @Override
   public Looper getApplicationLooper() {
      return this.player.getApplicationLooper();
   }

   @Override
   public AudioAttributes getAudioAttributes() {
      return this.player.getAudioAttributes();
   }

   @Override
   public Player.Commands getAvailableCommands() {
      return this.player.getAvailableCommands();
   }

   @Override
   public int getBufferedPercentage() {
      return this.player.getBufferedPercentage();
   }

   @Override
   public long getBufferedPosition() {
      return this.player.getBufferedPosition();
   }

   @Override
   public long getContentBufferedPosition() {
      return this.player.getContentBufferedPosition();
   }

   @Override
   public long getContentDuration() {
      return this.player.getContentDuration();
   }

   @Override
   public long getContentPosition() {
      return this.player.getContentPosition();
   }

   @Override
   public int getCurrentAdGroupIndex() {
      return this.player.getCurrentAdGroupIndex();
   }

   @Override
   public int getCurrentAdIndexInAdGroup() {
      return this.player.getCurrentAdIndexInAdGroup();
   }

   @Override
   public List<Cue> getCurrentCues() {
      return this.player.getCurrentCues();
   }

   @Override
   public long getCurrentLiveOffset() {
      return this.player.getCurrentLiveOffset();
   }

   @Override
   public Object getCurrentManifest() {
      return this.player.getCurrentManifest();
   }

   @Override
   public MediaItem getCurrentMediaItem() {
      return this.player.getCurrentMediaItem();
   }

   @Override
   public int getCurrentMediaItemIndex() {
      return this.player.getCurrentMediaItemIndex();
   }

   @Override
   public int getCurrentPeriodIndex() {
      return this.player.getCurrentPeriodIndex();
   }

   @Override
   public long getCurrentPosition() {
      return this.player.getCurrentPosition();
   }

   @Override
   public Timeline getCurrentTimeline() {
      return this.player.getCurrentTimeline();
   }

   @Deprecated
   @Override
   public TrackGroupArray getCurrentTrackGroups() {
      return this.player.getCurrentTrackGroups();
   }

   @Deprecated
   @Override
   public TrackSelectionArray getCurrentTrackSelections() {
      return this.player.getCurrentTrackSelections();
   }

   @Override
   public TracksInfo getCurrentTracksInfo() {
      return this.player.getCurrentTracksInfo();
   }

   @Deprecated
   @Override
   public int getCurrentWindowIndex() {
      return this.player.getCurrentWindowIndex();
   }

   @Override
   public DeviceInfo getDeviceInfo() {
      return this.player.getDeviceInfo();
   }

   @Override
   public int getDeviceVolume() {
      return this.player.getDeviceVolume();
   }

   @Override
   public long getDuration() {
      return this.player.getDuration();
   }

   @Override
   public long getMaxSeekToPreviousPosition() {
      return this.player.getMaxSeekToPreviousPosition();
   }

   @Override
   public MediaItem getMediaItemAt(int var1) {
      return this.player.getMediaItemAt(var1);
   }

   @Override
   public int getMediaItemCount() {
      return this.player.getMediaItemCount();
   }

   @Override
   public MediaMetadata getMediaMetadata() {
      return this.player.getMediaMetadata();
   }

   @Override
   public int getNextMediaItemIndex() {
      return this.player.getNextMediaItemIndex();
   }

   @Deprecated
   @Override
   public int getNextWindowIndex() {
      return this.player.getNextWindowIndex();
   }

   @Override
   public boolean getPlayWhenReady() {
      return this.player.getPlayWhenReady();
   }

   @Override
   public PlaybackParameters getPlaybackParameters() {
      return this.player.getPlaybackParameters();
   }

   @Override
   public int getPlaybackState() {
      return this.player.getPlaybackState();
   }

   @Override
   public int getPlaybackSuppressionReason() {
      return this.player.getPlaybackSuppressionReason();
   }

   @Override
   public PlaybackException getPlayerError() {
      return this.player.getPlayerError();
   }

   @Override
   public MediaMetadata getPlaylistMetadata() {
      return this.player.getPlaylistMetadata();
   }

   @Override
   public int getPreviousMediaItemIndex() {
      return this.player.getPreviousMediaItemIndex();
   }

   @Deprecated
   @Override
   public int getPreviousWindowIndex() {
      return this.player.getPreviousWindowIndex();
   }

   @Override
   public int getRepeatMode() {
      return this.player.getRepeatMode();
   }

   @Override
   public long getSeekBackIncrement() {
      return this.player.getSeekBackIncrement();
   }

   @Override
   public long getSeekForwardIncrement() {
      return this.player.getSeekForwardIncrement();
   }

   @Override
   public boolean getShuffleModeEnabled() {
      return this.player.getShuffleModeEnabled();
   }

   @Override
   public long getTotalBufferedDuration() {
      return this.player.getTotalBufferedDuration();
   }

   @Override
   public TrackSelectionParameters getTrackSelectionParameters() {
      return this.player.getTrackSelectionParameters();
   }

   @Override
   public VideoSize getVideoSize() {
      return this.player.getVideoSize();
   }

   @Override
   public float getVolume() {
      return this.player.getVolume();
   }

   public Player getWrappedPlayer() {
      return this.player;
   }

   @Deprecated
   @Override
   public boolean hasNext() {
      return this.player.hasNext();
   }

   @Override
   public boolean hasNextMediaItem() {
      return this.player.hasNextMediaItem();
   }

   @Deprecated
   @Override
   public boolean hasNextWindow() {
      return this.player.hasNextWindow();
   }

   @Deprecated
   @Override
   public boolean hasPrevious() {
      return this.player.hasPrevious();
   }

   @Override
   public boolean hasPreviousMediaItem() {
      return this.player.hasPreviousMediaItem();
   }

   @Deprecated
   @Override
   public boolean hasPreviousWindow() {
      return this.player.hasPreviousWindow();
   }

   @Override
   public void increaseDeviceVolume() {
      this.player.increaseDeviceVolume();
   }

   @Override
   public boolean isCommandAvailable(int var1) {
      return this.player.isCommandAvailable(var1);
   }

   @Override
   public boolean isCurrentMediaItemDynamic() {
      return this.player.isCurrentMediaItemDynamic();
   }

   @Override
   public boolean isCurrentMediaItemLive() {
      return this.player.isCurrentMediaItemLive();
   }

   @Override
   public boolean isCurrentMediaItemSeekable() {
      return this.player.isCurrentMediaItemSeekable();
   }

   @Deprecated
   @Override
   public boolean isCurrentWindowDynamic() {
      return this.player.isCurrentWindowDynamic();
   }

   @Deprecated
   @Override
   public boolean isCurrentWindowLive() {
      return this.player.isCurrentWindowLive();
   }

   @Deprecated
   @Override
   public boolean isCurrentWindowSeekable() {
      return this.player.isCurrentWindowSeekable();
   }

   @Override
   public boolean isDeviceMuted() {
      return this.player.isDeviceMuted();
   }

   @Override
   public boolean isLoading() {
      return this.player.isLoading();
   }

   @Override
   public boolean isPlaying() {
      return this.player.isPlaying();
   }

   @Override
   public boolean isPlayingAd() {
      return this.player.isPlayingAd();
   }

   @Override
   public void moveMediaItem(int var1, int var2) {
      this.player.moveMediaItem(var1, var2);
   }

   @Override
   public void moveMediaItems(int var1, int var2, int var3) {
      this.player.moveMediaItems(var1, var2, var3);
   }

   @Deprecated
   @Override
   public void next() {
      this.player.next();
   }

   @Override
   public void pause() {
      this.player.pause();
   }

   @Override
   public void play() {
      this.player.play();
   }

   @Override
   public void prepare() {
      this.player.prepare();
   }

   @Deprecated
   @Override
   public void previous() {
      this.player.previous();
   }

   @Override
   public void release() {
      this.player.release();
   }

   @Override
   public void removeListener(Player.Listener var1) {
      this.player.removeListener(new ForwardingPlayer.ForwardingListener(this, var1));
   }

   @Override
   public void removeMediaItem(int var1) {
      this.player.removeMediaItem(var1);
   }

   @Override
   public void removeMediaItems(int var1, int var2) {
      this.player.removeMediaItems(var1, var2);
   }

   @Override
   public void seekBack() {
      this.player.seekBack();
   }

   @Override
   public void seekForward() {
      this.player.seekForward();
   }

   @Override
   public void seekTo(int var1, long var2) {
      this.player.seekTo(var1, var2);
   }

   @Override
   public void seekTo(long var1) {
      this.player.seekTo(var1);
   }

   @Override
   public void seekToDefaultPosition() {
      this.player.seekToDefaultPosition();
   }

   @Override
   public void seekToDefaultPosition(int var1) {
      this.player.seekToDefaultPosition(var1);
   }

   @Override
   public void seekToNext() {
      this.player.seekToNext();
   }

   @Override
   public void seekToNextMediaItem() {
      this.player.seekToNextMediaItem();
   }

   @Deprecated
   @Override
   public void seekToNextWindow() {
      this.player.seekToNextWindow();
   }

   @Override
   public void seekToPrevious() {
      this.player.seekToPrevious();
   }

   @Override
   public void seekToPreviousMediaItem() {
      this.player.seekToPreviousMediaItem();
   }

   @Deprecated
   @Override
   public void seekToPreviousWindow() {
      this.player.seekToPreviousWindow();
   }

   @Override
   public void setDeviceMuted(boolean var1) {
      this.player.setDeviceMuted(var1);
   }

   @Override
   public void setDeviceVolume(int var1) {
      this.player.setDeviceVolume(var1);
   }

   @Override
   public void setMediaItem(MediaItem var1) {
      this.player.setMediaItem(var1);
   }

   @Override
   public void setMediaItem(MediaItem var1, long var2) {
      this.player.setMediaItem(var1, var2);
   }

   @Override
   public void setMediaItem(MediaItem var1, boolean var2) {
      this.player.setMediaItem(var1, var2);
   }

   @Override
   public void setMediaItems(List<MediaItem> var1) {
      this.player.setMediaItems(var1);
   }

   @Override
   public void setMediaItems(List<MediaItem> var1, int var2, long var3) {
      this.player.setMediaItems(var1, var2, var3);
   }

   @Override
   public void setMediaItems(List<MediaItem> var1, boolean var2) {
      this.player.setMediaItems(var1, var2);
   }

   @Override
   public void setPlayWhenReady(boolean var1) {
      this.player.setPlayWhenReady(var1);
   }

   @Override
   public void setPlaybackParameters(PlaybackParameters var1) {
      this.player.setPlaybackParameters(var1);
   }

   @Override
   public void setPlaybackSpeed(float var1) {
      this.player.setPlaybackSpeed(var1);
   }

   @Override
   public void setPlaylistMetadata(MediaMetadata var1) {
      this.player.setPlaylistMetadata(var1);
   }

   @Override
   public void setRepeatMode(int var1) {
      this.player.setRepeatMode(var1);
   }

   @Override
   public void setShuffleModeEnabled(boolean var1) {
      this.player.setShuffleModeEnabled(var1);
   }

   @Override
   public void setTrackSelectionParameters(TrackSelectionParameters var1) {
      this.player.setTrackSelectionParameters(var1);
   }

   @Override
   public void setVideoSurface(Surface var1) {
      this.player.setVideoSurface(var1);
   }

   @Override
   public void setVideoSurfaceHolder(SurfaceHolder var1) {
      this.player.setVideoSurfaceHolder(var1);
   }

   @Override
   public void setVideoSurfaceView(SurfaceView var1) {
      this.player.setVideoSurfaceView(var1);
   }

   @Override
   public void setVideoTextureView(TextureView var1) {
      this.player.setVideoTextureView(var1);
   }

   @Override
   public void setVolume(float var1) {
      this.player.setVolume(var1);
   }

   @Override
   public void stop() {
      this.player.stop();
   }

   @Deprecated
   @Override
   public void stop(boolean var1) {
      this.player.stop(var1);
   }

   private static final class ForwardingListener implements Player.Listener {
      private final ForwardingPlayer forwardingPlayer;
      private final Player.Listener listener;

      public ForwardingListener(ForwardingPlayer var1, Player.Listener var2) {
         this.forwardingPlayer = var1;
         this.listener = var2;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof ForwardingPlayer.ForwardingListener)) {
            return false;
         } else {
            var1 = var1;
            return !this.forwardingPlayer.equals(var1.forwardingPlayer) ? false : this.listener.equals(var1.listener);
         }
      }

      @Override
      public int hashCode() {
         return this.forwardingPlayer.hashCode() * 31 + this.listener.hashCode();
      }

      @Override
      public void onAudioAttributesChanged(AudioAttributes var1) {
         this.listener.onAudioAttributesChanged(var1);
      }

      @Override
      public void onAudioSessionIdChanged(int var1) {
         this.listener.onAudioSessionIdChanged(var1);
      }

      @Override
      public void onAvailableCommandsChanged(Player.Commands var1) {
         this.listener.onAvailableCommandsChanged(var1);
      }

      @Override
      public void onCues(List<Cue> var1) {
         this.listener.onCues(var1);
      }

      @Override
      public void onDeviceInfoChanged(DeviceInfo var1) {
         this.listener.onDeviceInfoChanged(var1);
      }

      @Override
      public void onDeviceVolumeChanged(int var1, boolean var2) {
         this.listener.onDeviceVolumeChanged(var1, var2);
      }

      @Override
      public void onEvents(Player var1, Player.Events var2) {
         this.listener.onEvents(this.forwardingPlayer, var2);
      }

      @Override
      public void onIsLoadingChanged(boolean var1) {
         this.listener.onIsLoadingChanged(var1);
      }

      @Override
      public void onIsPlayingChanged(boolean var1) {
         this.listener.onIsPlayingChanged(var1);
      }

      @Override
      public void onLoadingChanged(boolean var1) {
         this.listener.onIsLoadingChanged(var1);
      }

      @Override
      public void onMaxSeekToPreviousPositionChanged(long var1) {
         this.listener.onMaxSeekToPreviousPositionChanged(var1);
      }

      @Override
      public void onMediaItemTransition(MediaItem var1, int var2) {
         this.listener.onMediaItemTransition(var1, var2);
      }

      @Override
      public void onMediaMetadataChanged(MediaMetadata var1) {
         this.listener.onMediaMetadataChanged(var1);
      }

      @Override
      public void onMetadata(Metadata var1) {
         this.listener.onMetadata(var1);
      }

      @Override
      public void onPlayWhenReadyChanged(boolean var1, int var2) {
         this.listener.onPlayWhenReadyChanged(var1, var2);
      }

      @Override
      public void onPlaybackParametersChanged(PlaybackParameters var1) {
         this.listener.onPlaybackParametersChanged(var1);
      }

      @Override
      public void onPlaybackStateChanged(int var1) {
         this.listener.onPlaybackStateChanged(var1);
      }

      @Override
      public void onPlaybackSuppressionReasonChanged(int var1) {
         this.listener.onPlaybackSuppressionReasonChanged(var1);
      }

      @Override
      public void onPlayerError(PlaybackException var1) {
         this.listener.onPlayerError(var1);
      }

      @Override
      public void onPlayerErrorChanged(PlaybackException var1) {
         this.listener.onPlayerErrorChanged(var1);
      }

      @Override
      public void onPlayerStateChanged(boolean var1, int var2) {
         this.listener.onPlayerStateChanged(var1, var2);
      }

      @Override
      public void onPlaylistMetadataChanged(MediaMetadata var1) {
         this.listener.onPlaylistMetadataChanged(var1);
      }

      @Override
      public void onPositionDiscontinuity(int var1) {
         this.listener.onPositionDiscontinuity(var1);
      }

      @Override
      public void onPositionDiscontinuity(Player.PositionInfo var1, Player.PositionInfo var2, int var3) {
         this.listener.onPositionDiscontinuity(var1, var2, var3);
      }

      @Override
      public void onRenderedFirstFrame() {
         this.listener.onRenderedFirstFrame();
      }

      @Override
      public void onRepeatModeChanged(int var1) {
         this.listener.onRepeatModeChanged(var1);
      }

      @Override
      public void onSeekBackIncrementChanged(long var1) {
         this.listener.onSeekBackIncrementChanged(var1);
      }

      @Override
      public void onSeekForwardIncrementChanged(long var1) {
         this.listener.onSeekForwardIncrementChanged(var1);
      }

      @Override
      public void onSeekProcessed() {
         this.listener.onSeekProcessed();
      }

      @Override
      public void onShuffleModeEnabledChanged(boolean var1) {
         this.listener.onShuffleModeEnabledChanged(var1);
      }

      @Override
      public void onSkipSilenceEnabledChanged(boolean var1) {
         this.listener.onSkipSilenceEnabledChanged(var1);
      }

      @Override
      public void onSurfaceSizeChanged(int var1, int var2) {
         this.listener.onSurfaceSizeChanged(var1, var2);
      }

      @Override
      public void onTimelineChanged(Timeline var1, int var2) {
         this.listener.onTimelineChanged(var1, var2);
      }

      @Override
      public void onTrackSelectionParametersChanged(TrackSelectionParameters var1) {
         this.listener.onTrackSelectionParametersChanged(var1);
      }

      @Override
      public void onTracksChanged(TrackGroupArray var1, TrackSelectionArray var2) {
         this.listener.onTracksChanged(var1, var2);
      }

      @Override
      public void onTracksInfoChanged(TracksInfo var1) {
         this.listener.onTracksInfoChanged(var1);
      }

      @Override
      public void onVideoSizeChanged(VideoSize var1) {
         this.listener.onVideoSizeChanged(var1);
      }

      @Override
      public void onVolumeChanged(float var1) {
         this.listener.onVolumeChanged(var1);
      }
   }
}
