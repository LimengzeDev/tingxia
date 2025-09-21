package com.google.android.exoplayer2.analytics;

import android.util.SparseArray;
import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.TracksInfo;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.FlagSet;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.common.base.Objects;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;

public interface AnalyticsListener {
   int EVENT_AUDIO_ATTRIBUTES_CHANGED = 20;
   int EVENT_AUDIO_CODEC_ERROR = 1029;
   int EVENT_AUDIO_DECODER_INITIALIZED = 1008;
   int EVENT_AUDIO_DECODER_RELEASED = 1012;
   int EVENT_AUDIO_DISABLED = 1013;
   int EVENT_AUDIO_ENABLED = 1007;
   int EVENT_AUDIO_INPUT_FORMAT_CHANGED = 1009;
   int EVENT_AUDIO_POSITION_ADVANCING = 1010;
   int EVENT_AUDIO_SESSION_ID = 21;
   int EVENT_AUDIO_SINK_ERROR = 1014;
   int EVENT_AUDIO_UNDERRUN = 1011;
   int EVENT_AVAILABLE_COMMANDS_CHANGED = 13;
   int EVENT_BANDWIDTH_ESTIMATE = 1006;
   int EVENT_CUES = 27;
   int EVENT_DEVICE_INFO_CHANGED = 29;
   int EVENT_DEVICE_VOLUME_CHANGED = 30;
   int EVENT_DOWNSTREAM_FORMAT_CHANGED = 1004;
   int EVENT_DRM_KEYS_LOADED = 1023;
   int EVENT_DRM_KEYS_REMOVED = 1026;
   int EVENT_DRM_KEYS_RESTORED = 1025;
   int EVENT_DRM_SESSION_ACQUIRED = 1022;
   int EVENT_DRM_SESSION_MANAGER_ERROR = 1024;
   int EVENT_DRM_SESSION_RELEASED = 1027;
   int EVENT_DROPPED_VIDEO_FRAMES = 1018;
   int EVENT_IS_LOADING_CHANGED = 3;
   int EVENT_IS_PLAYING_CHANGED = 7;
   int EVENT_LOAD_CANCELED = 1002;
   int EVENT_LOAD_COMPLETED = 1001;
   int EVENT_LOAD_ERROR = 1003;
   int EVENT_LOAD_STARTED = 1000;
   int EVENT_MAX_SEEK_TO_PREVIOUS_POSITION_CHANGED = 18;
   int EVENT_MEDIA_ITEM_TRANSITION = 1;
   int EVENT_MEDIA_METADATA_CHANGED = 14;
   int EVENT_METADATA = 28;
   int EVENT_PLAYBACK_PARAMETERS_CHANGED = 12;
   int EVENT_PLAYBACK_STATE_CHANGED = 4;
   int EVENT_PLAYBACK_SUPPRESSION_REASON_CHANGED = 6;
   int EVENT_PLAYER_ERROR = 10;
   int EVENT_PLAYER_RELEASED = 1028;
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
   int EVENT_UPSTREAM_DISCARDED = 1005;
   int EVENT_VIDEO_CODEC_ERROR = 1030;
   int EVENT_VIDEO_DECODER_INITIALIZED = 1016;
   int EVENT_VIDEO_DECODER_RELEASED = 1019;
   int EVENT_VIDEO_DISABLED = 1020;
   int EVENT_VIDEO_ENABLED = 1015;
   int EVENT_VIDEO_FRAME_PROCESSING_OFFSET = 1021;
   int EVENT_VIDEO_INPUT_FORMAT_CHANGED = 1017;
   int EVENT_VIDEO_SIZE_CHANGED = 25;
   int EVENT_VOLUME_CHANGED = 22;

   void onAudioAttributesChanged(AnalyticsListener.EventTime var1, AudioAttributes var2);

   void onAudioCodecError(AnalyticsListener.EventTime var1, Exception var2);

   @Deprecated
   void onAudioDecoderInitialized(AnalyticsListener.EventTime var1, String var2, long var3);

   void onAudioDecoderInitialized(AnalyticsListener.EventTime var1, String var2, long var3, long var5);

   void onAudioDecoderReleased(AnalyticsListener.EventTime var1, String var2);

   void onAudioDisabled(AnalyticsListener.EventTime var1, DecoderCounters var2);

   void onAudioEnabled(AnalyticsListener.EventTime var1, DecoderCounters var2);

   @Deprecated
   void onAudioInputFormatChanged(AnalyticsListener.EventTime var1, Format var2);

   void onAudioInputFormatChanged(AnalyticsListener.EventTime var1, Format var2, DecoderReuseEvaluation var3);

   void onAudioPositionAdvancing(AnalyticsListener.EventTime var1, long var2);

   void onAudioSessionIdChanged(AnalyticsListener.EventTime var1, int var2);

   void onAudioSinkError(AnalyticsListener.EventTime var1, Exception var2);

   void onAudioUnderrun(AnalyticsListener.EventTime var1, int var2, long var3, long var5);

   void onAvailableCommandsChanged(AnalyticsListener.EventTime var1, Player.Commands var2);

