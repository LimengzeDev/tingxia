package com.google.android.exoplayer2.analytics;

import android.os.Looper;
import android.util.SparseArray;
import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.ExoPlaybackException;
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
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.HandlerWrapper;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.exoplayer2.util.ListenerSet$Event;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.google.common.collect.ImmutableMap.Builder;
import java.io.IOException;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public class DefaultAnalyticsCollector implements AnalyticsCollector {
   private final Clock clock;
   private final SparseArray<AnalyticsListener.EventTime> eventTimes;
   private HandlerWrapper handler;
   private boolean isSeeking;
   private ListenerSet<AnalyticsListener> listeners;
   private final DefaultAnalyticsCollector.MediaPeriodQueueTracker mediaPeriodQueueTracker;
   private final Timeline.Period period;
   private Player player;
   private final Timeline.Window window;

   public DefaultAnalyticsCollector(Clock var1) {
      this.clock = (Clock)Assertions.checkNotNull(var1);
      this.listeners = new ListenerSet(Util.getCurrentOrMainLooper(), var1, DefaultAnalyticsCollector$$ExternalSyntheticLambda64.INSTANCE);
      Timeline.Period var2 = new Timeline.Period();
      this.period = var2;
      this.window = new Timeline.Window();
      this.mediaPeriodQueueTracker = new DefaultAnalyticsCollector.MediaPeriodQueueTracker(var2);
      this.eventTimes = new SparseArray();
   }

   private AnalyticsListener.EventTime generateEventTime(MediaSource.MediaPeriodId var1) {
      Assertions.checkNotNull(this.player);
      Timeline var4;
      if (var1 == null) {
         var4 = null;
      } else {
         var4 = this.mediaPeriodQueueTracker.getMediaPeriodIdTimeline(var1);
      }

      if (var1 != null && var4 != null) {
         return this.generateEventTime(var4, var4.getPeriodByUid(var1.periodUid, this.period).windowIndex, var1);
      } else {
         int var3 = this.player.getCurrentMediaItemIndex();
         Timeline var5 = this.player.getCurrentTimeline();
         boolean var2;
         if (var3 < var5.getWindowCount()) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            var5 = Timeline.EMPTY;
         }

         return this.generateEventTime(var5, var3, null);
      }
   }

   private AnalyticsListener.EventTime generateLoadingMediaPeriodEventTime() {
      return this.generateEventTime(this.mediaPeriodQueueTracker.getLoadingMediaPeriod());
   }

   private AnalyticsListener.EventTime generateMediaPeriodEventTime(int var1, MediaSource.MediaPeriodId var2) {
      Assertions.checkNotNull(this.player);
      boolean var3 = true;
      boolean var4 = true;
      if (var2 != null) {
         if (this.mediaPeriodQueueTracker.getMediaPeriodIdTimeline(var2) != null) {
            var3 = var4;
         } else {
            var3 = false;
         }

         AnalyticsListener.EventTime var6;
         if (var3) {
            var6 = this.generateEventTime(var2);
         } else {
            var6 = this.generateEventTime(Timeline.EMPTY, var1, var2);
         }

         return var6;
      } else {
         Timeline var5 = this.player.getCurrentTimeline();
         if (var1 >= var5.getWindowCount()) {
            var3 = false;
         }

         if (!var3) {
            var5 = Timeline.EMPTY;
         }

         return this.generateEventTime(var5, var1, null);
      }
   }

   private AnalyticsListener.EventTime generatePlayingMediaPeriodEventTime() {
      return this.generateEventTime(this.mediaPeriodQueueTracker.getPlayingMediaPeriod());
   }

   private AnalyticsListener.EventTime generateReadingMediaPeriodEventTime() {
      return this.generateEventTime(this.mediaPeriodQueueTracker.getReadingMediaPeriod());
   }

   private AnalyticsListener.EventTime getEventTimeForErrorEvent(PlaybackException var1) {
      if (var1 instanceof ExoPlaybackException) {
         ExoPlaybackException var2 = (ExoPlaybackException)var1;
         if (var2.mediaPeriodId != null) {
            return this.generateEventTime(new MediaSource.MediaPeriodId(var2.mediaPeriodId));
         }
      }

      return this.generateCurrentPlayerMediaPeriodEventTime();
   }

   private void releaseInternal() {
      AnalyticsListener.EventTime var1 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var1, 1028, new DefaultAnalyticsCollector$$ExternalSyntheticLambda66(var1));
      this.listeners.release();
   }

   @Override
   public void addListener(AnalyticsListener var1) {
      Assertions.checkNotNull(var1);
      this.listeners.add(var1);
   }

   protected final AnalyticsListener.EventTime generateCurrentPlayerMediaPeriodEventTime() {
      return this.generateEventTime(this.mediaPeriodQueueTracker.getCurrentPlayerMediaPeriod());
   }

   @RequiresNonNull({"player"})
   protected final AnalyticsListener.EventTime generateEventTime(Timeline var1, int var2, MediaSource.MediaPeriodId var3) {
      if (var1.isEmpty()) {
         var3 = null;
      }

      long var9 = this.clock.elapsedRealtime();
      boolean var6 = var1.equals(this.player.getCurrentTimeline());
      boolean var5 = true;
      boolean var4;
      if (var6 && var2 == this.player.getCurrentMediaItemIndex()) {
         var4 = true;
      } else {
         var4 = false;
      }

      long var7 = 0L;
      if (var3 != null && var3.isAd()) {
         if (var4 && this.player.getCurrentAdGroupIndex() == var3.adGroupIndex && this.player.getCurrentAdIndexInAdGroup() == var3.adIndexInAdGroup) {
            var4 = var5;
         } else {
            var4 = false;
         }

         if (var4) {
            var7 = this.player.getCurrentPosition();
         }
      } else if (var4) {
         var7 = this.player.getContentPosition();
      } else if (!var1.isEmpty()) {
         var7 = var1.getWindow(var2, this.window).getDefaultPositionMs();
      }

      MediaSource.MediaPeriodId var11 = this.mediaPeriodQueueTracker.getCurrentPlayerMediaPeriod();
      return new AnalyticsListener.EventTime(
         var9,
         var1,
         var2,
         var3,
         var7,
         this.player.getCurrentTimeline(),
         this.player.getCurrentMediaItemIndex(),
         var11,
         this.player.getCurrentPosition(),
         this.player.getTotalBufferedDuration()
      );
   }

   @Override
   public final void notifySeekStarted() {
      if (!this.isSeeking) {
         AnalyticsListener.EventTime var1 = this.generateCurrentPlayerMediaPeriodEventTime();
         this.isSeeking = true;
         this.sendEvent(var1, -1, new DefaultAnalyticsCollector$$ExternalSyntheticLambda0(var1));
      }
   }

   @Override
   public final void onAudioAttributesChanged(AudioAttributes var1) {
      AnalyticsListener.EventTime var2 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var2, 20, new DefaultAnalyticsCollector$$ExternalSyntheticLambda29(var2, var1));
   }

   @Override
   public final void onAudioCodecError(Exception var1) {
      AnalyticsListener.EventTime var2 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var2, 1029, new DefaultAnalyticsCollector$$ExternalSyntheticLambda46(var2, var1));
   }

   @Override
   public final void onAudioDecoderInitialized(String var1, long var2, long var4) {
      AnalyticsListener.EventTime var6 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var6, 1008, new DefaultAnalyticsCollector$$ExternalSyntheticLambda53(var6, var1, var4, var2));
   }

   @Override
   public final void onAudioDecoderReleased(String var1) {
      AnalyticsListener.EventTime var2 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var2, 1012, new DefaultAnalyticsCollector$$ExternalSyntheticLambda51(var2, var1));
   }

   @Override
   public final void onAudioDisabled(DecoderCounters var1) {
      AnalyticsListener.EventTime var2 = this.generatePlayingMediaPeriodEventTime();
      this.sendEvent(var2, 1013, new DefaultAnalyticsCollector$$ExternalSyntheticLambda30(var2, var1));
   }

   @Override
   public final void onAudioEnabled(DecoderCounters var1) {
      AnalyticsListener.EventTime var2 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var2, 1007, new DefaultAnalyticsCollector$$ExternalSyntheticLambda31(var2, var1));
   }

   @Override
   public final void onAudioInputFormatChanged(Format var1, DecoderReuseEvaluation var2) {
      AnalyticsListener.EventTime var3 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var3, 1009, new DefaultAnalyticsCollector$$ExternalSyntheticLambda18(var3, var1, var2));
   }

   @Override
   public final void onAudioPositionAdvancing(long var1) {
      AnalyticsListener.EventTime var3 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var3, 1010, new DefaultAnalyticsCollector$$ExternalSyntheticLambda12(var3, var1));
   }

   @Override
   public final void onAudioSessionIdChanged(int var1) {
      AnalyticsListener.EventTime var2 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var2, 21, new DefaultAnalyticsCollector$$ExternalSyntheticLambda68(var2, var1));
   }

   @Override
   public final void onAudioSinkError(Exception var1) {
      AnalyticsListener.EventTime var2 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var2, 1014, new DefaultAnalyticsCollector$$ExternalSyntheticLambda47(var2, var1));
   }

   @Override
   public final void onAudioUnderrun(int var1, long var2, long var4) {
      AnalyticsListener.EventTime var6 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var6, 1011, new DefaultAnalyticsCollector$$ExternalSyntheticLambda7(var6, var1, var2, var4));
   }

   @Override
   public void onAvailableCommandsChanged(Player.Commands var1) {
      AnalyticsListener.EventTime var2 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var2, 13, new DefaultAnalyticsCollector$$ExternalSyntheticLambda27(var2, var1));
   }

   @Override
   public final void onBandwidthSample(int var1, long var2, long var4) {
      AnalyticsListener.EventTime var6 = this.generateLoadingMediaPeriodEventTime();
      this.sendEvent(var6, 1006, new DefaultAnalyticsCollector$$ExternalSyntheticLambda8(var6, var1, var2, var4));
   }

   @Override
   public void onCues(List<Cue> var1) {
      AnalyticsListener.EventTime var2 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var2, 27, new DefaultAnalyticsCollector$$ExternalSyntheticLambda56(var2, var1));
   }

   @Override
   public void onDeviceInfoChanged(DeviceInfo var1) {
      AnalyticsListener.EventTime var2 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var2, 29, new DefaultAnalyticsCollector$$ExternalSyntheticLambda17(var2, var1));
   }

   @Override
   public void onDeviceVolumeChanged(int var1, boolean var2) {
      AnalyticsListener.EventTime var3 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var3, 30, new DefaultAnalyticsCollector$$ExternalSyntheticLambda10(var3, var1, var2));
   }

   @Override
   public final void onDownstreamFormatChanged(int var1, MediaSource.MediaPeriodId var2, MediaLoadData var3) {
      AnalyticsListener.EventTime var4 = this.generateMediaPeriodEventTime(var1, var2);
      this.sendEvent(var4, 1004, new DefaultAnalyticsCollector$$ExternalSyntheticLambda40(var4, var3));
   }

   @Override
   public final void onDrmKeysLoaded(int var1, MediaSource.MediaPeriodId var2) {
      AnalyticsListener.EventTime var3 = this.generateMediaPeriodEventTime(var1, var2);
      this.sendEvent(var3, 1023, new DefaultAnalyticsCollector$$ExternalSyntheticLambda11(var3));
   }

   @Override
   public final void onDrmKeysRemoved(int var1, MediaSource.MediaPeriodId var2) {
      AnalyticsListener.EventTime var3 = this.generateMediaPeriodEventTime(var1, var2);
      this.sendEvent(var3, 1026, new DefaultAnalyticsCollector$$ExternalSyntheticLambda22(var3));
   }

   @Override
   public final void onDrmKeysRestored(int var1, MediaSource.MediaPeriodId var2) {
      AnalyticsListener.EventTime var3 = this.generateMediaPeriodEventTime(var1, var2);
      this.sendEvent(var3, 1025, new DefaultAnalyticsCollector$$ExternalSyntheticLambda33(var3));
   }

   @Override
   public final void onDrmSessionAcquired(int var1, MediaSource.MediaPeriodId var2, int var3) {
      AnalyticsListener.EventTime var4 = this.generateMediaPeriodEventTime(var1, var2);
      this.sendEvent(var4, 1022, new DefaultAnalyticsCollector$$ExternalSyntheticLambda69(var4, var3));
   }

   @Override
   public final void onDrmSessionManagerError(int var1, MediaSource.MediaPeriodId var2, Exception var3) {
      AnalyticsListener.EventTime var4 = this.generateMediaPeriodEventTime(var1, var2);
      this.sendEvent(var4, 1024, new DefaultAnalyticsCollector$$ExternalSyntheticLambda48(var4, var3));
   }

   @Override
   public final void onDrmSessionReleased(int var1, MediaSource.MediaPeriodId var2) {
      AnalyticsListener.EventTime var3 = this.generateMediaPeriodEventTime(var1, var2);
      this.sendEvent(var3, 1027, new DefaultAnalyticsCollector$$ExternalSyntheticLambda44(var3));
   }

   @Override
   public final void onDroppedFrames(int var1, long var2) {
      AnalyticsListener.EventTime var4 = this.generatePlayingMediaPeriodEventTime();
      this.sendEvent(var4, 1018, new DefaultAnalyticsCollector$$ExternalSyntheticLambda6(var4, var1, var2));
   }

   @Override
   public void onEvents(Player var1, Player.Events var2) {
   }

   @Override
   public final void onIsLoadingChanged(boolean var1) {
      AnalyticsListener.EventTime var2 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var2, 3, new DefaultAnalyticsCollector$$ExternalSyntheticLambda57(var2, var1));
   }

   @Override
   public void onIsPlayingChanged(boolean var1) {
      AnalyticsListener.EventTime var2 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var2, 7, new DefaultAnalyticsCollector$$ExternalSyntheticLambda58(var2, var1));
   }

   @Override
   public final void onLoadCanceled(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4) {
      AnalyticsListener.EventTime var5 = this.generateMediaPeriodEventTime(var1, var2);
      this.sendEvent(var5, 1002, new DefaultAnalyticsCollector$$ExternalSyntheticLambda36(var5, var3, var4));
   }

   @Override
   public final void onLoadCompleted(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4) {
      AnalyticsListener.EventTime var5 = this.generateMediaPeriodEventTime(var1, var2);
      this.sendEvent(var5, 1001, new DefaultAnalyticsCollector$$ExternalSyntheticLambda37(var5, var3, var4));
   }

   @Override
   public final void onLoadError(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4, IOException var5, boolean var6) {
      AnalyticsListener.EventTime var7 = this.generateMediaPeriodEventTime(var1, var2);
      this.sendEvent(var7, 1003, new DefaultAnalyticsCollector$$ExternalSyntheticLambda39(var7, var3, var4, var5, var6));
   }

   @Override
   public final void onLoadStarted(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4) {
      AnalyticsListener.EventTime var5 = this.generateMediaPeriodEventTime(var1, var2);
      this.sendEvent(var5, 1000, new DefaultAnalyticsCollector$$ExternalSyntheticLambda38(var5, var3, var4));
   }

   @Override
   public void onLoadingChanged(boolean var1) {
   }

   @Override
   public void onMaxSeekToPreviousPositionChanged(long var1) {
      AnalyticsListener.EventTime var3 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var3, 18, new DefaultAnalyticsCollector$$ExternalSyntheticLambda13(var3, var1));
   }

   @Override
   public final void onMediaItemTransition(MediaItem var1, int var2) {
      AnalyticsListener.EventTime var3 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var3, 1, new DefaultAnalyticsCollector$$ExternalSyntheticLambda20(var3, var1, var2));
   }

   @Override
   public void onMediaMetadataChanged(MediaMetadata var1) {
      AnalyticsListener.EventTime var2 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var2, 14, new DefaultAnalyticsCollector$$ExternalSyntheticLambda21(var2, var1));
   }

   @Override
   public final void onMetadata(Metadata var1) {
      AnalyticsListener.EventTime var2 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var2, 28, new DefaultAnalyticsCollector$$ExternalSyntheticLambda35(var2, var1));
   }

   @Override
   public final void onPlayWhenReadyChanged(boolean var1, int var2) {
      AnalyticsListener.EventTime var3 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var3, 5, new DefaultAnalyticsCollector$$ExternalSyntheticLambda61(var3, var1, var2));
   }

   @Override
   public final void onPlaybackParametersChanged(PlaybackParameters var1) {
      AnalyticsListener.EventTime var2 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var2, 12, new DefaultAnalyticsCollector$$ExternalSyntheticLambda26(var2, var1));
   }

   @Override
   public final void onPlaybackStateChanged(int var1) {
      AnalyticsListener.EventTime var2 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var2, 4, new DefaultAnalyticsCollector$$ExternalSyntheticLambda1(var2, var1));
   }

   @Override
   public final void onPlaybackSuppressionReasonChanged(int var1) {
      AnalyticsListener.EventTime var2 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var2, 6, new DefaultAnalyticsCollector$$ExternalSyntheticLambda2(var2, var1));
   }

   @Override
   public final void onPlayerError(PlaybackException var1) {
      AnalyticsListener.EventTime var2 = this.getEventTimeForErrorEvent(var1);
      this.sendEvent(var2, 10, new DefaultAnalyticsCollector$$ExternalSyntheticLambda24(var2, var1));
   }

   @Override
   public void onPlayerErrorChanged(PlaybackException var1) {
      AnalyticsListener.EventTime var2 = this.getEventTimeForErrorEvent(var1);
      this.sendEvent(var2, 10, new DefaultAnalyticsCollector$$ExternalSyntheticLambda25(var2, var1));
   }

   @Override
   public final void onPlayerStateChanged(boolean var1, int var2) {
      AnalyticsListener.EventTime var3 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var3, -1, new DefaultAnalyticsCollector$$ExternalSyntheticLambda62(var3, var1, var2));
   }

   @Override
   public void onPlaylistMetadataChanged(MediaMetadata var1) {
      AnalyticsListener.EventTime var2 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var2, 15, new DefaultAnalyticsCollector$$ExternalSyntheticLambda23(var2, var1));
   }

   @Override
   public void onPositionDiscontinuity(int var1) {
   }

   @Override
   public final void onPositionDiscontinuity(Player.PositionInfo var1, Player.PositionInfo var2, int var3) {
      if (var3 == 1) {
         this.isSeeking = false;
      }

      this.mediaPeriodQueueTracker.onPositionDiscontinuity((Player)Assertions.checkNotNull(this.player));
      AnalyticsListener.EventTime var4 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var4, 11, new DefaultAnalyticsCollector$$ExternalSyntheticLambda9(var4, var3, var1, var2));
   }

   @Override
   public void onRenderedFirstFrame() {
   }

   @Override
   public final void onRenderedFirstFrame(Object var1, long var2) {
      AnalyticsListener.EventTime var4 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var4, 26, new DefaultAnalyticsCollector$$ExternalSyntheticLambda50(var4, var1, var2));
   }

   @Override
   public final void onRepeatModeChanged(int var1) {
      AnalyticsListener.EventTime var2 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var2, 8, new DefaultAnalyticsCollector$$ExternalSyntheticLambda3(var2, var1));
   }

   @Override
   public void onSeekBackIncrementChanged(long var1) {
      AnalyticsListener.EventTime var3 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var3, 16, new DefaultAnalyticsCollector$$ExternalSyntheticLambda14(var3, var1));
   }

   @Override
   public void onSeekForwardIncrementChanged(long var1) {
      AnalyticsListener.EventTime var3 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var3, 17, new DefaultAnalyticsCollector$$ExternalSyntheticLambda15(var3, var1));
   }

   @Override
   public final void onSeekProcessed() {
      AnalyticsListener.EventTime var1 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var1, -1, new DefaultAnalyticsCollector$$ExternalSyntheticLambda55(var1));
   }

   @Override
   public final void onShuffleModeEnabledChanged(boolean var1) {
      AnalyticsListener.EventTime var2 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var2, 9, new DefaultAnalyticsCollector$$ExternalSyntheticLambda59(var2, var1));
   }

   @Override
   public final void onSkipSilenceEnabledChanged(boolean var1) {
      AnalyticsListener.EventTime var2 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var2, 23, new DefaultAnalyticsCollector$$ExternalSyntheticLambda60(var2, var1));
   }

   @Override
   public final void onSurfaceSizeChanged(int var1, int var2) {
      AnalyticsListener.EventTime var3 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var3, 24, new DefaultAnalyticsCollector$$ExternalSyntheticLambda5(var3, var1, var2));
   }

   @Override
   public final void onTimelineChanged(Timeline var1, int var2) {
      this.mediaPeriodQueueTracker.onTimelineChanged((Player)Assertions.checkNotNull(this.player));
      AnalyticsListener.EventTime var3 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var3, 0, new DefaultAnalyticsCollector$$ExternalSyntheticLambda4(var3, var2));
   }

   @Override
   public void onTrackSelectionParametersChanged(TrackSelectionParameters var1) {
      AnalyticsListener.EventTime var2 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var2, 19, new DefaultAnalyticsCollector$$ExternalSyntheticLambda43(var2, var1));
   }

   @Override
   public final void onTracksChanged(TrackGroupArray var1, TrackSelectionArray var2) {
      AnalyticsListener.EventTime var3 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var3, 2, new DefaultAnalyticsCollector$$ExternalSyntheticLambda42(var3, var1, var2));
   }

   @Override
   public void onTracksInfoChanged(TracksInfo var1) {
      AnalyticsListener.EventTime var2 = this.generateCurrentPlayerMediaPeriodEventTime();
      this.sendEvent(var2, 2, new DefaultAnalyticsCollector$$ExternalSyntheticLambda28(var2, var1));
   }

   @Override
   public final void onUpstreamDiscarded(int var1, MediaSource.MediaPeriodId var2, MediaLoadData var3) {
      AnalyticsListener.EventTime var4 = this.generateMediaPeriodEventTime(var1, var2);
      this.sendEvent(var4, 1005, new DefaultAnalyticsCollector$$ExternalSyntheticLambda41(var4, var3));
   }

   @Override
   public final void onVideoCodecError(Exception var1) {
      AnalyticsListener.EventTime var2 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var2, 1030, new DefaultAnalyticsCollector$$ExternalSyntheticLambda49(var2, var1));
   }

   @Override
   public final void onVideoDecoderInitialized(String var1, long var2, long var4) {
      AnalyticsListener.EventTime var6 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var6, 1016, new DefaultAnalyticsCollector$$ExternalSyntheticLambda54(var6, var1, var4, var2));
   }

   @Override
   public final void onVideoDecoderReleased(String var1) {
      AnalyticsListener.EventTime var2 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var2, 1019, new DefaultAnalyticsCollector$$ExternalSyntheticLambda52(var2, var1));
   }

   @Override
   public final void onVideoDisabled(DecoderCounters var1) {
      AnalyticsListener.EventTime var2 = this.generatePlayingMediaPeriodEventTime();
      this.sendEvent(var2, 1020, new DefaultAnalyticsCollector$$ExternalSyntheticLambda32(var2, var1));
   }

   @Override
   public final void onVideoEnabled(DecoderCounters var1) {
      AnalyticsListener.EventTime var2 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var2, 1015, new DefaultAnalyticsCollector$$ExternalSyntheticLambda34(var2, var1));
   }

   @Override
   public final void onVideoFrameProcessingOffset(long var1, int var3) {
      AnalyticsListener.EventTime var4 = this.generatePlayingMediaPeriodEventTime();
      this.sendEvent(var4, 1021, new DefaultAnalyticsCollector$$ExternalSyntheticLambda16(var4, var1, var3));
   }

   @Override
   public final void onVideoInputFormatChanged(Format var1, DecoderReuseEvaluation var2) {
      AnalyticsListener.EventTime var3 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var3, 1017, new DefaultAnalyticsCollector$$ExternalSyntheticLambda19(var3, var1, var2));
   }

   @Override
   public final void onVideoSizeChanged(VideoSize var1) {
      AnalyticsListener.EventTime var2 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var2, 25, new DefaultAnalyticsCollector$$ExternalSyntheticLambda45(var2, var1));
   }

   @Override
   public final void onVolumeChanged(float var1) {
      AnalyticsListener.EventTime var2 = this.generateReadingMediaPeriodEventTime();
      this.sendEvent(var2, 22, new DefaultAnalyticsCollector$$ExternalSyntheticLambda67(var2, var1));
   }

   @Override
   public void release() {
      ((HandlerWrapper)Assertions.checkStateNotNull(this.handler)).post(new DefaultAnalyticsCollector$$ExternalSyntheticLambda65(this));
   }

   @Override
   public void removeListener(AnalyticsListener var1) {
      this.listeners.remove(var1);
   }

   protected final void sendEvent(AnalyticsListener.EventTime var1, int var2, ListenerSet$Event<AnalyticsListener> var3) {
      this.eventTimes.put(var2, var1);
      this.listeners.sendEvent(var2, var3);
   }

   @Override
   public void setPlayer(Player var1, Looper var2) {
      boolean var3;
      if (this.player != null && !this.mediaPeriodQueueTracker.mediaPeriodQueue.isEmpty()) {
         var3 = false;
      } else {
         var3 = true;
      }

      Assertions.checkState(var3);
      this.player = (Player)Assertions.checkNotNull(var1);
      this.handler = this.clock.createHandler(var2, null);
      this.listeners = this.listeners.copy(var2, new DefaultAnalyticsCollector$$ExternalSyntheticLambda63(this, var1));
   }

   @Override
   public final void updateMediaPeriodQueueInfo(List<MediaSource.MediaPeriodId> var1, MediaSource.MediaPeriodId var2) {
      this.mediaPeriodQueueTracker.onQueueUpdated(var1, var2, (Player)Assertions.checkNotNull(this.player));
   }

   private static final class MediaPeriodQueueTracker {
      private MediaSource.MediaPeriodId currentPlayerMediaPeriod;
      private ImmutableList<MediaSource.MediaPeriodId> mediaPeriodQueue;
      private ImmutableMap<MediaSource.MediaPeriodId, Timeline> mediaPeriodTimelines;
      private final Timeline.Period period;
      private MediaSource.MediaPeriodId playingMediaPeriod;
      private MediaSource.MediaPeriodId readingMediaPeriod;

      public MediaPeriodQueueTracker(Timeline.Period var1) {
         this.period = var1;
         this.mediaPeriodQueue = ImmutableList.of();
         this.mediaPeriodTimelines = ImmutableMap.of();
      }

      private void addTimelineForMediaPeriodId(Builder<MediaSource.MediaPeriodId, Timeline> var1, MediaSource.MediaPeriodId var2, Timeline var3) {
         if (var2 != null) {
            if (var3.getIndexOfPeriod(var2.periodUid) != -1) {
               var1.put(var2, var3);
            } else {
               var3 = (Timeline)this.mediaPeriodTimelines.get(var2);
               if (var3 != null) {
                  var1.put(var2, var3);
               }
            }
         }
      }

      private static MediaSource.MediaPeriodId findCurrentPlayerMediaPeriodInQueue(
         Player var0, ImmutableList<MediaSource.MediaPeriodId> var1, MediaSource.MediaPeriodId var2, Timeline.Period var3
      ) {
         Timeline var7 = var0.getCurrentTimeline();
         int var4 = var0.getCurrentPeriodIndex();
         Object var6;
         if (var7.isEmpty()) {
            var6 = null;
         } else {
            var6 = var7.getUidOfPeriod(var4);
         }

         if (!var0.isPlayingAd() && !var7.isEmpty()) {
            var4 = var7.getPeriod(var4, var3).getAdGroupIndexAfterPositionUs(Util.msToUs(var0.getCurrentPosition()) - var3.getPositionInWindowUs());
         } else {
            var4 = -1;
         }

         for (int var5 = 0; var5 < var1.size(); var5++) {
            MediaSource.MediaPeriodId var8 = (MediaSource.MediaPeriodId)var1.get(var5);
            if (isMatchingMediaPeriod(var8, var6, var0.isPlayingAd(), var0.getCurrentAdGroupIndex(), var0.getCurrentAdIndexInAdGroup(), var4)) {
               return var8;
            }
         }

         return var1.isEmpty()
               && var2 != null
               && isMatchingMediaPeriod(var2, var6, var0.isPlayingAd(), var0.getCurrentAdGroupIndex(), var0.getCurrentAdIndexInAdGroup(), var4)
            ? var2
            : null;
      }

      private static boolean isMatchingMediaPeriod(MediaSource.MediaPeriodId var0, Object var1, boolean var2, int var3, int var4, int var5) {
         boolean var6 = var0.periodUid.equals(var1);
         boolean var7 = false;
         if (!var6) {
            return false;
         } else {
            if (!var2 || var0.adGroupIndex != var3 || var0.adIndexInAdGroup != var4) {
               if (var2) {
                  return var7;
               }

               if (var0.adGroupIndex != -1) {
                  return var7;
               }

               if (var0.nextAdGroupIndex != var5) {
                  return var7;
               }
            }

            return true;
         }
      }

      private void updateMediaPeriodTimelines(Timeline var1) {
         Builder var3 = ImmutableMap.builder();
         if (this.mediaPeriodQueue.isEmpty()) {
            this.addTimelineForMediaPeriodId(var3, this.playingMediaPeriod, var1);
            if (!Objects.equal(this.readingMediaPeriod, this.playingMediaPeriod)) {
               this.addTimelineForMediaPeriodId(var3, this.readingMediaPeriod, var1);
            }

            if (!Objects.equal(this.currentPlayerMediaPeriod, this.playingMediaPeriod)
               && !Objects.equal(this.currentPlayerMediaPeriod, this.readingMediaPeriod)) {
               this.addTimelineForMediaPeriodId(var3, this.currentPlayerMediaPeriod, var1);
            }
         } else {
            for (int var2 = 0; var2 < this.mediaPeriodQueue.size(); var2++) {
               this.addTimelineForMediaPeriodId(var3, (MediaSource.MediaPeriodId)this.mediaPeriodQueue.get(var2), var1);
            }

            if (!this.mediaPeriodQueue.contains(this.currentPlayerMediaPeriod)) {
               this.addTimelineForMediaPeriodId(var3, this.currentPlayerMediaPeriod, var1);
            }
         }

         this.mediaPeriodTimelines = var3.buildOrThrow();
      }

      public MediaSource.MediaPeriodId getCurrentPlayerMediaPeriod() {
         return this.currentPlayerMediaPeriod;
      }

      public MediaSource.MediaPeriodId getLoadingMediaPeriod() {
         MediaSource.MediaPeriodId var1;
         if (this.mediaPeriodQueue.isEmpty()) {
            var1 = null;
         } else {
            var1 = (MediaSource.MediaPeriodId)Iterables.getLast(this.mediaPeriodQueue);
         }

         return var1;
      }

      public Timeline getMediaPeriodIdTimeline(MediaSource.MediaPeriodId var1) {
         return (Timeline)this.mediaPeriodTimelines.get(var1);
      }

      public MediaSource.MediaPeriodId getPlayingMediaPeriod() {
         return this.playingMediaPeriod;
      }

      public MediaSource.MediaPeriodId getReadingMediaPeriod() {
         return this.readingMediaPeriod;
      }

      public void onPositionDiscontinuity(Player var1) {
         this.currentPlayerMediaPeriod = findCurrentPlayerMediaPeriodInQueue(var1, this.mediaPeriodQueue, this.playingMediaPeriod, this.period);
      }

      public void onQueueUpdated(List<MediaSource.MediaPeriodId> var1, MediaSource.MediaPeriodId var2, Player var3) {
         this.mediaPeriodQueue = ImmutableList.copyOf(var1);
         if (!var1.isEmpty()) {
            this.playingMediaPeriod = (MediaSource.MediaPeriodId)var1.get(0);
            this.readingMediaPeriod = (MediaSource.MediaPeriodId)Assertions.checkNotNull(var2);
         }

         if (this.currentPlayerMediaPeriod == null) {
            this.currentPlayerMediaPeriod = findCurrentPlayerMediaPeriodInQueue(var3, this.mediaPeriodQueue, this.playingMediaPeriod, this.period);
         }

         this.updateMediaPeriodTimelines(var3.getCurrentTimeline());
      }

      public void onTimelineChanged(Player var1) {
         this.currentPlayerMediaPeriod = findCurrentPlayerMediaPeriodInQueue(var1, this.mediaPeriodQueue, this.playingMediaPeriod, this.period);
         this.updateMediaPeriodTimelines(var1.getCurrentTimeline());
      }
   }
}
