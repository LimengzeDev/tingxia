package com.google.android.exoplayer2;

import android.os.Bundle;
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
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.FlagSet;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.common.base.Objects;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;

public interface Player {
   int COMMAND_ADJUST_DEVICE_VOLUME = 26;
   int COMMAND_CHANGE_MEDIA_ITEMS = 20;
   int COMMAND_GET_AUDIO_ATTRIBUTES = 21;
   int COMMAND_GET_CURRENT_MEDIA_ITEM = 16;
   int COMMAND_GET_DEVICE_VOLUME = 23;
   int COMMAND_GET_MEDIA_ITEMS_METADATA = 18;
   int COMMAND_GET_TEXT = 28;
   int COMMAND_GET_TIMELINE = 17;
   int COMMAND_GET_TRACK_INFOS = 30;
   int COMMAND_GET_VOLUME = 22;
   int COMMAND_INVALID = -1;
   int COMMAND_PLAY_PAUSE = 1;
   int COMMAND_PREPARE = 2;
   int COMMAND_SEEK_BACK = 11;
   int COMMAND_SEEK_FORWARD = 12;
   int COMMAND_SEEK_IN_CURRENT_MEDIA_ITEM = 5;
   @Deprecated
   int COMMAND_SEEK_IN_CURRENT_WINDOW = 5;
   int COMMAND_SEEK_TO_DEFAULT_POSITION = 4;
   int COMMAND_SEEK_TO_MEDIA_ITEM = 10;
   int COMMAND_SEEK_TO_NEXT = 9;
   int COMMAND_SEEK_TO_NEXT_MEDIA_ITEM = 8;
   @Deprecated
   int COMMAND_SEEK_TO_NEXT_WINDOW = 8;
   int COMMAND_SEEK_TO_PREVIOUS = 7;
   int COMMAND_SEEK_TO_PREVIOUS_MEDIA_ITEM = 6;
   @Deprecated
   int COMMAND_SEEK_TO_PREVIOUS_WINDOW = 6;
   @Deprecated
   int COMMAND_SEEK_TO_WINDOW = 10;
   int COMMAND_SET_DEVICE_VOLUME = 25;
   int COMMAND_SET_MEDIA_ITEMS_METADATA = 19;
   int COMMAND_SET_REPEAT_MODE = 15;
   int COMMAND_SET_SHUFFLE_MODE = 14;
   int COMMAND_SET_SPEED_AND_PITCH = 13;
   int COMMAND_SET_TRACK_SELECTION_PARAMETERS = 29;
   int COMMAND_SET_VIDEO_SURFACE = 27;
   int COMMAND_SET_VOLUME = 24;
   int COMMAND_STOP = 3;
   int DISCONTINUITY_REASON_AUTO_TRANSITION = 0;
   int DISCONTINUITY_REASON_INTERNAL = 5;
   int DISCONTINUITY_REASON_REMOVE = 4;
   int DISCONTINUITY_REASON_SEEK = 1;
   int DISCONTINUITY_REASON_SEEK_ADJUSTMENT = 2;
   int DISCONTINUITY_REASON_SKIP = 3;
   int EVENT_AUDIO_ATTRIBUTES_CHANGED = 20;
   int EVENT_AUDIO_SESSION_ID = 21;
   int EVENT_AVAILABLE_COMMANDS_CHANGED = 13;
   int EVENT_CUES = 27;
   int EVENT_DEVICE_INFO_CHANGED = 29;
   int EVENT_DEVICE_VOLUME_CHANGED = 30;
   int EVENT_IS_LOADING_CHANGED = 3;
   int EVENT_IS_PLAYING_CHANGED = 7;
   int EVENT_MAX_SEEK_TO_PREVIOUS_POSITION_CHANGED = 18;
   int EVENT_MEDIA_ITEM_TRANSITION = 1;
   int EVENT_MEDIA_METADATA_CHANGED = 14;
   int EVENT_METADATA = 28;
   int EVENT_PLAYBACK_PARAMETERS_CHANGED = 12;
   int EVENT_PLAYBACK_STATE_CHANGED = 4;
   int EVENT_PLAYBACK_SUPPRESSION_REASON_CHANGED = 6;
   int EVENT_PLAYER_ERROR = 10;
   int EVENT_PLAYLIST_METADATA_CHANGED = 15;
   int EVENT_PLAY_WHEN_READY_CHANGED = 5;
   int EVENT_POSITION_DISCONTINUITY = 11;
   int EVENT_RENDERED_FIRST_FRAME = 26;
   int EVENT_REPEAT_MODE_CHANGED = 8;
   int EVENT_SEEK_BACK_INCREMENT_CHANGED = 16;
   int EVENT_SEEK_FORWARD_INCREMENT_CHANGED = 17;
   int EVENT_SHUFFLE_MODE_ENABLED_CHANGED = 9;
   int EVENT_SKIP_SILENCE_ENABLED_CHANGED = 23;
   int EVENT_SURFACE_SIZE_CHANGED = 24;
   int EVENT_TIMELINE_CHANGED = 0;
   int EVENT_TRACKS_CHANGED = 2;
   int EVENT_TRACK_SELECTION_PARAMETERS_CHANGED = 19;
   int EVENT_VIDEO_SIZE_CHANGED = 25;
   int EVENT_VOLUME_CHANGED = 22;
   int MEDIA_ITEM_TRANSITION_REASON_AUTO = 1;
   int MEDIA_ITEM_TRANSITION_REASON_PLAYLIST_CHANGED = 3;
   int MEDIA_ITEM_TRANSITION_REASON_REPEAT = 0;
   int MEDIA_ITEM_TRANSITION_REASON_SEEK = 2;
   int PLAYBACK_SUPPRESSION_REASON_NONE = 0;
   int PLAYBACK_SUPPRESSION_REASON_TRANSIENT_AUDIO_FOCUS_LOSS = 1;
   int PLAY_WHEN_READY_CHANGE_REASON_AUDIO_BECOMING_NOISY = 3;
   int PLAY_WHEN_READY_CHANGE_REASON_AUDIO_FOCUS_LOSS = 2;
   int PLAY_WHEN_READY_CHANGE_REASON_END_OF_MEDIA_ITEM = 5;
   int PLAY_WHEN_READY_CHANGE_REASON_REMOTE = 4;
   int PLAY_WHEN_READY_CHANGE_REASON_USER_REQUEST = 1;
   int REPEAT_MODE_ALL = 2;
   int REPEAT_MODE_OFF = 0;
   int REPEAT_MODE_ONE = 1;
   int STATE_BUFFERING = 2;
   int STATE_ENDED = 4;
   int STATE_IDLE = 1;
   int STATE_READY = 3;
   int TIMELINE_CHANGE_REASON_PLAYLIST_CHANGED = 0;
   int TIMELINE_CHANGE_REASON_SOURCE_UPDATE = 1;

