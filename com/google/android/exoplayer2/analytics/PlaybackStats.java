package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.Format;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public final class PlaybackStats {
   public static final PlaybackStats EMPTY = merge();
   public static final int PLAYBACK_STATE_ABANDONED = 15;
   public static final int PLAYBACK_STATE_BUFFERING = 6;
   static final int PLAYBACK_STATE_COUNT = 16;
   public static final int PLAYBACK_STATE_ENDED = 11;
   public static final int PLAYBACK_STATE_FAILED = 13;
   public static final int PLAYBACK_STATE_INTERRUPTED_BY_AD = 14;
   public static final int PLAYBACK_STATE_JOINING_BACKGROUND = 1;
   public static final int PLAYBACK_STATE_JOINING_FOREGROUND = 2;
   public static final int PLAYBACK_STATE_NOT_STARTED = 0;
   public static final int PLAYBACK_STATE_PAUSED = 4;
   public static final int PLAYBACK_STATE_PAUSED_BUFFERING = 7;
   public static final int PLAYBACK_STATE_PLAYING = 3;
   public static final int PLAYBACK_STATE_SEEKING = 5;
   public static final int PLAYBACK_STATE_STOPPED = 12;
   public static final int PLAYBACK_STATE_SUPPRESSED = 9;
   public static final int PLAYBACK_STATE_SUPPRESSED_BUFFERING = 10;
   public final int abandonedBeforeReadyCount;
   public final int adPlaybackCount;
   public final List<PlaybackStats.EventTimeAndFormat> audioFormatHistory;
   public final int backgroundJoiningCount;
   public final int endedCount;
   public final int fatalErrorCount;
   public final List<PlaybackStats.EventTimeAndException> fatalErrorHistory;
   public final int fatalErrorPlaybackCount;
   public final long firstReportedTimeMs;
   public final int foregroundPlaybackCount;
   public final int initialAudioFormatBitrateCount;
   public final int initialVideoFormatBitrateCount;
   public final int initialVideoFormatHeightCount;
   public final long maxRebufferTimeMs;
   public final List<long[]> mediaTimeHistory;
   public final int nonFatalErrorCount;
   public final List<PlaybackStats.EventTimeAndException> nonFatalErrorHistory;
   public final int playbackCount;
   private final long[] playbackStateDurationsMs;
   public final List<PlaybackStats.EventTimeAndPlaybackState> playbackStateHistory;
   public final long totalAudioFormatBitrateTimeProduct;
   public final long totalAudioFormatTimeMs;
   public final long totalAudioUnderruns;
   public final long totalBandwidthBytes;
   public final long totalBandwidthTimeMs;
   public final long totalDroppedFrames;
   public final long totalInitialAudioFormatBitrate;
   public final long totalInitialVideoFormatBitrate;
   public final int totalInitialVideoFormatHeight;
   public final int totalPauseBufferCount;
   public final int totalPauseCount;
   public final int totalRebufferCount;
   public final int totalSeekCount;
   public final long totalValidJoinTimeMs;
   public final long totalVideoFormatBitrateTimeMs;
   public final long totalVideoFormatBitrateTimeProduct;
   public final long totalVideoFormatHeightTimeMs;
   public final long totalVideoFormatHeightTimeProduct;
   public final int validJoinTimeCount;
   public final List<PlaybackStats.EventTimeAndFormat> videoFormatHistory;

   PlaybackStats(
      int var1,
      long[] var2,
      List<PlaybackStats.EventTimeAndPlaybackState> var3,
      List<long[]> var4,
      long var5,
      int var7,
      int var8,
      int var9,
      int var10,
      long var11,
      int var13,
      int var14,
      int var15,
      int var16,
      int var17,
      long var18,
      int var20,
      List<PlaybackStats.EventTimeAndFormat> var21,
      List<PlaybackStats.EventTimeAndFormat> var22,
      long var23,
      long var25,
      long var27,
      long var29,
      long var31,
      long var33,
      int var35,
      int var36,
      int var37,
      long var38,
      int var40,
      long var41,
      long var43,
      long var45,
      long var47,
      long var49,
      int var51,
      int var52,
      int var53,
      List<PlaybackStats.EventTimeAndException> var54,
      List<PlaybackStats.EventTimeAndException> var55
   ) {
      this.playbackCount = var1;
      this.playbackStateDurationsMs = var2;
      this.playbackStateHistory = Collections.unmodifiableList(var3);
      this.mediaTimeHistory = Collections.unmodifiableList(var4);
      this.firstReportedTimeMs = var5;
      this.foregroundPlaybackCount = var7;
      this.abandonedBeforeReadyCount = var8;
      this.endedCount = var9;
      this.backgroundJoiningCount = var10;
      this.totalValidJoinTimeMs = var11;
      this.validJoinTimeCount = var13;
      this.totalPauseCount = var14;
      this.totalPauseBufferCount = var15;
      this.totalSeekCount = var16;
      this.totalRebufferCount = var17;
      this.maxRebufferTimeMs = var18;
      this.adPlaybackCount = var20;
      this.videoFormatHistory = Collections.unmodifiableList(var21);
      this.audioFormatHistory = Collections.unmodifiableList(var22);
      this.totalVideoFormatHeightTimeMs = var23;
      this.totalVideoFormatHeightTimeProduct = var25;
      this.totalVideoFormatBitrateTimeMs = var27;
      this.totalVideoFormatBitrateTimeProduct = var29;
      this.totalAudioFormatTimeMs = var31;
      this.totalAudioFormatBitrateTimeProduct = var33;
      this.initialVideoFormatHeightCount = var35;
      this.initialVideoFormatBitrateCount = var36;
      this.totalInitialVideoFormatHeight = var37;
      this.totalInitialVideoFormatBitrate = var38;
      this.initialAudioFormatBitrateCount = var40;
      this.totalInitialAudioFormatBitrate = var41;
      this.totalBandwidthTimeMs = var43;
      this.totalBandwidthBytes = var45;
      this.totalDroppedFrames = var47;
      this.totalAudioUnderruns = var49;
      this.fatalErrorPlaybackCount = var51;
      this.fatalErrorCount = var52;
      this.nonFatalErrorCount = var53;
      this.fatalErrorHistory = Collections.unmodifiableList(var54);
      this.nonFatalErrorHistory = Collections.unmodifiableList(var55);
   }

   public static PlaybackStats merge(PlaybackStats... var0) {
      long[] var63 = new long[16];
      int var22 = var0.length;
      long var55 = 0L;
      long var53 = 0L;
      long var33 = var53;
      long var35 = var53;
      long var37 = var53;
      int var15 = -1;
      long var57 = -9223372036854775807L;
      int var19 = 0;
      int var18 = 0;
      int var11 = 0;
      long var59 = -9223372036854775807L;
      int var17 = 0;
      int var16 = 0;
      int var14 = 0;
      long var61 = -9223372036854775807L;
      int var13 = 0;
      int var12 = 0;
      int var10 = 0;
      int var9 = 0;
      int var8 = 0;
      int var7 = 0;
      int var6 = 0;
      int var1 = 0;
      long var43 = -1L;
      int var5 = 0;
      long var41 = -1L;
      int var4 = 0;
      int var3 = 0;
      int var2 = 0;
      long var39 = var53;
      long var45 = var53;
      long var47 = var53;
      long var49 = var53;
      long var51 = var53;
      long var27 = var61;

      while (var11 < var22) {
         PlaybackStats var64 = var0[var11];
         int var20 = var19 + var64.playbackCount;

         for (int var66 = 0; var66 < 16; var66++) {
            var63[var66] += var64.playbackStateDurationsMs[var66];
         }

         long var23;
         if (var59 == -9223372036854775807L) {
            var23 = var64.firstReportedTimeMs;
         } else {
            long var25 = var64.firstReportedTimeMs;
            var23 = var59;
            if (var25 != -9223372036854775807L) {
               var23 = Math.min(var59, var25);
            }
         }

         var18 += var64.foregroundPlaybackCount;
         var17 += var64.abandonedBeforeReadyCount;
         var16 += var64.endedCount;
         var14 += var64.backgroundJoiningCount;
         long var68;
         if (var27 == -9223372036854775807L) {
            var68 = var64.totalValidJoinTimeMs;
         } else {
            long var29 = var64.totalValidJoinTimeMs;
            var68 = var27;
            if (var29 != -9223372036854775807L) {
               var68 = var27 + var29;
            }
         }

         var13 += var64.validJoinTimeCount;
         var12 += var64.totalPauseCount;
         var10 += var64.totalPauseBufferCount;
         var9 += var64.totalSeekCount;
         var8 += var64.totalRebufferCount;
         if (var57 == -9223372036854775807L) {
            var27 = var64.maxRebufferTimeMs;
         } else {
            long var70 = var64.maxRebufferTimeMs;
            var27 = var57;
            if (var70 != -9223372036854775807L) {
               var27 = Math.max(var57, var70);
            }
         }

         var7 += var64.adPlaybackCount;
         var55 += var64.totalVideoFormatHeightTimeMs;
         var53 += var64.totalVideoFormatHeightTimeProduct;
         var51 += var64.totalVideoFormatBitrateTimeMs;
         var49 += var64.totalVideoFormatBitrateTimeProduct;
         var47 += var64.totalAudioFormatTimeMs;
         var45 += var64.totalAudioFormatBitrateTimeProduct;
         var6 += var64.initialVideoFormatHeightCount;
         int var21 = var1 + var64.initialVideoFormatBitrateCount;
         if (var15 == -1) {
            var1 = var64.totalInitialVideoFormatHeight;
         } else {
            var19 = var64.totalInitialVideoFormatHeight;
            var1 = var15;
            if (var19 != -1) {
               var1 = var15 + var19;
            }
         }

         long var71;
         if (var43 == -1L) {
            var71 = var64.totalInitialVideoFormatBitrate;
         } else {
            long var31 = var64.totalInitialVideoFormatBitrate;
            var71 = var43;
            if (var31 != -1L) {
               var71 = var43 + var31;
            }
         }

         var5 += var64.initialAudioFormatBitrateCount;
         long var72;
         if (var41 == -1L) {
            var72 = var64.totalInitialAudioFormatBitrate;
         } else {
            var43 = var64.totalInitialAudioFormatBitrate;
            var72 = var41;
            if (var43 != -1L) {
               var72 = var41 + var43;
            }
         }

         var39 += var64.totalBandwidthTimeMs;
         var33 += var64.totalBandwidthBytes;
         var35 += var64.totalDroppedFrames;
         var37 += var64.totalAudioUnderruns;
         var4 += var64.fatalErrorPlaybackCount;
         var3 += var64.fatalErrorCount;
         var2 += var64.nonFatalErrorCount;
         var11++;
         var19 = var20;
         var15 = var1;
         var57 = var27;
         var59 = var23;
         var27 = var68;
         var1 = var21;
         var43 = var71;
         var41 = var72;
      }

      return new PlaybackStats(
         var19,
         var63,
         Collections.emptyList(),
         Collections.emptyList(),
         var59,
         var18,
         var17,
         var16,
         var14,
         var27,
         var13,
         var12,
         var10,
         var9,
         var8,
         var57,
         var7,
         Collections.emptyList(),
         Collections.emptyList(),
         var55,
         var53,
         var51,
         var49,
         var47,
         var45,
         var6,
         var1,
         var15,
         var43,
         var5,
         var41,
         var39,
         var33,
         var35,
         var37,
         var4,
         var3,
         var2,
         Collections.emptyList(),
         Collections.emptyList()
      );
   }

   public float getAbandonedBeforeReadyRatio() {
      int var4 = this.abandonedBeforeReadyCount;
      int var3 = this.playbackCount;
      int var2 = this.foregroundPlaybackCount;
      float var1;
      if (var2 == 0) {
         var1 = 0.0F;
      } else {
         var1 = (float)(var4 - (var3 - var2)) / (float)var2;
      }

      return var1;
   }

   public float getAudioUnderrunRate() {
      long var2 = this.getTotalPlayTimeMs();
      float var1;
      if (var2 == 0L) {
         var1 = 0.0F;
      } else {
         var1 = (float)this.totalAudioUnderruns * 1000.0F / (float)var2;
      }

      return var1;
   }

   public float getDroppedFramesRate() {
      long var2 = this.getTotalPlayTimeMs();
      float var1;
      if (var2 == 0L) {
         var1 = 0.0F;
      } else {
         var1 = (float)this.totalDroppedFrames * 1000.0F / (float)var2;
      }

      return var1;
   }

   public float getEndedRatio() {
      int var2 = this.foregroundPlaybackCount;
      float var1;
      if (var2 == 0) {
         var1 = 0.0F;
      } else {
         var1 = (float)this.endedCount / (float)var2;
      }

      return var1;
   }

   public float getFatalErrorRate() {
      long var2 = this.getTotalPlayTimeMs();
      float var1;
      if (var2 == 0L) {
         var1 = 0.0F;
      } else {
         var1 = (float)this.fatalErrorCount * 1000.0F / (float)var2;
      }

      return var1;
   }

   public float getFatalErrorRatio() {
      int var2 = this.foregroundPlaybackCount;
      float var1;
      if (var2 == 0) {
         var1 = 0.0F;
      } else {
         var1 = (float)this.fatalErrorPlaybackCount / (float)var2;
      }

      return var1;
   }

   public float getJoinTimeRatio() {
      long var2 = this.getTotalPlayAndWaitTimeMs();
      float var1;
      if (var2 == 0L) {
         var1 = 0.0F;
      } else {
         var1 = (float)this.getTotalJoinTimeMs() / (float)var2;
      }

      return var1;
   }

   public int getMeanAudioFormatBitrate() {
      long var2 = this.totalAudioFormatTimeMs;
      int var1;
      if (var2 == 0L) {
         var1 = -1;
      } else {
         var1 = (int)(this.totalAudioFormatBitrateTimeProduct / var2);
      }

      return var1;
   }

   public int getMeanBandwidth() {
      long var2 = this.totalBandwidthTimeMs;
      int var1;
      if (var2 == 0L) {
         var1 = -1;
      } else {
         var1 = (int)(this.totalBandwidthBytes * 8000L / var2);
      }

      return var1;
   }

   public long getMeanElapsedTimeMs() {
      long var1;
      if (this.playbackCount == 0) {
         var1 = -9223372036854775807L;
      } else {
         var1 = this.getTotalElapsedTimeMs() / (long)this.playbackCount;
      }

      return var1;
   }

   public int getMeanInitialAudioFormatBitrate() {
      int var1 = this.initialAudioFormatBitrateCount;
      if (var1 == 0) {
         var1 = -1;
      } else {
         var1 = (int)(this.totalInitialAudioFormatBitrate / (long)var1);
      }

      return var1;
   }

   public int getMeanInitialVideoFormatBitrate() {
      int var1 = this.initialVideoFormatBitrateCount;
      if (var1 == 0) {
         var1 = -1;
      } else {
         var1 = (int)(this.totalInitialVideoFormatBitrate / (long)var1);
      }

      return var1;
   }

   public int getMeanInitialVideoFormatHeight() {
      int var1 = this.initialVideoFormatHeightCount;
      if (var1 == 0) {
         var1 = -1;
      } else {
         var1 = this.totalInitialVideoFormatHeight / var1;
      }

      return var1;
   }

   public long getMeanJoinTimeMs() {
      int var1 = this.validJoinTimeCount;
      long var2;
      if (var1 == 0) {
         var2 = -9223372036854775807L;
      } else {
         var2 = this.totalValidJoinTimeMs / (long)var1;
      }

      return var2;
   }

   public float getMeanNonFatalErrorCount() {
      int var2 = this.foregroundPlaybackCount;
      float var1;
      if (var2 == 0) {
         var1 = 0.0F;
      } else {
         var1 = (float)this.nonFatalErrorCount / (float)var2;
      }

      return var1;
   }

   public float getMeanPauseBufferCount() {
      int var2 = this.foregroundPlaybackCount;
      float var1;
      if (var2 == 0) {
         var1 = 0.0F;
      } else {
         var1 = (float)this.totalPauseBufferCount / (float)var2;
      }

      return var1;
   }

   public float getMeanPauseCount() {
      int var2 = this.foregroundPlaybackCount;
      float var1;
      if (var2 == 0) {
         var1 = 0.0F;
      } else {
         var1 = (float)this.totalPauseCount / (float)var2;
      }

      return var1;
   }

   public long getMeanPausedTimeMs() {
      long var1;
      if (this.foregroundPlaybackCount == 0) {
         var1 = -9223372036854775807L;
      } else {
         var1 = this.getTotalPausedTimeMs() / (long)this.foregroundPlaybackCount;
      }

      return var1;
   }

   public long getMeanPlayAndWaitTimeMs() {
      long var1;
      if (this.foregroundPlaybackCount == 0) {
         var1 = -9223372036854775807L;
      } else {
         var1 = this.getTotalPlayAndWaitTimeMs() / (long)this.foregroundPlaybackCount;
      }

      return var1;
   }

   public long getMeanPlayTimeMs() {
      long var1;
      if (this.foregroundPlaybackCount == 0) {
         var1 = -9223372036854775807L;
      } else {
         var1 = this.getTotalPlayTimeMs() / (long)this.foregroundPlaybackCount;
      }

      return var1;
   }

   public float getMeanRebufferCount() {
      int var2 = this.foregroundPlaybackCount;
      float var1;
      if (var2 == 0) {
         var1 = 0.0F;
      } else {
         var1 = (float)this.totalRebufferCount / (float)var2;
      }

      return var1;
   }

   public long getMeanRebufferTimeMs() {
      long var1;
      if (this.foregroundPlaybackCount == 0) {
         var1 = -9223372036854775807L;
      } else {
         var1 = this.getTotalRebufferTimeMs() / (long)this.foregroundPlaybackCount;
      }

      return var1;
   }

   public float getMeanSeekCount() {
      int var2 = this.foregroundPlaybackCount;
      float var1;
      if (var2 == 0) {
         var1 = 0.0F;
      } else {
         var1 = (float)this.totalSeekCount / (float)var2;
      }

      return var1;
   }

   public long getMeanSeekTimeMs() {
      long var1;
      if (this.foregroundPlaybackCount == 0) {
         var1 = -9223372036854775807L;
      } else {
         var1 = this.getTotalSeekTimeMs() / (long)this.foregroundPlaybackCount;
      }

      return var1;
   }

   public long getMeanSingleRebufferTimeMs() {
      long var1;
      if (this.totalRebufferCount == 0) {
         var1 = -9223372036854775807L;
      } else {
         var1 = (this.getPlaybackStateDurationMs(6) + this.getPlaybackStateDurationMs(7)) / (long)this.totalRebufferCount;
      }

      return var1;
   }

   public long getMeanSingleSeekTimeMs() {
      long var1;
      if (this.totalSeekCount == 0) {
         var1 = -9223372036854775807L;
      } else {
         var1 = this.getTotalSeekTimeMs() / (long)this.totalSeekCount;
      }

      return var1;
   }

   public float getMeanTimeBetweenFatalErrors() {
      return 1.0F / this.getFatalErrorRate();
   }

   public float getMeanTimeBetweenNonFatalErrors() {
      return 1.0F / this.getNonFatalErrorRate();
   }

   public float getMeanTimeBetweenRebuffers() {
      return 1.0F / this.getRebufferRate();
   }

   public int getMeanVideoFormatBitrate() {
      long var2 = this.totalVideoFormatBitrateTimeMs;
      int var1;
      if (var2 == 0L) {
         var1 = -1;
      } else {
         var1 = (int)(this.totalVideoFormatBitrateTimeProduct / var2);
      }

      return var1;
   }

   public int getMeanVideoFormatHeight() {
      long var2 = this.totalVideoFormatHeightTimeMs;
      int var1;
      if (var2 == 0L) {
         var1 = -1;
      } else {
         var1 = (int)(this.totalVideoFormatHeightTimeProduct / var2);
      }

      return var1;
   }

   public long getMeanWaitTimeMs() {
      long var1;
      if (this.foregroundPlaybackCount == 0) {
         var1 = -9223372036854775807L;
      } else {
         var1 = this.getTotalWaitTimeMs() / (long)this.foregroundPlaybackCount;
      }

      return var1;
   }

   public long getMediaTimeMsAtRealtimeMs(long var1) {
      if (this.mediaTimeHistory.isEmpty()) {
         return -9223372036854775807L;
      } else {
         int var4 = 0;

         while (var4 < this.mediaTimeHistory.size() && ((long[])this.mediaTimeHistory.get(var4))[0] <= var1) {
            var4++;
         }

         if (var4 == 0) {
            return this.mediaTimeHistory.get(0)[1];
         } else if (var4 == this.mediaTimeHistory.size()) {
            List var16 = this.mediaTimeHistory;
            return ((long[])var16.get(var16.size() - 1))[1];
         } else {
            List var14 = this.mediaTimeHistory;
            int var5 = var4 - 1;
            long var6 = ((long[])var14.get(var5))[0];
            long var8 = this.mediaTimeHistory.get(var5)[1];
            long var12 = this.mediaTimeHistory.get(var4)[0];
            long var10 = this.mediaTimeHistory.get(var4)[1];
            var12 -= var6;
            if (var12 == 0L) {
               return var8;
            } else {
               float var3 = (float)(var1 - var6) / (float)var12;
               return var8 + (long)((float)(var10 - var8) * var3);
            }
         }
      }
   }

   public float getNonFatalErrorRate() {
      long var2 = this.getTotalPlayTimeMs();
      float var1;
      if (var2 == 0L) {
         var1 = 0.0F;
      } else {
         var1 = (float)this.nonFatalErrorCount * 1000.0F / (float)var2;
      }

      return var1;
   }

   public int getPlaybackStateAtTime(long var1) {
      Iterator var4 = this.playbackStateHistory.iterator();
      int var3 = 0;

      while (var4.hasNext()) {
         PlaybackStats.EventTimeAndPlaybackState var5 = (PlaybackStats.EventTimeAndPlaybackState)var4.next();
         if (var5.eventTime.realtimeMs > var1) {
            break;
         }

         var3 = var5.playbackState;
      }

      return var3;
   }

   public long getPlaybackStateDurationMs(int var1) {
      return this.playbackStateDurationsMs[var1];
   }

   public float getRebufferRate() {
      long var2 = this.getTotalPlayTimeMs();
      float var1;
      if (var2 == 0L) {
         var1 = 0.0F;
      } else {
         var1 = (float)this.totalRebufferCount * 1000.0F / (float)var2;
      }

      return var1;
   }

   public float getRebufferTimeRatio() {
      long var2 = this.getTotalPlayAndWaitTimeMs();
      float var1;
      if (var2 == 0L) {
         var1 = 0.0F;
      } else {
         var1 = (float)this.getTotalRebufferTimeMs() / (float)var2;
      }

      return var1;
   }

   public float getSeekTimeRatio() {
      long var2 = this.getTotalPlayAndWaitTimeMs();
      float var1;
      if (var2 == 0L) {
         var1 = 0.0F;
      } else {
         var1 = (float)this.getTotalSeekTimeMs() / (float)var2;
      }

      return var1;
   }

   public long getTotalElapsedTimeMs() {
      long var2 = 0L;

      for (int var1 = 0; var1 < 16; var1++) {
         var2 += this.playbackStateDurationsMs[var1];
      }

      return var2;
   }

   public long getTotalJoinTimeMs() {
      return this.getPlaybackStateDurationMs(2);
   }

   public long getTotalPausedTimeMs() {
      return this.getPlaybackStateDurationMs(4) + this.getPlaybackStateDurationMs(7);
   }

   public long getTotalPlayAndWaitTimeMs() {
      return this.getTotalPlayTimeMs() + this.getTotalWaitTimeMs();
   }

   public long getTotalPlayTimeMs() {
      return this.getPlaybackStateDurationMs(3);
   }

   public long getTotalRebufferTimeMs() {
      return this.getPlaybackStateDurationMs(6);
   }

   public long getTotalSeekTimeMs() {
      return this.getPlaybackStateDurationMs(5);
   }

   public long getTotalWaitTimeMs() {
      return this.getPlaybackStateDurationMs(2) + this.getPlaybackStateDurationMs(6) + this.getPlaybackStateDurationMs(5);
   }

   public float getWaitTimeRatio() {
      long var2 = this.getTotalPlayAndWaitTimeMs();
      float var1;
      if (var2 == 0L) {
         var1 = 0.0F;
      } else {
         var1 = (float)this.getTotalWaitTimeMs() / (float)var2;
      }

      return var1;
   }

   public static final class EventTimeAndException {
      public final AnalyticsListener.EventTime eventTime;
      public final Exception exception;

      public EventTimeAndException(AnalyticsListener.EventTime var1, Exception var2) {
         this.eventTime = var1;
         this.exception = var2;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            var1 = var1;
            return !this.eventTime.equals(var1.eventTime) ? false : this.exception.equals(var1.exception);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.eventTime.hashCode() * 31 + this.exception.hashCode();
      }
   }

   public static final class EventTimeAndFormat {
      public final AnalyticsListener.EventTime eventTime;
      public final Format format;

      public EventTimeAndFormat(AnalyticsListener.EventTime var1, Format var2) {
         this.eventTime = var1;
         this.format = var2;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            PlaybackStats.EventTimeAndFormat var3 = (PlaybackStats.EventTimeAndFormat)var1;
            if (!this.eventTime.equals(var3.eventTime)) {
               return false;
            } else {
               var1 = this.format;
               Format var5 = var3.format;
               if (var1 != null) {
                  var2 = var1.equals(var5);
               } else if (var5 != null) {
                  var2 = false;
               }

               return var2;
            }
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         int var2 = this.eventTime.hashCode();
         Format var3 = this.format;
         int var1;
         if (var3 != null) {
            var1 = var3.hashCode();
         } else {
            var1 = 0;
         }

         return var2 * 31 + var1;
      }
   }

   public static final class EventTimeAndPlaybackState {
      public final AnalyticsListener.EventTime eventTime;
      public final int playbackState;

      public EventTimeAndPlaybackState(AnalyticsListener.EventTime var1, int var2) {
         this.eventTime = var1;
         this.playbackState = var2;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            var1 = var1;
            return this.playbackState != var1.playbackState ? false : this.eventTime.equals(var1.eventTime);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.eventTime.hashCode() * 31 + this.playbackState;
      }
   }
}