   void onBandwidthEstimate(AnalyticsListener.EventTime var1, int var2, long var3, long var5);

   void onCues(AnalyticsListener.EventTime var1, List<Cue> var2);

   @Deprecated
   void onDecoderDisabled(AnalyticsListener.EventTime var1, int var2, DecoderCounters var3);

   @Deprecated
   void onDecoderEnabled(AnalyticsListener.EventTime var1, int var2, DecoderCounters var3);

   @Deprecated
   void onDecoderInitialized(AnalyticsListener.EventTime var1, int var2, String var3, long var4);

   @Deprecated
   void onDecoderInputFormatChanged(AnalyticsListener.EventTime var1, int var2, Format var3);

   void onDeviceInfoChanged(AnalyticsListener.EventTime var1, DeviceInfo var2);

   void onDeviceVolumeChanged(AnalyticsListener.EventTime var1, int var2, boolean var3);

   void onDownstreamFormatChanged(AnalyticsListener.EventTime var1, MediaLoadData var2);

   void onDrmKeysLoaded(AnalyticsListener.EventTime var1);

   void onDrmKeysRemoved(AnalyticsListener.EventTime var1);

   void onDrmKeysRestored(AnalyticsListener.EventTime var1);

   @Deprecated
   void onDrmSessionAcquired(AnalyticsListener.EventTime var1);

   void onDrmSessionAcquired(AnalyticsListener.EventTime var1, int var2);

   void onDrmSessionManagerError(AnalyticsListener.EventTime var1, Exception var2);

   void onDrmSessionReleased(AnalyticsListener.EventTime var1);

   void onDroppedVideoFrames(AnalyticsListener.EventTime var1, int var2, long var3);

   void onEvents(Player var1, AnalyticsListener.Events var2);

   void onIsLoadingChanged(AnalyticsListener.EventTime var1, boolean var2);

   void onIsPlayingChanged(AnalyticsListener.EventTime var1, boolean var2);

   void onLoadCanceled(AnalyticsListener.EventTime var1, LoadEventInfo var2, MediaLoadData var3);

   void onLoadCompleted(AnalyticsListener.EventTime var1, LoadEventInfo var2, MediaLoadData var3);

   void onLoadError(AnalyticsListener.EventTime var1, LoadEventInfo var2, MediaLoadData var3, IOException var4, boolean var5);

   void onLoadStarted(AnalyticsListener.EventTime var1, LoadEventInfo var2, MediaLoadData var3);

   @Deprecated
   void onLoadingChanged(AnalyticsListener.EventTime var1, boolean var2);

   void onMaxSeekToPreviousPositionChanged(AnalyticsListener.EventTime var1, long var2);

   void onMediaItemTransition(AnalyticsListener.EventTime var1, MediaItem var2, int var3);

   void onMediaMetadataChanged(AnalyticsListener.EventTime var1, MediaMetadata var2);

   void onMetadata(AnalyticsListener.EventTime var1, Metadata var2);

   void onPlayWhenReadyChanged(AnalyticsListener.EventTime var1, boolean var2, int var3);

   void onPlaybackParametersChanged(AnalyticsListener.EventTime var1, PlaybackParameters var2);

   void onPlaybackStateChanged(AnalyticsListener.EventTime var1, int var2);

   void onPlaybackSuppressionReasonChanged(AnalyticsListener.EventTime var1, int var2);

   void onPlayerError(AnalyticsListener.EventTime var1, PlaybackException var2);

   void onPlayerErrorChanged(AnalyticsListener.EventTime var1, PlaybackException var2);

   void onPlayerReleased(AnalyticsListener.EventTime var1);

   @Deprecated
   void onPlayerStateChanged(AnalyticsListener.EventTime var1, boolean var2, int var3);

   void onPlaylistMetadataChanged(AnalyticsListener.EventTime var1, MediaMetadata var2);

   @Deprecated
   void onPositionDiscontinuity(AnalyticsListener.EventTime var1, int var2);

   void onPositionDiscontinuity(AnalyticsListener.EventTime var1, Player.PositionInfo var2, Player.PositionInfo var3, int var4);

   void onRenderedFirstFrame(AnalyticsListener.EventTime var1, Object var2, long var3);

   void onRepeatModeChanged(AnalyticsListener.EventTime var1, int var2);

   void onSeekBackIncrementChanged(AnalyticsListener.EventTime var1, long var2);

   void onSeekForwardIncrementChanged(AnalyticsListener.EventTime var1, long var2);

   @Deprecated
   void onSeekProcessed(AnalyticsListener.EventTime var1);

   @Deprecated
   void onSeekStarted(AnalyticsListener.EventTime var1);

   void onShuffleModeChanged(AnalyticsListener.EventTime var1, boolean var2);

   void onSkipSilenceEnabledChanged(AnalyticsListener.EventTime var1, boolean var2);

   void onSurfaceSizeChanged(AnalyticsListener.EventTime var1, int var2, int var3);

   void onTimelineChanged(AnalyticsListener.EventTime var1, int var2);