   void addListener(Player.Listener var1);

   void addMediaItem(int var1, MediaItem var2);

   void addMediaItem(MediaItem var1);

   void addMediaItems(int var1, List<MediaItem> var2);

   void addMediaItems(List<MediaItem> var1);

   boolean canAdvertiseSession();

   void clearMediaItems();

   void clearVideoSurface();

   void clearVideoSurface(Surface var1);

   void clearVideoSurfaceHolder(SurfaceHolder var1);

   void clearVideoSurfaceView(SurfaceView var1);

   void clearVideoTextureView(TextureView var1);

   void decreaseDeviceVolume();

   Looper getApplicationLooper();

   AudioAttributes getAudioAttributes();

   Player.Commands getAvailableCommands();

   int getBufferedPercentage();

   long getBufferedPosition();

   long getContentBufferedPosition();

   long getContentDuration();

   long getContentPosition();

   int getCurrentAdGroupIndex();

   int getCurrentAdIndexInAdGroup();

   List<Cue> getCurrentCues();

   long getCurrentLiveOffset();

   Object getCurrentManifest();

   MediaItem getCurrentMediaItem();

   int getCurrentMediaItemIndex();

   int getCurrentPeriodIndex();

   long getCurrentPosition();

   Timeline getCurrentTimeline();

   @Deprecated
   TrackGroupArray getCurrentTrackGroups();

   @Deprecated
   TrackSelectionArray getCurrentTrackSelections();

   TracksInfo getCurrentTracksInfo();

   @Deprecated
   int getCurrentWindowIndex();

   DeviceInfo getDeviceInfo();

   int getDeviceVolume();

   long getDuration();

   long getMaxSeekToPreviousPosition();

   MediaItem getMediaItemAt(int var1);

   int getMediaItemCount();

   MediaMetadata getMediaMetadata();

   int getNextMediaItemIndex();

   @Deprecated
   int getNextWindowIndex();

   boolean getPlayWhenReady();

   PlaybackParameters getPlaybackParameters();

   int getPlaybackState();

   int getPlaybackSuppressionReason();

   PlaybackException getPlayerError();

   MediaMetadata getPlaylistMetadata();

   int getPreviousMediaItemIndex();

   @Deprecated
   int getPreviousWindowIndex();

