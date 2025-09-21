package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.TracksInfo;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.video.VideoSize;
import java.io.IOException;
import java.util.List;

// $VF: synthetic class
public final class AnalyticsListener$-CC {
   public static void $default$onAudioAttributesChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, AudioAttributes var2) {
   }

   public static void $default$onAudioCodecError(AnalyticsListener var0, AnalyticsListener.EventTime var1, Exception var2) {
   }

   @Deprecated
   public static void $default$onAudioDecoderInitialized(AnalyticsListener var0, AnalyticsListener.EventTime var1, String var2, long var3) {
   }

   public static void $default$onAudioDecoderInitialized(AnalyticsListener var0, AnalyticsListener.EventTime var1, String var2, long var3, long var5) {
   }

   public static void $default$onAudioDecoderReleased(AnalyticsListener var0, AnalyticsListener.EventTime var1, String var2) {
   }

   public static void $default$onAudioDisabled(AnalyticsListener var0, AnalyticsListener.EventTime var1, DecoderCounters var2) {
   }

   public static void $default$onAudioEnabled(AnalyticsListener var0, AnalyticsListener.EventTime var1, DecoderCounters var2) {
   }

   @Deprecated
   public static void $default$onAudioInputFormatChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, Format var2) {
   }

   public static void $default$onAudioInputFormatChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, Format var2, DecoderReuseEvaluation var3) {
   }

   public static void $default$onAudioPositionAdvancing(AnalyticsListener var0, AnalyticsListener.EventTime var1, long var2) {
   }

   public static void $default$onAudioSessionIdChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, int var2) {
   }

   public static void $default$onAudioSinkError(AnalyticsListener var0, AnalyticsListener.EventTime var1, Exception var2) {
   }

   public static void $default$onAudioUnderrun(AnalyticsListener var0, AnalyticsListener.EventTime var1, int var2, long var3, long var5) {
   }

   public static void $default$onAvailableCommandsChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, Player.Commands var2) {
   }

   public static void $default$onBandwidthEstimate(AnalyticsListener var0, AnalyticsListener.EventTime var1, int var2, long var3, long var5) {
   }

   public static void $default$onCues(AnalyticsListener.EventTime var0, List<Cue> var1, List var2) {
   }

   @Deprecated
   public static void $default$onDecoderDisabled(AnalyticsListener var0, AnalyticsListener.EventTime var1, int var2, DecoderCounters var3) {
   }

   @Deprecated
   public static void $default$onDecoderEnabled(AnalyticsListener var0, AnalyticsListener.EventTime var1, int var2, DecoderCounters var3) {
   }

   @Deprecated
   public static void $default$onDecoderInitialized(AnalyticsListener var0, AnalyticsListener.EventTime var1, int var2, String var3, long var4) {
   }

   @Deprecated
   public static void $default$onDecoderInputFormatChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, int var2, Format var3) {
   }

   public static void $default$onDeviceInfoChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, DeviceInfo var2) {
   }

   public static void $default$onDeviceVolumeChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, int var2, boolean var3) {
   }

   public static void $default$onDownstreamFormatChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, MediaLoadData var2) {
   }

   public static void $default$onDrmKeysLoaded(AnalyticsListener var0, AnalyticsListener.EventTime var1) {
   }

   public static void $default$onDrmKeysRemoved(AnalyticsListener var0, AnalyticsListener.EventTime var1) {
   }

   public static void $default$onDrmKeysRestored(AnalyticsListener var0, AnalyticsListener.EventTime var1) {
   }

   @Deprecated
   public static void $default$onDrmSessionAcquired(AnalyticsListener var0, AnalyticsListener.EventTime var1) {
   }

   public static void $default$onDrmSessionAcquired(AnalyticsListener var0, AnalyticsListener.EventTime var1, int var2) {
   }

   public static void $default$onDrmSessionManagerError(AnalyticsListener var0, AnalyticsListener.EventTime var1, Exception var2) {
   }

   public static void $default$onDrmSessionReleased(AnalyticsListener var0, AnalyticsListener.EventTime var1) {
   }

   public static void $default$onDroppedVideoFrames(AnalyticsListener var0, AnalyticsListener.EventTime var1, int var2, long var3) {
   }

   public static void $default$onEvents(AnalyticsListener var0, Player var1, AnalyticsListener.Events var2) {
   }

   public static void $default$onIsLoadingChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, boolean var2) {
   }

   public static void $default$onIsPlayingChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, boolean var2) {
   }

   public static void $default$onLoadCanceled(AnalyticsListener var0, AnalyticsListener.EventTime var1, LoadEventInfo var2, MediaLoadData var3) {
   }

   public static void $default$onLoadCompleted(AnalyticsListener var0, AnalyticsListener.EventTime var1, LoadEventInfo var2, MediaLoadData var3) {
   }

   public static void $default$onLoadError(
      AnalyticsListener var0, AnalyticsListener.EventTime var1, LoadEventInfo var2, MediaLoadData var3, IOException var4, boolean var5
   ) {
   }

   public static void $default$onLoadStarted(AnalyticsListener var0, AnalyticsListener.EventTime var1, LoadEventInfo var2, MediaLoadData var3) {
   }

   @Deprecated
   public static void $default$onLoadingChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, boolean var2) {
   }

   public static void $default$onMaxSeekToPreviousPositionChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, long var2) {
   }

   public static void $default$onMediaItemTransition(AnalyticsListener var0, AnalyticsListener.EventTime var1, MediaItem var2, int var3) {
   }

   public static void $default$onMediaMetadataChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, MediaMetadata var2) {
   }

   public static void $default$onMetadata(AnalyticsListener var0, AnalyticsListener.EventTime var1, Metadata var2) {
   }

   public static void $default$onPlayWhenReadyChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, boolean var2, int var3) {
   }

   public static void $default$onPlaybackParametersChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, PlaybackParameters var2) {
   }

   public static void $default$onPlaybackStateChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, int var2) {
   }

   public static void $default$onPlaybackSuppressionReasonChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, int var2) {
   }

   public static void $default$onPlayerError(AnalyticsListener var0, AnalyticsListener.EventTime var1, PlaybackException var2) {
   }

   public static void $default$onPlayerErrorChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, PlaybackException var2) {
   }

   public static void $default$onPlayerReleased(AnalyticsListener var0, AnalyticsListener.EventTime var1) {
   }

   @Deprecated
   public static void $default$onPlayerStateChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, boolean var2, int var3) {
   }

   public static void $default$onPlaylistMetadataChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, MediaMetadata var2) {
   }

   @Deprecated
   public static void $default$onPositionDiscontinuity(AnalyticsListener var0, AnalyticsListener.EventTime var1, int var2) {
   }

   public static void $default$onPositionDiscontinuity(
      AnalyticsListener var0, AnalyticsListener.EventTime var1, Player.PositionInfo var2, Player.PositionInfo var3, int var4
   ) {
   }

   public static void $default$onRenderedFirstFrame(AnalyticsListener var0, AnalyticsListener.EventTime var1, Object var2, long var3) {
   }

   public static void $default$onRepeatModeChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, int var2) {
   }

   public static void $default$onSeekBackIncrementChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, long var2) {
   }

   public static void $default$onSeekForwardIncrementChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, long var2) {
   }

   @Deprecated
   public static void $default$onSeekProcessed(AnalyticsListener var0, AnalyticsListener.EventTime var1) {
   }

   @Deprecated
   public static void $default$onSeekStarted(AnalyticsListener var0, AnalyticsListener.EventTime var1) {
   }

   public static void $default$onShuffleModeChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, boolean var2) {
   }

   public static void $default$onSkipSilenceEnabledChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, boolean var2) {
   }

   public static void $default$onSurfaceSizeChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, int var2, int var3) {
   }

   public static void $default$onTimelineChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, int var2) {
   }

   public static void $default$onTrackSelectionParametersChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, TrackSelectionParameters var2) {
   }

   @Deprecated
   public static void $default$onTracksChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, TrackGroupArray var2, TrackSelectionArray var3) {
   }

   public static void $default$onTracksInfoChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, TracksInfo var2) {
   }

   public static void $default$onUpstreamDiscarded(AnalyticsListener var0, AnalyticsListener.EventTime var1, MediaLoadData var2) {
   }

   public static void $default$onVideoCodecError(AnalyticsListener var0, AnalyticsListener.EventTime var1, Exception var2) {
   }

   @Deprecated
   public static void $default$onVideoDecoderInitialized(AnalyticsListener var0, AnalyticsListener.EventTime var1, String var2, long var3) {
   }

   public static void $default$onVideoDecoderInitialized(AnalyticsListener var0, AnalyticsListener.EventTime var1, String var2, long var3, long var5) {
   }

   public static void $default$onVideoDecoderReleased(AnalyticsListener var0, AnalyticsListener.EventTime var1, String var2) {
   }

   public static void $default$onVideoDisabled(AnalyticsListener var0, AnalyticsListener.EventTime var1, DecoderCounters var2) {
   }

   public static void $default$onVideoEnabled(AnalyticsListener var0, AnalyticsListener.EventTime var1, DecoderCounters var2) {
   }

   public static void $default$onVideoFrameProcessingOffset(AnalyticsListener var0, AnalyticsListener.EventTime var1, long var2, int var4) {
   }

   @Deprecated
   public static void $default$onVideoInputFormatChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, Format var2) {
   }

   public static void $default$onVideoInputFormatChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, Format var2, DecoderReuseEvaluation var3) {
   }

   @Deprecated
   public static void $default$onVideoSizeChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, int var2, int var3, int var4, float var5) {
   }

   public static void $default$onVideoSizeChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, VideoSize var2) {
   }

   public static void $default$onVolumeChanged(AnalyticsListener var0, AnalyticsListener.EventTime var1, float var2) {
   }
}