   void onTrackSelectionParametersChanged(AnalyticsListener.EventTime var1, TrackSelectionParameters var2);

   @Deprecated
   void onTracksChanged(AnalyticsListener.EventTime var1, TrackGroupArray var2, TrackSelectionArray var3);

   void onTracksInfoChanged(AnalyticsListener.EventTime var1, TracksInfo var2);

   void onUpstreamDiscarded(AnalyticsListener.EventTime var1, MediaLoadData var2);

   void onVideoCodecError(AnalyticsListener.EventTime var1, Exception var2);

   @Deprecated
   void onVideoDecoderInitialized(AnalyticsListener.EventTime var1, String var2, long var3);

   void onVideoDecoderInitialized(AnalyticsListener.EventTime var1, String var2, long var3, long var5);

   void onVideoDecoderReleased(AnalyticsListener.EventTime var1, String var2);

   void onVideoDisabled(AnalyticsListener.EventTime var1, DecoderCounters var2);

   void onVideoEnabled(AnalyticsListener.EventTime var1, DecoderCounters var2);

   void onVideoFrameProcessingOffset(AnalyticsListener.EventTime var1, long var2, int var4);

   @Deprecated
   void onVideoInputFormatChanged(AnalyticsListener.EventTime var1, Format var2);

   void onVideoInputFormatChanged(AnalyticsListener.EventTime var1, Format var2, DecoderReuseEvaluation var3);

   @Deprecated
   void onVideoSizeChanged(AnalyticsListener.EventTime var1, int var2, int var3, int var4, float var5);

   void onVideoSizeChanged(AnalyticsListener.EventTime var1, VideoSize var2);

   void onVolumeChanged(AnalyticsListener.EventTime var1, float var2);

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface EventFlags {
   }

   public static final class EventTime {
      public final MediaSource.MediaPeriodId currentMediaPeriodId;
      public final long currentPlaybackPositionMs;
      public final Timeline currentTimeline;
      public final int currentWindowIndex;
      public final long eventPlaybackPositionMs;
      public final MediaSource.MediaPeriodId mediaPeriodId;
      public final long realtimeMs;
      public final Timeline timeline;
      public final long totalBufferedDurationMs;
      public final int windowIndex;

      public EventTime(
         long var1,
         Timeline var3,
         int var4,
         MediaSource.MediaPeriodId var5,
         long var6,
         Timeline var8,
         int var9,
         MediaSource.MediaPeriodId var10,
         long var11,
         long var13
      ) {
         this.realtimeMs = var1;
         this.timeline = var3;
         this.windowIndex = var4;
         this.mediaPeriodId = var5;
         this.eventPlaybackPositionMs = var6;
         this.currentTimeline = var8;
         this.currentWindowIndex = var9;
         this.currentMediaPeriodId = var10;
         this.currentPlaybackPositionMs = var11;
         this.totalBufferedDurationMs = var13;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            var1 = var1;
            if (this.realtimeMs != var1.realtimeMs
               || this.windowIndex != var1.windowIndex
               || this.eventPlaybackPositionMs != var1.eventPlaybackPositionMs
               || this.currentWindowIndex != var1.currentWindowIndex
               || this.currentPlaybackPositionMs != var1.currentPlaybackPositionMs
               || this.totalBufferedDurationMs != var1.totalBufferedDurationMs
               || !Objects.equal(this.timeline, var1.timeline)
               || !Objects.equal(this.mediaPeriodId, var1.mediaPeriodId)
               || !Objects.equal(this.currentTimeline, var1.currentTimeline)
               || !Objects.equal(this.currentMediaPeriodId, var1.currentMediaPeriodId)) {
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
               this.realtimeMs,
               this.timeline,
               this.windowIndex,
               this.mediaPeriodId,
               this.eventPlaybackPositionMs,
               this.currentTimeline,
               this.currentWindowIndex,
               this.currentMediaPeriodId,
               this.currentPlaybackPositionMs,
               this.totalBufferedDurationMs
            }
         );
      }
   }

   public static final class Events {
      private final SparseArray<AnalyticsListener.EventTime> eventTimes;
      private final FlagSet flags;

      public Events(FlagSet var1, SparseArray<AnalyticsListener.EventTime> var2) {
         this.flags = var1;
         SparseArray var5 = new SparseArray(var1.size());

         for (int var3 = 0; var3 < var1.size(); var3++) {
            int var4 = var1.get(var3);
            var5.append(var4, (AnalyticsListener.EventTime)Assertions.checkNotNull((AnalyticsListener.EventTime)var2.get(var4)));
         }

         this.eventTimes = var5;
      }

      public boolean contains(int var1) {
         return this.flags.contains(var1);
      }

      public boolean containsAny(int... var1) {
         return this.flags.containsAny(var1);
      }

      public int get(int var1) {
         return this.flags.get(var1);
      }

      public AnalyticsListener.EventTime getEventTime(int var1) {
         return (AnalyticsListener.EventTime)Assertions.checkNotNull((AnalyticsListener.EventTime)this.eventTimes.get(var1));
      }

      public int size() {
         return this.flags.size();
      }
   }
}