   int getRepeatMode();

   long getSeekBackIncrement();

   long getSeekForwardIncrement();

   boolean getShuffleModeEnabled();

   long getTotalBufferedDuration();

   TrackSelectionParameters getTrackSelectionParameters();

   VideoSize getVideoSize();

   float getVolume();

   @Deprecated
   boolean hasNext();

   boolean hasNextMediaItem();

   @Deprecated
   boolean hasNextWindow();

   @Deprecated
   boolean hasPrevious();

   boolean hasPreviousMediaItem();

   @Deprecated
   boolean hasPreviousWindow();

   void increaseDeviceVolume();

   boolean isCommandAvailable(int var1);

   boolean isCurrentMediaItemDynamic();

   boolean isCurrentMediaItemLive();

   boolean isCurrentMediaItemSeekable();

   @Deprecated
   boolean isCurrentWindowDynamic();

   @Deprecated
   boolean isCurrentWindowLive();

   @Deprecated
   boolean isCurrentWindowSeekable();

   boolean isDeviceMuted();

   boolean isLoading();

   boolean isPlaying();

   boolean isPlayingAd();

   void moveMediaItem(int var1, int var2);

   void moveMediaItems(int var1, int var2, int var3);

   @Deprecated
   void next();

   void pause();

   void play();

   void prepare();

   @Deprecated
   void previous();

   void release();

   void removeListener(Player.Listener var1);

   void removeMediaItem(int var1);

   void removeMediaItems(int var1, int var2);

   void seekBack();

   void seekForward();

   void seekTo(int var1, long var2);

   void seekTo(long var1);

   void seekToDefaultPosition();

   void seekToDefaultPosition(int var1);

   void seekToNext();

   void seekToNextMediaItem();

   @Deprecated
   void seekToNextWindow();

   void seekToPrevious();

   void seekToPreviousMediaItem();

   @Deprecated
   void seekToPreviousWindow();

   void setDeviceMuted(boolean var1);

   void setDeviceVolume(int var1);

   void setMediaItem(MediaItem var1);

   void setMediaItem(MediaItem var1, long var2);

   void setMediaItem(MediaItem var1, boolean var2);

   void setMediaItems(List<MediaItem> var1);

   void setMediaItems(List<MediaItem> var1, int var2, long var3);

   void setMediaItems(List<MediaItem> var1, boolean var2);

   void setPlayWhenReady(boolean var1);

   void setPlaybackParameters(PlaybackParameters var1);

   void setPlaybackSpeed(float var1);

   void setPlaylistMetadata(MediaMetadata var1);

   void setRepeatMode(int var1);

   void setShuffleModeEnabled(boolean var1);

   void setTrackSelectionParameters(TrackSelectionParameters var1);

   void setVideoSurface(Surface var1);

   void setVideoSurfaceHolder(SurfaceHolder var1);

   void setVideoSurfaceView(SurfaceView var1);

   void setVideoTextureView(TextureView var1);

   void setVolume(float var1);

   void stop();

   @Deprecated
   void stop(boolean var1);

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface Command {
   }

   public static final class Commands implements Bundleable {
      public static final Bundleable.Creator<Player.Commands> CREATOR = Player$Commands$$ExternalSyntheticLambda0.INSTANCE;
      public static final Player.Commands EMPTY = new Player.Commands.Builder().build();
      private static final int FIELD_COMMANDS = 0;
      private final FlagSet flags;

      private Commands(FlagSet var1) {
         this.flags = var1;
      }

      private static Player.Commands fromBundle(Bundle var0) {
         int var1 = 0;
         ArrayList var3 = var0.getIntegerArrayList(keyForField(0));
         if (var3 == null) {
            return EMPTY;
         } else {
            Player.Commands.Builder var2;
            for (var2 = new Player.Commands.Builder(); var1 < var3.size(); var1++) {
               var2.add((Integer)var3.get(var1));
            }

            return var2.build();
         }
      }

      private static String keyForField(int var0) {
         return Integer.toString(var0, 36);
      }

      public Player.Commands.Builder buildUpon() {
         return new Player.Commands.Builder(this);
      }

