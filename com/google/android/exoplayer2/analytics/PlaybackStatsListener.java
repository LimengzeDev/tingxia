package com.google.android.exoplayer2.analytics;

import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.TracksInfo;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoSize;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class PlaybackStatsListener implements AnalyticsListener, PlaybackSessionManager.Listener {
   private Format audioFormat;
   private long bandwidthBytes;
   private long bandwidthTimeMs;
   private final PlaybackStatsListener.Callback callback;
   private long discontinuityFromPositionMs;
   private String discontinuityFromSession;
   private int discontinuityReason;
   private int droppedFrames;
   private PlaybackStats finishedPlaybackStats;
   private final boolean keepHistory;
   private Exception nonFatalException;
   private final Timeline.Period period;
   private final Map<String, PlaybackStatsListener.PlaybackStatsTracker> playbackStatsTrackers;
   private final PlaybackSessionManager sessionManager;
   private final Map<String, AnalyticsListener.EventTime> sessionStartEventTimes;
   private Format videoFormat;
   private VideoSize videoSize;

   public PlaybackStatsListener(boolean var1, PlaybackStatsListener.Callback var2) {
      this.callback = var2;
      this.keepHistory = var1;
      DefaultPlaybackSessionManager var3 = new DefaultPlaybackSessionManager();
      this.sessionManager = var3;
      this.playbackStatsTrackers = new HashMap<>();
      this.sessionStartEventTimes = new HashMap<>();
      this.finishedPlaybackStats = PlaybackStats.EMPTY;
      this.period = new Timeline.Period();
      this.videoSize = VideoSize.UNKNOWN;
      var3.setListener(this);
   }

   private Pair<AnalyticsListener.EventTime, Boolean> findBestEventTime(AnalyticsListener.Events var1, String var2) {
      int var3 = 0;
      AnalyticsListener.EventTime var11 = null;
      boolean var4 = false;

      while (var3 < var1.size()) {
         boolean var5;
         AnalyticsListener.EventTime var12;
         label37: {
            AnalyticsListener.EventTime var13 = var1.getEventTime(var1.get(var3));
            boolean var6 = this.sessionManager.belongsToSession(var13, var2);
            if (var11 != null && (!var6 || var4)) {
               var5 = var4;
               var12 = var11;
               if (var6 != var4) {
                  break label37;
               }

               var5 = var4;
               var12 = var11;
               if (var13.realtimeMs <= var11.realtimeMs) {
                  break label37;
               }
            }

            var12 = var13;
            var5 = var6;
         }

         var3++;
         var4 = var5;
         var11 = var12;
      }

      Assertions.checkNotNull(var11);
      boolean var15 = var4;
      AnalyticsListener.EventTime var14 = var11;
      if (!var4) {
         var15 = var4;
         var14 = var11;
         if (var11.mediaPeriodId != null) {
            var15 = var4;
            var14 = var11;
            if (var11.mediaPeriodId.isAd()) {
               long var9 = var11.timeline.getPeriodByUid(var11.mediaPeriodId.periodUid, this.period).getAdGroupTimeUs(var11.mediaPeriodId.adGroupIndex);
               long var7 = var9;
               if (var9 == Long.MIN_VALUE) {
                  var7 = this.period.durationUs;
               }

               var9 = this.period.getPositionInWindowUs();
               var14 = new AnalyticsListener.EventTime(
                  var11.realtimeMs,
                  var11.timeline,
                  var11.windowIndex,
                  new MediaSource.MediaPeriodId(var11.mediaPeriodId.periodUid, var11.mediaPeriodId.windowSequenceNumber, var11.mediaPeriodId.adGroupIndex),
                  Util.usToMs(var7 + var9),
                  var11.timeline,
                  var11.currentWindowIndex,
                  var11.currentMediaPeriodId,
                  var11.currentPlaybackPositionMs,
                  var11.totalBufferedDurationMs
               );
               var15 = this.sessionManager.belongsToSession(var14, var2);
            }
         }
      }

      return Pair.create(var14, var15);
   }

   private boolean hasEvent(AnalyticsListener.Events var1, String var2, int var3) {
      boolean var4;
      if (var1.contains(var3) && this.sessionManager.belongsToSession(var1.getEventTime(var3), var2)) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   private void maybeAddSessions(AnalyticsListener.Events var1) {
      for (int var2 = 0; var2 < var1.size(); var2++) {
         int var3 = var1.get(var2);
         AnalyticsListener.EventTime var4 = var1.getEventTime(var3);
         if (var3 == 0) {
            this.sessionManager.updateSessionsWithTimelineChange(var4);
         } else if (var3 == 11) {
            this.sessionManager.updateSessionsWithDiscontinuity(var4, this.discontinuityReason);
         } else {
            this.sessionManager.updateSessions(var4);
         }
      }
   }

   public PlaybackStats getCombinedPlaybackStats() {
      int var2 = this.playbackStatsTrackers.size();
      int var1 = 1;
      PlaybackStats[] var3 = new PlaybackStats[var2 + 1];
      var3[0] = this.finishedPlaybackStats;

      for (Iterator var4 = this.playbackStatsTrackers.values().iterator(); var4.hasNext(); var1++) {
         var3[var1] = ((PlaybackStatsListener.PlaybackStatsTracker)var4.next()).build(false);
      }

      return PlaybackStats.merge(var3);
   }

   public PlaybackStats getPlaybackStats() {
      String var1 = this.sessionManager.getActiveSessionId();
      Object var2 = null;
      PlaybackStatsListener.PlaybackStatsTracker var3;
      if (var1 == null) {
         var3 = null;
      } else {
         var3 = this.playbackStatsTrackers.get(var1);
      }

      PlaybackStats var4;
      if (var3 == null) {
         var4 = (PlaybackStats)var2;
      } else {
         var4 = var3.build(false);
      }

      return var4;
   }

   @Override
   public void onAdPlaybackStarted(AnalyticsListener.EventTime var1, String var2, String var3) {
      ((PlaybackStatsListener.PlaybackStatsTracker)Assertions.checkNotNull(this.playbackStatsTrackers.get(var2))).onInterruptedByAd();
   }

   @Override
   public void onBandwidthEstimate(AnalyticsListener.EventTime var1, int var2, long var3, long var5) {
      this.bandwidthTimeMs = (long)var2;
      this.bandwidthBytes = var3;
   }

   @Override
   public void onDownstreamFormatChanged(AnalyticsListener.EventTime var1, MediaLoadData var2) {
      if (var2.trackType == 2 || var2.trackType == 0) {
         this.videoFormat = var2.trackFormat;
      } else if (var2.trackType == 1) {
         this.audioFormat = var2.trackFormat;
      }
   }

   @Override
   public void onDrmSessionManagerError(AnalyticsListener.EventTime var1, Exception var2) {
      this.nonFatalException = var2;
   }

   @Override
   public void onDroppedVideoFrames(AnalyticsListener.EventTime var1, int var2, long var3) {
      this.droppedFrames = var2;
   }

   @Override
   public void onEvents(Player var1, AnalyticsListener.Events var2) {
      if (var2.size() != 0) {
         this.maybeAddSessions(var2);

         for (String var21 : this.playbackStatsTrackers.keySet()) {
            Pair var20 = this.findBestEventTime(var2, var21);
            PlaybackStatsListener.PlaybackStatsTracker var27 = this.playbackStatsTrackers.get(var21);
            boolean var6 = this.hasEvent(var2, var21, 11);
            boolean var10 = this.hasEvent(var2, var21, 1018);
            boolean var12 = this.hasEvent(var2, var21, 1011);
            boolean var13 = this.hasEvent(var2, var21, 1000);
            boolean var8 = this.hasEvent(var2, var21, 10);
            boolean var3;
            if (!this.hasEvent(var2, var21, 1003) && !this.hasEvent(var2, var21, 1024)) {
               var3 = false;
            } else {
               var3 = true;
            }

            boolean var7 = this.hasEvent(var2, var21, 1006);
            boolean var9 = this.hasEvent(var2, var21, 1004);
            boolean var5 = this.hasEvent(var2, var21, 25);
            AnalyticsListener.EventTime var26 = (AnalyticsListener.EventTime)var20.first;
            boolean var11 = (Boolean)var20.second;
            long var14;
            if (var21.equals(this.discontinuityFromSession)) {
               var14 = this.discontinuityFromPositionMs;
            } else {
               var14 = -9223372036854775807L;
            }

            int var4;
            if (var10) {
               var4 = this.droppedFrames;
            } else {
               var4 = 0;
            }

            PlaybackException var28;
            if (var8) {
               var28 = var1.getPlayerError();
            } else {
               var28 = null;
            }

            Exception var29;
            if (var3) {
               var29 = this.nonFatalException;
            } else {
               var29 = null;
            }

            long var16;
            if (var7) {
               var16 = this.bandwidthTimeMs;
            } else {
               var16 = 0L;
            }

            long var18;
            if (var7) {
               var18 = this.bandwidthBytes;
            } else {
               var18 = 0L;
            }

            Format var22;
            if (var9) {
               var22 = this.videoFormat;
            } else {
               var22 = null;
            }

            Format var23;
            if (var9) {
               var23 = this.audioFormat;
            } else {
               var23 = null;
            }

            VideoSize var24;
            if (var5) {
               var24 = this.videoSize;
            } else {
               var24 = null;
            }

            var27.onEvents(var1, var26, var11, var14, var6, var4, var12, var13, var28, var29, var16, var18, var22, var23, var24);
         }

         this.videoFormat = null;
         this.audioFormat = null;
         this.discontinuityFromSession = null;
         if (var2.contains(1028)) {
            this.sessionManager.finishAllSessions(var2.getEventTime(1028));
         }
      }
   }

   @Override
   public void onLoadError(AnalyticsListener.EventTime var1, LoadEventInfo var2, MediaLoadData var3, IOException var4, boolean var5) {
      this.nonFatalException = var4;
   }

   @Override
   public void onPositionDiscontinuity(AnalyticsListener.EventTime var1, Player.PositionInfo var2, Player.PositionInfo var3, int var4) {
      if (this.discontinuityFromSession == null) {
         this.discontinuityFromSession = this.sessionManager.getActiveSessionId();
         this.discontinuityFromPositionMs = var2.positionMs;
      }

      this.discontinuityReason = var4;
   }

   @Override
   public void onSessionActive(AnalyticsListener.EventTime var1, String var2) {
      ((PlaybackStatsListener.PlaybackStatsTracker)Assertions.checkNotNull(this.playbackStatsTrackers.get(var2))).onForeground();
   }

   @Override
   public void onSessionCreated(AnalyticsListener.EventTime var1, String var2) {
      PlaybackStatsListener.PlaybackStatsTracker var3 = new PlaybackStatsListener.PlaybackStatsTracker(this.keepHistory, var1);
      this.playbackStatsTrackers.put(var2, var3);
      this.sessionStartEventTimes.put(var2, var1);
   }

   @Override
   public void onSessionFinished(AnalyticsListener.EventTime var1, String var2, boolean var3) {
      PlaybackStatsListener.PlaybackStatsTracker var7 = (PlaybackStatsListener.PlaybackStatsTracker)Assertions.checkNotNull(
         this.playbackStatsTrackers.remove(var2)
      );
      AnalyticsListener.EventTime var6 = (AnalyticsListener.EventTime)Assertions.checkNotNull(this.sessionStartEventTimes.remove(var2));
      long var4;
      if (var2.equals(this.discontinuityFromSession)) {
         var4 = this.discontinuityFromPositionMs;
      } else {
         var4 = -9223372036854775807L;
      }

      var7.onFinished(var1, var3, var4);
      PlaybackStats var9 = var7.build(true);
      this.finishedPlaybackStats = PlaybackStats.merge(this.finishedPlaybackStats, var9);
      PlaybackStatsListener.Callback var8 = this.callback;
      if (var8 != null) {
         var8.onPlaybackStatsReady(var6, var9);
      }
   }

   @Override
   public void onVideoSizeChanged(AnalyticsListener.EventTime var1, VideoSize var2) {
      this.videoSize = var2;
   }

   public interface Callback {
      void onPlaybackStatsReady(AnalyticsListener.EventTime var1, PlaybackStats var2);
   }

   private static final class PlaybackStatsTracker {
      private long audioFormatBitrateTimeProduct;
      private final List<PlaybackStats.EventTimeAndFormat> audioFormatHistory;
      private long audioFormatTimeMs;
      private long audioUnderruns;
      private long bandwidthBytes;
      private long bandwidthTimeMs;
      private Format currentAudioFormat;
      private float currentPlaybackSpeed;
      private int currentPlaybackState;
      private long currentPlaybackStateStartTimeMs;
      private Format currentVideoFormat;
      private long droppedFrames;
      private int fatalErrorCount;
      private final List<PlaybackStats.EventTimeAndException> fatalErrorHistory;
      private long firstReportedTimeMs;
      private boolean hasBeenReady;
      private boolean hasEnded;
      private boolean hasFatalError;
      private long initialAudioFormatBitrate;
      private long initialVideoFormatBitrate;
      private int initialVideoFormatHeight;
      private final boolean isAd;
      private boolean isForeground;
      private boolean isInterruptedByAd;
      private boolean isJoinTimeInvalid;
      private boolean isSeeking;
      private final boolean keepHistory;
      private long lastAudioFormatStartTimeMs;
      private long lastRebufferStartTimeMs;
      private long lastVideoFormatStartTimeMs;
      private long maxRebufferTimeMs;
      private final List<long[]> mediaTimeHistory;
      private int nonFatalErrorCount;
      private final List<PlaybackStats.EventTimeAndException> nonFatalErrorHistory;
      private int pauseBufferCount;
      private int pauseCount;
      private final long[] playbackStateDurationsMs;
      private final List<PlaybackStats.EventTimeAndPlaybackState> playbackStateHistory;
      private int rebufferCount;
      private int seekCount;
      private boolean startedLoading;
      private long videoFormatBitrateTimeMs;
      private long videoFormatBitrateTimeProduct;
      private long videoFormatHeightTimeMs;
      private long videoFormatHeightTimeProduct;
      private final List<PlaybackStats.EventTimeAndFormat> videoFormatHistory;

      public PlaybackStatsTracker(boolean var1, AnalyticsListener.EventTime var2) {
         this.keepHistory = var1;
         this.playbackStateDurationsMs = new long[16];
         Object var4;
         if (var1) {
            var4 = new ArrayList();
         } else {
            var4 = Collections.emptyList();
         }

         this.playbackStateHistory = (List<PlaybackStats.EventTimeAndPlaybackState>)var4;
         if (var1) {
            var4 = new ArrayList();
         } else {
            var4 = Collections.emptyList();
         }

         this.mediaTimeHistory = (List<long[]>)var4;
         if (var1) {
            var4 = new ArrayList();
         } else {
            var4 = Collections.emptyList();
         }

         this.videoFormatHistory = (List<PlaybackStats.EventTimeAndFormat>)var4;
         if (var1) {
            var4 = new ArrayList();
         } else {
            var4 = Collections.emptyList();
         }

         this.audioFormatHistory = (List<PlaybackStats.EventTimeAndFormat>)var4;
         if (var1) {
            var4 = new ArrayList();
         } else {
            var4 = Collections.emptyList();
         }

         this.fatalErrorHistory = (List<PlaybackStats.EventTimeAndException>)var4;
         if (var1) {
            var4 = new ArrayList();
         } else {
            var4 = Collections.emptyList();
         }

         this.nonFatalErrorHistory = (List<PlaybackStats.EventTimeAndException>)var4;
         boolean var3 = false;
         this.currentPlaybackState = 0;
         this.currentPlaybackStateStartTimeMs = var2.realtimeMs;
         this.firstReportedTimeMs = -9223372036854775807L;
         this.maxRebufferTimeMs = -9223372036854775807L;
         var1 = var3;
         if (var2.mediaPeriodId != null) {
            var1 = var3;
            if (var2.mediaPeriodId.isAd()) {
               var1 = true;
            }
         }

         this.isAd = var1;
         this.initialAudioFormatBitrate = -1L;
         this.initialVideoFormatBitrate = -1L;
         this.initialVideoFormatHeight = -1;
         this.currentPlaybackSpeed = 1.0F;
      }

      private long[] guessMediaTimeBasedOnElapsedRealtime(long var1) {
         List var5 = this.mediaTimeHistory;
         long[] var6 = (long[])var5.get(var5.size() - 1);
         long var3 = var6[0];
         return new long[]{var1, var6[1] + (long)((float)(var1 - var3) * this.currentPlaybackSpeed)};
      }

      private static boolean isInvalidJoinTransition(int var0, int var1) {
         boolean var3 = false;
         if (var0 != 1 && var0 != 2 && var0 != 14) {
            return false;
         } else {
            boolean var2 = var3;
            if (var1 != 1) {
               var2 = var3;
               if (var1 != 2) {
                  var2 = var3;
                  if (var1 != 14) {
                     var2 = var3;
                     if (var1 != 3) {
                        var2 = var3;
                        if (var1 != 4) {
                           var2 = var3;
                           if (var1 != 9) {
                              var2 = var3;
                              if (var1 != 11) {
                                 var2 = true;
                              }
                           }
                        }
                     }
                  }
               }
            }

            return var2;
         }
      }

      private static boolean isPausedState(int var0) {
         boolean var1;
         if (var0 != 4 && var0 != 7) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      private static boolean isReadyState(int var0) {
         boolean var1;
         if (var0 != 3 && var0 != 4 && var0 != 9) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      private static boolean isRebufferingState(int var0) {
         boolean var1;
         if (var0 != 6 && var0 != 7 && var0 != 10) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      private void maybeRecordAudioFormatTime(long var1) {
         if (this.currentPlaybackState == 3) {
            Format var5 = this.currentAudioFormat;
            if (var5 != null && var5.bitrate != -1) {
               long var3 = (long)((float)(var1 - this.lastAudioFormatStartTimeMs) * this.currentPlaybackSpeed);
               this.audioFormatTimeMs += var3;
               this.audioFormatBitrateTimeProduct = this.audioFormatBitrateTimeProduct + var3 * (long)this.currentAudioFormat.bitrate;
            }
         }

         this.lastAudioFormatStartTimeMs = var1;
      }

      private void maybeRecordVideoFormatTime(long var1) {
         if (this.currentPlaybackState == 3) {
            Format var5 = this.currentVideoFormat;
            if (var5 != null) {
               long var3 = (long)((float)(var1 - this.lastVideoFormatStartTimeMs) * this.currentPlaybackSpeed);
               if (var5.height != -1) {
                  this.videoFormatHeightTimeMs += var3;
                  this.videoFormatHeightTimeProduct = this.videoFormatHeightTimeProduct + (long)this.currentVideoFormat.height * var3;
               }

               if (this.currentVideoFormat.bitrate != -1) {
                  this.videoFormatBitrateTimeMs += var3;
                  this.videoFormatBitrateTimeProduct = this.videoFormatBitrateTimeProduct + var3 * (long)this.currentVideoFormat.bitrate;
               }
            }
         }

         this.lastVideoFormatStartTimeMs = var1;
      }

      private void maybeUpdateAudioFormat(AnalyticsListener.EventTime var1, Format var2) {
         if (!Util.areEqual(this.currentAudioFormat, var2)) {
            this.maybeRecordAudioFormatTime(var1.realtimeMs);
            if (var2 != null && this.initialAudioFormatBitrate == -1L && var2.bitrate != -1) {
               this.initialAudioFormatBitrate = (long)var2.bitrate;
            }

            this.currentAudioFormat = var2;
            if (this.keepHistory) {
               this.audioFormatHistory.add(new PlaybackStats.EventTimeAndFormat(var1, var2));
            }
         }
      }

      private void maybeUpdateMaxRebufferTimeMs(long var1) {
         if (isRebufferingState(this.currentPlaybackState)) {
            var1 -= this.lastRebufferStartTimeMs;
            long var3 = this.maxRebufferTimeMs;
            if (var3 == -9223372036854775807L || var1 > var3) {
               this.maxRebufferTimeMs = var1;
            }
         }
      }

      private void maybeUpdateMediaTimeHistory(long var1, long var3) {
         if (this.keepHistory) {
            if (this.currentPlaybackState != 3) {
               if (var3 == -9223372036854775807L) {
                  return;
               }

               if (!this.mediaTimeHistory.isEmpty()) {
                  List var7 = this.mediaTimeHistory;
                  long var5 = ((long[])var7.get(var7.size() - 1))[1];
                  if (var5 != var3) {
                     this.mediaTimeHistory.add(new long[]{var1, var5});
                  }
               }
            }

            if (var3 != -9223372036854775807L) {
               this.mediaTimeHistory.add(new long[]{var1, var3});
            } else if (!this.mediaTimeHistory.isEmpty()) {
               this.mediaTimeHistory.add(this.guessMediaTimeBasedOnElapsedRealtime(var1));
            }
         }
      }

      private void maybeUpdateVideoFormat(AnalyticsListener.EventTime var1, Format var2) {
         if (!Util.areEqual(this.currentVideoFormat, var2)) {
            this.maybeRecordVideoFormatTime(var1.realtimeMs);
            if (var2 != null) {
               if (this.initialVideoFormatHeight == -1 && var2.height != -1) {
                  this.initialVideoFormatHeight = var2.height;
               }

               if (this.initialVideoFormatBitrate == -1L && var2.bitrate != -1) {
                  this.initialVideoFormatBitrate = (long)var2.bitrate;
               }
            }

            this.currentVideoFormat = var2;
            if (this.keepHistory) {
               this.videoFormatHistory.add(new PlaybackStats.EventTimeAndFormat(var1, var2));
            }
         }
      }

      private int resolveNewPlaybackState(Player var1) {
         int var3 = var1.getPlaybackState();
         if (this.isSeeking && this.isForeground) {
            return 5;
         } else if (this.hasFatalError) {
            return 13;
         } else if (!this.isForeground) {
            return this.startedLoading;
         } else if (this.isInterruptedByAd) {
            return 14;
         } else if (var3 == 4) {
            return 11;
         } else if (var3 == 2) {
            int var4 = this.currentPlaybackState;
            if (var4 == 0 || var4 == 1 || var4 == 2 || var4 == 14) {
               return 2;
            } else if (!var1.getPlayWhenReady()) {
               return 7;
            } else {
               byte var5;
               if (var1.getPlaybackSuppressionReason() != 0) {
                  var5 = 10;
               } else {
                  var5 = 6;
               }

               return var5;
            }
         } else {
            byte var2 = 3;
            if (var3 == 3) {
               if (!var1.getPlayWhenReady()) {
                  return 4;
               } else {
                  if (var1.getPlaybackSuppressionReason() != 0) {
                     var2 = 9;
                  }

                  return var2;
               }
            } else {
               return var3 == 1 && this.currentPlaybackState != 0 ? 12 : this.currentPlaybackState;
            }
         }
      }

      private void updatePlaybackState(int var1, AnalyticsListener.EventTime var2) {
         long var5 = var2.realtimeMs;
         long var7 = this.currentPlaybackStateStartTimeMs;
         boolean var3 = false;
         boolean var9;
         if (var5 >= var7) {
            var9 = true;
         } else {
            var9 = false;
         }

         Assertions.checkArgument(var9);
         var5 = var2.realtimeMs;
         var7 = this.currentPlaybackStateStartTimeMs;
         long[] var10 = this.playbackStateDurationsMs;
         int var4 = this.currentPlaybackState;
         var10[var4] += var5 - var7;
         if (this.firstReportedTimeMs == -9223372036854775807L) {
            this.firstReportedTimeMs = var2.realtimeMs;
         }

         this.isJoinTimeInvalid = this.isJoinTimeInvalid | isInvalidJoinTransition(this.currentPlaybackState, var1);
         this.hasBeenReady = this.hasBeenReady | isReadyState(var1);
         var9 = this.hasEnded;
         if (var1 == 11) {
            var3 = true;
         }

         this.hasEnded = var9 | var3;
         if (!isPausedState(this.currentPlaybackState) && isPausedState(var1)) {
            this.pauseCount++;
         }

         if (var1 == 5) {
            this.seekCount++;
         }

         if (!isRebufferingState(this.currentPlaybackState) && isRebufferingState(var1)) {
            this.rebufferCount++;
            this.lastRebufferStartTimeMs = var2.realtimeMs;
         }

         if (isRebufferingState(this.currentPlaybackState) && this.currentPlaybackState != 7 && var1 == 7) {
            this.pauseBufferCount++;
         }

         this.maybeUpdateMaxRebufferTimeMs(var2.realtimeMs);
         this.currentPlaybackState = var1;
         this.currentPlaybackStateStartTimeMs = var2.realtimeMs;
         if (this.keepHistory) {
            this.playbackStateHistory.add(new PlaybackStats.EventTimeAndPlaybackState(var2, this.currentPlaybackState));
         }
      }

      public PlaybackStats build(boolean var1) {
         long[] var47 = this.playbackStateDurationsMs;
         Object var48 = this.mediaTimeHistory;
         if (!var1) {
            long var17 = SystemClock.elapsedRealtime();
            var47 = Arrays.copyOf(this.playbackStateDurationsMs, 16);
            long var19 = Math.max(0L, var17 - this.currentPlaybackStateStartTimeMs);
            int var2 = this.currentPlaybackState;
            var47[var2] += var19;
            this.maybeUpdateMaxRebufferTimeMs(var17);
            this.maybeRecordVideoFormatTime(var17);
            this.maybeRecordAudioFormatTime(var17);
            var48 = new ArrayList<>(this.mediaTimeHistory);
            if (this.keepHistory && this.currentPlaybackState == 3) {
               var48.add(this.guessMediaTimeBasedOnElapsedRealtime(var17));
            }
         }

         byte var53;
         if (!this.isJoinTimeInvalid && this.hasBeenReady) {
            var53 = 0;
         } else {
            var53 = 1;
         }

         long var54;
         if (var53 != 0) {
            var54 = -9223372036854775807L;
         } else {
            var54 = var47[2];
         }

         byte var3;
         if (var47[1] > 0L) {
            var3 = 1;
         } else {
            var3 = 0;
         }

         Object var49;
         if (var1) {
            var49 = this.videoFormatHistory;
         } else {
            var49 = new ArrayList<>(this.videoFormatHistory);
         }

         Object var50;
         if (var1) {
            var50 = this.audioFormatHistory;
         } else {
            var50 = new ArrayList<>(this.audioFormatHistory);
         }

         Object var51;
         if (var1) {
            var51 = this.playbackStateHistory;
         } else {
            var51 = new ArrayList<>(this.playbackStateHistory);
         }

         long var43 = this.firstReportedTimeMs;
         byte var14 = this.isForeground;
         var1 = this.hasBeenReady;
         byte var9 = this.hasEnded;
         int var15 = this.pauseCount;
         int var10 = this.pauseBufferCount;
         int var13 = this.seekCount;
         int var11 = this.rebufferCount;
         long var21 = this.maxRebufferTimeMs;
         byte var8 = this.isAd;
         long var23 = this.videoFormatHeightTimeMs;
         long var27 = this.videoFormatHeightTimeProduct;
         long var29 = this.videoFormatBitrateTimeMs;
         long var45 = this.videoFormatBitrateTimeProduct;
         long var33 = this.audioFormatTimeMs;
         long var31 = this.audioFormatBitrateTimeProduct;
         int var12 = this.initialVideoFormatHeight;
         byte var4;
         if (var12 == -1) {
            var4 = 0;
         } else {
            var4 = 1;
         }

         long var35 = this.initialVideoFormatBitrate;
         byte var5;
         if (var35 == -1L) {
            var5 = 0;
         } else {
            var5 = 1;
         }

         long var55 = this.initialAudioFormatBitrate;
         byte var6;
         if (var55 == -1L) {
            var6 = 0;
         } else {
            var6 = 1;
         }

         long var37 = this.bandwidthTimeMs;
         long var25 = this.bandwidthBytes;
         long var39 = this.droppedFrames;
         long var41 = this.audioUnderruns;
         int var16 = this.fatalErrorCount;
         byte var7;
         if (var16 > 0) {
            var7 = 1;
         } else {
            var7 = 0;
         }

         return new PlaybackStats(
            1,
            var47,
            (List<PlaybackStats.EventTimeAndPlaybackState>)var51,
            (List<long[]>)var48,
            var43,
            var14,
            var1 ^ 1,
            var9,
            var3,
            var54,
            var53 ^ 1,
            var15,
            var10,
            var13,
            var11,
            var21,
            var8,
            (List<PlaybackStats.EventTimeAndFormat>)var49,
            (List<PlaybackStats.EventTimeAndFormat>)var50,
            var23,
            var27,
            var29,
            var45,
            var33,
            var31,
            var4,
            var5,
            var12,
            var35,
            var6,
            var55,
            var37,
            var25,
            var39,
            var41,
            var7,
            var16,
            this.nonFatalErrorCount,
            this.fatalErrorHistory,
            this.nonFatalErrorHistory
         );
      }

      public void onEvents(
         Player var1,
         AnalyticsListener.EventTime var2,
         boolean var3,
         long var4,
         boolean var6,
         int var7,
         boolean var8,
         boolean var9,
         PlaybackException var10,
         Exception var11,
         long var12,
         long var14,
         Format var16,
         Format var17,
         VideoSize var18
      ) {
         long var21 = -9223372036854775807L;
         if (var4 != -9223372036854775807L) {
            this.maybeUpdateMediaTimeHistory(var2.realtimeMs, var4);
            this.isSeeking = true;
         }

         if (var1.getPlaybackState() != 2) {
            this.isSeeking = false;
         }

         int var20 = var1.getPlaybackState();
         if (var20 == 1 || var20 == 4 || var6) {
            this.isInterruptedByAd = false;
         }

         if (var10 != null) {
            this.hasFatalError = true;
            this.fatalErrorCount++;
            if (this.keepHistory) {
               this.fatalErrorHistory.add(new PlaybackStats.EventTimeAndException(var2, var10));
            }
         } else if (var1.getPlayerError() == null) {
            this.hasFatalError = false;
         }

         if (this.isForeground && !this.isInterruptedByAd) {
            TracksInfo var25 = var1.getCurrentTracksInfo();
            if (!var25.isTypeSelected(2)) {
               this.maybeUpdateVideoFormat(var2, null);
            }

            if (!var25.isTypeSelected(1)) {
               this.maybeUpdateAudioFormat(var2, null);
            }
         }

         if (var16 != null) {
            this.maybeUpdateVideoFormat(var2, var16);
         }

         if (var17 != null) {
            this.maybeUpdateAudioFormat(var2, var17);
         }

         Format var26 = this.currentVideoFormat;
         if (var26 != null && var26.height == -1 && var18 != null) {
            this.maybeUpdateVideoFormat(var2, this.currentVideoFormat.buildUpon().setWidth(var18.width).setHeight(var18.height).build());
         }

         if (var9) {
            this.startedLoading = true;
         }

         if (var8) {
            this.audioUnderruns++;
         }

         this.droppedFrames += (long)var7;
         this.bandwidthTimeMs += var12;
         this.bandwidthBytes += var14;
         if (var11 != null) {
            this.nonFatalErrorCount++;
            if (this.keepHistory) {
               this.nonFatalErrorHistory.add(new PlaybackStats.EventTimeAndException(var2, var11));
            }
         }

         var7 = this.resolveNewPlaybackState(var1);
         float var19 = var1.getPlaybackParameters().speed;
         if (this.currentPlaybackState != var7 || this.currentPlaybackSpeed != var19) {
            var12 = var2.realtimeMs;
            var4 = var21;
            if (var3) {
               var4 = var2.eventPlaybackPositionMs;
            }

            this.maybeUpdateMediaTimeHistory(var12, var4);
            this.maybeRecordVideoFormatTime(var2.realtimeMs);
            this.maybeRecordAudioFormatTime(var2.realtimeMs);
         }

         this.currentPlaybackSpeed = var19;
         if (this.currentPlaybackState != var7) {
            this.updatePlaybackState(var7, var2);
         }
      }

      public void onFinished(AnalyticsListener.EventTime var1, boolean var2, long var3) {
         int var7 = this.currentPlaybackState;
         byte var6 = 11;
         byte var5 = var6;
         if (var7 != 11) {
            if (var2) {
               var5 = var6;
            } else {
               var5 = 15;
            }
         }

         this.maybeUpdateMediaTimeHistory(var1.realtimeMs, var3);
         this.maybeRecordVideoFormatTime(var1.realtimeMs);
         this.maybeRecordAudioFormatTime(var1.realtimeMs);
         this.updatePlaybackState(var5, var1);
      }

      public void onForeground() {
         this.isForeground = true;
      }

      public void onInterruptedByAd() {
         this.isInterruptedByAd = true;
         this.isSeeking = false;
      }
   }
}