      public boolean contains(int var1) {
         return this.flags.contains(var1);
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof Player.Commands)) {
            return false;
         } else {
            var1 = var1;
            return this.flags.equals(var1.flags);
         }
      }

      public int get(int var1) {
         return this.flags.get(var1);
      }

      @Override
      public int hashCode() {
         return this.flags.hashCode();
      }

      public int size() {
         return this.flags.size();
      }

      @Override
      public Bundle toBundle() {
         Bundle var2 = new Bundle();
         ArrayList var3 = new ArrayList();

         for (int var1 = 0; var1 < this.flags.size(); var1++) {
            var3.add(this.flags.get(var1));
         }

         var2.putIntegerArrayList(keyForField(0), var3);
         return var2;
      }

      public static final class Builder {
         private static final int[] SUPPORTED_COMMANDS = new int[]{
            1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30
         };
         private final com.google.android.exoplayer2.util.FlagSet.Builder flagsBuilder;

         public Builder() {
            this.flagsBuilder = new com.google.android.exoplayer2.util.FlagSet.Builder();
         }

         private Builder(Player.Commands var1) {
            com.google.android.exoplayer2.util.FlagSet.Builder var2 = new com.google.android.exoplayer2.util.FlagSet.Builder();
            this.flagsBuilder = var2;
            var2.addAll(var1.flags);
         }

         public Player.Commands.Builder add(int var1) {
            this.flagsBuilder.add(var1);
            return this;
         }

         public Player.Commands.Builder addAll(Player.Commands var1) {
            this.flagsBuilder.addAll(var1.flags);
            return this;
         }

         public Player.Commands.Builder addAll(int... var1) {
            this.flagsBuilder.addAll(var1);
            return this;
         }

         public Player.Commands.Builder addAllCommands() {
            this.flagsBuilder.addAll(SUPPORTED_COMMANDS);
            return this;
         }

         public Player.Commands.Builder addIf(int var1, boolean var2) {
            this.flagsBuilder.addIf(var1, var2);
            return this;
         }

         public Player.Commands build() {
            return new Player.Commands(this.flagsBuilder.build());
         }

         public Player.Commands.Builder remove(int var1) {
            this.flagsBuilder.remove(var1);
            return this;
         }

         public Player.Commands.Builder removeAll(int... var1) {
            this.flagsBuilder.removeAll(var1);
            return this;
         }

         public Player.Commands.Builder removeIf(int var1, boolean var2) {
            this.flagsBuilder.removeIf(var1, var2);
            return this;
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface DiscontinuityReason {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface Event {
   }

   public static final class Events {
      private final FlagSet flags;

      public Events(FlagSet var1) {
         this.flags = var1;
      }

      public boolean contains(int var1) {
         return this.flags.contains(var1);
      }

      public boolean containsAny(int... var1) {
         return this.flags.containsAny(var1);
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof Player.Events)) {
            return false;
         } else {
            var1 = var1;
            return this.flags.equals(var1.flags);
         }
      }

      public int get(int var1) {
         return this.flags.get(var1);
      }

      @Override
      public int hashCode() {
         return this.flags.hashCode();
      }

      public int size() {
         return this.flags.size();
      }
   }

   public interface Listener {
      void onAudioAttributesChanged(AudioAttributes var1);

      void onAudioSessionIdChanged(int var1);

      void onAvailableCommandsChanged(Player.Commands var1);

      void onCues(List<Cue> var1);

      void onDeviceInfoChanged(DeviceInfo var1);

      void onDeviceVolumeChanged(int var1, boolean var2);

      void onEvents(Player var1, Player.Events var2);

      void onIsLoadingChanged(boolean var1);

      void onIsPlayingChanged(boolean var1);

      @Deprecated
      void onLoadingChanged(boolean var1);

      void onMaxSeekToPreviousPositionChanged(long var1);

      void onMediaItemTransition(MediaItem var1, int var2);

      void onMediaMetadataChanged(MediaMetadata var1);

      void onMetadata(Metadata var1);

      void onPlayWhenReadyChanged(boolean var1, int var2);

      void onPlaybackParametersChanged(PlaybackParameters var1);

      void onPlaybackStateChanged(int var1);

      void onPlaybackSuppressionReasonChanged(int var1);

      void onPlayerError(PlaybackException var1);

      void onPlayerErrorChanged(PlaybackException var1);

      @Deprecated
      void onPlayerStateChanged(boolean var1, int var2);

      void onPlaylistMetadataChanged(MediaMetadata var1);

      @Deprecated
      void onPositionDiscontinuity(int var1);

      void onPositionDiscontinuity(Player.PositionInfo var1, Player.PositionInfo var2, int var3);

      void onRenderedFirstFrame();

      void onRepeatModeChanged(int var1);

      void onSeekBackIncrementChanged(long var1);

      void onSeekForwardIncrementChanged(long var1);

      @Deprecated
      void onSeekProcessed();

      void onShuffleModeEnabledChanged(boolean var1);

      void onSkipSilenceEnabledChanged(boolean var1);

      void onSurfaceSizeChanged(int var1, int var2);

      void onTimelineChanged(Timeline var1, int var2);

      void onTrackSelectionParametersChanged(TrackSelectionParameters var1);

      @Deprecated
      void onTracksChanged(TrackGroupArray var1, TrackSelectionArray var2);

      void onTracksInfoChanged(TracksInfo var1);

      void onVideoSizeChanged(VideoSize var1);

      void onVolumeChanged(float var1);
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface MediaItemTransitionReason {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface PlayWhenReadyChangeReason {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface PlaybackSuppressionReason {
   }

   public static final class PositionInfo implements Bundleable {
      public static final Bundleable.Creator<Player.PositionInfo> CREATOR = Player$PositionInfo$$ExternalSyntheticLambda0.INSTANCE;
      private static final int FIELD_AD_GROUP_INDEX = 5;
      private static final int FIELD_AD_INDEX_IN_AD_GROUP = 6;
      private static final int FIELD_CONTENT_POSITION_MS = 4;
      private static final int FIELD_MEDIA_ITEM = 1;
      private static final int FIELD_MEDIA_ITEM_INDEX = 0;
      private static final int FIELD_PERIOD_INDEX = 2;
      private static final int FIELD_POSITION_MS = 3;
      public final int adGroupIndex;
      public final int adIndexInAdGroup;
      public final long contentPositionMs;
      public final MediaItem mediaItem;
      public final int mediaItemIndex;
      public final int periodIndex;
      public final Object periodUid;
      public final long positionMs;
      @Deprecated
      public final int windowIndex;
      public final Object windowUid;

      public PositionInfo(Object var1, int var2, MediaItem var3, Object var4, int var5, long var6, long var8, int var10, int var11) {
         this.windowUid = var1;
         this.windowIndex = var2;
         this.mediaItemIndex = var2;
         this.mediaItem = var3;
         this.periodUid = var4;
         this.periodIndex = var5;
         this.positionMs = var6;
         this.contentPositionMs = var8;
         this.adGroupIndex = var10;
         this.adIndexInAdGroup = var11;
      }

      @Deprecated
      public PositionInfo(Object var1, int var2, Object var3, int var4, long var5, long var7, int var9, int var10) {
         this(var1, var2, MediaItem.EMPTY, var3, var4, var5, var7, var9, var10);
      }

      private static Player.PositionInfo fromBundle(Bundle var0) {
         return new Player.PositionInfo(
            null,
            var0.getInt(keyForField(0), -1),
            (MediaItem)BundleableUtil.fromNullableBundle(MediaItem.CREATOR, var0.getBundle(keyForField(1))),
            null,
            var0.getInt(keyForField(2), -1),
            var0.getLong(keyForField(3), -9223372036854775807L),
            var0.getLong(keyForField(4), -9223372036854775807L),
            var0.getInt(keyForField(5), -1),
            var0.getInt(keyForField(6), -1)
         );
      }

      private static String keyForField(int var0) {
         return Integer.toString(var0, 36);
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            var1 = var1;
            if (this.mediaItemIndex != var1.mediaItemIndex
               || this.periodIndex != var1.periodIndex
               || this.positionMs != var1.positionMs
               || this.contentPositionMs != var1.contentPositionMs
               || this.adGroupIndex != var1.adGroupIndex
               || this.adIndexInAdGroup != var1.adIndexInAdGroup
               || !Objects.equal(this.windowUid, var1.windowUid)
               || !Objects.equal(this.periodUid, var1.periodUid)
               || !Objects.equal(this.mediaItem, var1.mediaItem)) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return Objects.hashCode(
            new Object[]{
               this.windowUid,
               this.mediaItemIndex,
               this.mediaItem,
               this.periodUid,
               this.periodIndex,
               this.positionMs,
               this.contentPositionMs,
               this.adGroupIndex,
               this.adIndexInAdGroup
            }
         );
      }

      @Override
      public Bundle toBundle() {
         Bundle var1 = new Bundle();
         var1.putInt(keyForField(0), this.mediaItemIndex);
         var1.putBundle(keyForField(1), BundleableUtil.toNullableBundle(this.mediaItem));
         var1.putInt(keyForField(2), this.periodIndex);
         var1.putLong(keyForField(3), this.positionMs);
         var1.putLong(keyForField(4), this.contentPositionMs);
         var1.putInt(keyForField(5), this.adGroupIndex);
         var1.putInt(keyForField(6), this.adIndexInAdGroup);
         return var1;
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface RepeatMode {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface State {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface TimelineChangeReason {
   }
}
