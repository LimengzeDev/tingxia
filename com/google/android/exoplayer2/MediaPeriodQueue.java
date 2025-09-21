package com.google.android.exoplayer2;

import android.os.Handler;
import android.util.Pair;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;

final class MediaPeriodQueue {
   public static final long INITIAL_RENDERER_POSITION_OFFSET_US = 1000000000000L;
   private static final int MAXIMUM_BUFFER_AHEAD_PERIODS = 100;
   private final AnalyticsCollector analyticsCollector;
   private final Handler analyticsCollectorHandler;
   private int length;
   private MediaPeriodHolder loading;
   private long nextWindowSequenceNumber;
   private Object oldFrontPeriodUid;
   private long oldFrontPeriodWindowSequenceNumber;
   private final Timeline.Period period;
   private MediaPeriodHolder playing;
   private MediaPeriodHolder reading;
   private int repeatMode;
   private boolean shuffleModeEnabled;
   private final Timeline.Window window;

   public MediaPeriodQueue(AnalyticsCollector var1, Handler var2) {
      this.analyticsCollector = var1;
      this.analyticsCollectorHandler = var2;
      this.period = new Timeline.Period();
      this.window = new Timeline.Window();
   }

   private boolean areDurationsCompatible(long var1, long var3) {
      boolean var5;
      if (var1 != -9223372036854775807L && var1 != var3) {
         var5 = false;
      } else {
         var5 = true;
      }

      return var5;
   }

   private boolean canKeepMediaPeriodHolder(MediaPeriodInfo var1, MediaPeriodInfo var2) {
      boolean var3;
      if (var1.startPositionUs == var2.startPositionUs && var1.id.equals(var2.id)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private MediaPeriodInfo getFirstMediaPeriodInfo(PlaybackInfo var1) {
      return this.getMediaPeriodInfo(var1.timeline, var1.periodId, var1.requestedContentPositionUs, var1.positionUs);
   }

   private MediaPeriodInfo getFollowingMediaPeriodInfo(Timeline var1, MediaPeriodHolder var2, long var3) {
      MediaPeriodInfo var16 = var2.info;
      long var12 = var2.getRendererOffset() + var16.durationUs - var3;
      boolean var14 = var16.isLastInTimelinePeriod;
      int var5 = 1;
      if (var14) {
         int var30 = var1.getNextPeriodIndex(var1.getIndexOfPeriod(var16.id.periodUid), this.period, this.window, this.repeatMode, this.shuffleModeEnabled);
         if (var30 == -1) {
            return null;
         } else {
            int var31 = var1.getPeriod(var30, this.period, true).windowIndex;
            Object var40 = Assertions.checkNotNull(this.period.uid);
            long var10 = var16.id.windowSequenceNumber;
            Object var20;
            long var34;
            if (var1.getWindow(var31, this.window).firstPeriodIndex == var30) {
               Pair var43 = var1.getPeriodPositionUs(this.window, this.period, var31, -9223372036854775807L, Math.max(0L, var12));
               if (var43 == null) {
                  return null;
               }

               var40 = var43.first;
               var34 = (Long)var43.second;
               var20 = var2.getNext();
               if (var20 != null && ((MediaPeriodHolder)var20).uid.equals(var40)) {
                  var3 = ((MediaPeriodHolder)var20).info.id.windowSequenceNumber;
               } else {
                  var3 = (long)(this.nextWindowSequenceNumber++);
               }

               var12 = -9223372036854775807L;
               var20 = var40;
               var10 = var3;
               var3 = var34;
               var34 = var12;
            } else {
               var3 = 0L;
               var34 = 0L;
               var20 = var40;
            }

            var40 = resolveMediaPeriodIdForAds(var1, var20, var3, var10, this.window, this.period);
            if (var34 != -9223372036854775807L && var16.requestedContentPositionUs != -9223372036854775807L) {
               label70: {
                  if (var1.getPeriodByUid(var16.id.periodUid, this.period).getAdGroupCount() > 0) {
                     var20 = this.period;
                     if (((Timeline.Period)var20).isServerSideInsertedAdGroup(((Timeline.Period)var20).getRemovedAdGroupCount())) {
                        break label70;
                     }
                  }

                  var5 = 0;
               }

               if (((MediaSource.MediaPeriodId)var40).isAd() && var5) {
                  var10 = var16.requestedContentPositionUs;
                  return this.getMediaPeriodInfo(var1, (MediaSource.MediaPeriodId)var40, var10, var3);
               }

               if (var5) {
                  var3 = var16.requestedContentPositionUs;
               }
            }

            return this.getMediaPeriodInfo(var1, (MediaSource.MediaPeriodId)var40, var34, var3);
         }
      } else {
         MediaSource.MediaPeriodId var18 = var16.id;
         var1.getPeriodByUid(var18.periodUid, this.period);
         if (var18.isAd()) {
            var5 = var18.adGroupIndex;
            int var29 = this.period.getAdCountInAdGroup(var5);
            if (var29 == -1) {
               return null;
            } else {
               int var7 = this.period.getNextAdIndexToPlay(var5, var18.adIndexInAdGroup);
               if (var7 < var29) {
                  return this.getMediaPeriodInfoForAd(var1, var18.periodUid, var5, var7, var16.requestedContentPositionUs, var18.windowSequenceNumber);
               } else {
                  long var8 = var16.requestedContentPositionUs;
                  var3 = var8;
                  if (var8 == -9223372036854775807L) {
                     Timeline.Window var17 = this.window;
                     Timeline.Period var15 = this.period;
                     Pair var39 = var1.getPeriodPositionUs(var17, var15, var15.windowIndex, -9223372036854775807L, Math.max(0L, var12));
                     if (var39 == null) {
                        return null;
                     }

                     var3 = (Long)var39.second;
                  }

                  var8 = this.getMinStartPositionAfterAdGroupUs(var1, var18.periodUid, var18.adGroupIndex);
                  return this.getMediaPeriodInfoForContent(
                     var1, var18.periodUid, Math.max(var8, var3), var16.requestedContentPositionUs, var18.windowSequenceNumber
                  );
               }
            }
         } else {
            int var6 = this.period.getFirstAdIndexToPlay(var18.nextAdGroupIndex);
            boolean var27;
            if (this.period.isServerSideInsertedAdGroup(var18.nextAdGroupIndex) && this.period.getAdState(var18.nextAdGroupIndex, var6) == 3) {
               var27 = true;
            } else {
               var27 = false;
            }

            if (var6 != this.period.getAdCountInAdGroup(var18.nextAdGroupIndex) && !var27) {
               return this.getMediaPeriodInfoForAd(var1, var18.periodUid, var18.nextAdGroupIndex, var6, var16.durationUs, var18.windowSequenceNumber);
            } else {
               var3 = this.getMinStartPositionAfterAdGroupUs(var1, var18.periodUid, var18.nextAdGroupIndex);
               return this.getMediaPeriodInfoForContent(var1, var18.periodUid, var3, var16.durationUs, var18.windowSequenceNumber);
            }
         }
      }
   }

   private MediaPeriodInfo getMediaPeriodInfo(Timeline var1, MediaSource.MediaPeriodId var2, long var3, long var5) {
      var1.getPeriodByUid(var2.periodUid, this.period);
      return var2.isAd()
         ? this.getMediaPeriodInfoForAd(var1, var2.periodUid, var2.adGroupIndex, var2.adIndexInAdGroup, var3, var2.windowSequenceNumber)
         : this.getMediaPeriodInfoForContent(var1, var2.periodUid, var5, var3, var2.windowSequenceNumber);
   }

   private MediaPeriodInfo getMediaPeriodInfoForAd(Timeline var1, Object var2, int var3, int var4, long var5, long var7) {
      var2 = new MediaSource.MediaPeriodId(var2, var3, var4, var7);
      long var10 = var1.getPeriodByUid(var2.periodUid, this.period).getAdDurationUs(var2.adGroupIndex, var2.adIndexInAdGroup);
      if (var4 == this.period.getFirstAdIndexToPlay(var3)) {
         var7 = this.period.getAdResumePositionUs();
      } else {
         var7 = 0L;
      }

      boolean var9 = this.period.isServerSideInsertedAdGroup(var2.adGroupIndex);
      if (var10 != -9223372036854775807L && var7 >= var10) {
         var7 = Math.max(0L, var10 - 1L);
      }

      return new MediaPeriodInfo(var2, var7, var5, -9223372036854775807L, var10, var9, false, false, false);
   }

   private MediaPeriodInfo getMediaPeriodInfoForContent(Timeline var1, Object var2, long var3, long var5, long var7) {
      int var9;
      boolean var10;
      label58: {
         label57: {
            var1.getPeriodByUid(var2, this.period);
            var9 = this.period.getAdGroupIndexAfterPositionUs(var3);
            if (var9 == -1) {
               if (this.period.getAdGroupCount() > 0) {
                  Timeline.Period var19 = this.period;
                  if (var19.isServerSideInsertedAdGroup(var19.getRemovedAdGroupCount())) {
                     break label57;
                  }
               }
            } else if (this.period.isServerSideInsertedAdGroup(var9)
               && this.period.getAdGroupTimeUs(var9) == this.period.durationUs
               && this.period.hasPlayedAdGroup(var9)) {
               var9 = -1;
               break label57;
            }

            var10 = false;
            break label58;
         }

         var10 = true;
      }

      var2 = new MediaSource.MediaPeriodId(var2, var7, var9);
      boolean var17 = this.isLastInPeriod(var2);
      boolean var18 = this.isLastInWindow(var1, var2);
      boolean var16 = this.isLastInTimeline(var1, var2, var17);
      boolean var15;
      if (var9 != -1 && this.period.isServerSideInsertedAdGroup(var9)) {
         var15 = true;
      } else {
         var15 = false;
      }

      if (var9 != -1) {
         var3 = this.period.getAdGroupTimeUs(var9);
      } else if (var10) {
         var3 = this.period.durationUs;
      } else {
         var3 = -9223372036854775807L;
      }

      if (var3 != -9223372036854775807L && var3 != Long.MIN_VALUE) {
         var7 = var3;
      } else {
         var7 = this.period.durationUs;
      }

      long var13 = var3;
      if (var7 != -9223372036854775807L) {
         var13 = var3;
         if (var3 >= var7) {
            var13 = Math.max(0L, var7 - 1L);
         }
      }

      return new MediaPeriodInfo(var2, var13, var5, var3, var7, var15, var17, var18, var16);
   }

   private long getMinStartPositionAfterAdGroupUs(Timeline var1, Object var2, int var3) {
      var1.getPeriodByUid(var2, this.period);
      long var4 = this.period.getAdGroupTimeUs(var3);
      return var4 == Long.MIN_VALUE ? this.period.durationUs : var4 + this.period.getContentResumeOffsetUs(var3);
   }

   private boolean isLastInPeriod(MediaSource.MediaPeriodId var1) {
      boolean var2;
      if (!var1.isAd() && var1.nextAdGroupIndex == -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private boolean isLastInTimeline(Timeline var1, MediaSource.MediaPeriodId var2, boolean var3) {
      int var4 = var1.getIndexOfPeriod(var2.periodUid);
      if (!var1.getWindow(var1.getPeriod(var4, this.period).windowIndex, this.window).isDynamic
         && var1.isLastPeriod(var4, this.period, this.window, this.repeatMode, this.shuffleModeEnabled)
         && var3) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private boolean isLastInWindow(Timeline var1, MediaSource.MediaPeriodId var2) {
      boolean var6 = this.isLastInPeriod(var2);
      boolean var5 = false;
      if (!var6) {
         return false;
      } else {
         int var3 = var1.getPeriodByUid(var2.periodUid, this.period).windowIndex;
         int var4 = var1.getIndexOfPeriod(var2.periodUid);
         if (var1.getWindow(var3, this.window).lastPeriodIndex == var4) {
            var5 = true;
         }

         return var5;
      }
   }

   private void notifyQueueUpdate() {
      Builder var2 = ImmutableList.builder();

      for (MediaPeriodHolder var1 = this.playing; var1 != null; var1 = var1.getNext()) {
         var2.add(var1.info.id);
      }

      MediaPeriodHolder var3 = this.reading;
      MediaSource.MediaPeriodId var4;
      if (var3 == null) {
         var4 = null;
      } else {
         var4 = var3.info.id;
      }

      this.analyticsCollectorHandler.post(new MediaPeriodQueue$$ExternalSyntheticLambda0(this, var2, var4));
   }

   private static MediaSource.MediaPeriodId resolveMediaPeriodIdForAds(
      Timeline var0, Object var1, long var2, long var4, Timeline.Window var6, Timeline.Period var7
   ) {
      var0.getPeriodByUid(var1, var7);
      var0.getWindow(var7.windowIndex, var6);
      int var8 = var0.getIndexOfPeriod(var1);

      while (
         var7.durationUs == 0L
            && var7.getAdGroupCount() > 0
            && var7.isServerSideInsertedAdGroup(var7.getRemovedAdGroupCount())
            && var7.getAdGroupIndexForPositionUs(0L) == -1
      ) {
         int var9 = var8 + 1;
         if (var8 >= var6.lastPeriodIndex) {
            break;
         }

         var0.getPeriod(var9, var7, true);
         var1 = Assertions.checkNotNull(var7.uid);
         var8 = var9;
      }

      var0.getPeriodByUid(var1, var7);
      var8 = var7.getAdGroupIndexForPositionUs(var2);
      return var8 == -1
         ? new MediaSource.MediaPeriodId(var1, var4, var7.getAdGroupIndexAfterPositionUs(var2))
         : new MediaSource.MediaPeriodId(var1, var8, var7.getFirstAdIndexToPlay(var8), var4);
   }

   private long resolvePeriodIndexToWindowSequenceNumber(Timeline var1, Object var2) {
      int var3 = var1.getPeriodByUid(var2, this.period).windowIndex;
      Object var7 = this.oldFrontPeriodUid;
      if (var7 != null) {
         int var4 = var1.getIndexOfPeriod(var7);
         if (var4 != -1 && var1.getPeriod(var4, this.period).windowIndex == var3) {
            return this.oldFrontPeriodWindowSequenceNumber;
         }
      }

      for (MediaPeriodHolder var9 = this.playing; var9 != null; var9 = var9.getNext()) {
         if (var9.uid.equals(var2)) {
            return var9.info.id.windowSequenceNumber;
         }
      }

      for (MediaPeriodHolder var10 = this.playing; var10 != null; var10 = var10.getNext()) {
         int var8 = var1.getIndexOfPeriod(var10.uid);
         if (var8 != -1 && var1.getPeriod(var8, this.period).windowIndex == var3) {
            return var10.info.id.windowSequenceNumber;
         }
      }

      long var5 = (long)(this.nextWindowSequenceNumber++);
      if (this.playing == null) {
         this.oldFrontPeriodUid = var2;
         this.oldFrontPeriodWindowSequenceNumber = var5;
      }

      return var5;
   }

   private boolean updateForPlaybackModeChange(Timeline var1) {
      MediaPeriodHolder var4 = this.playing;
      if (var4 == null) {
         return true;
      } else {
         int var2 = var1.getIndexOfPeriod(var4.uid);

         while (true) {
            var2 = var1.getNextPeriodIndex(var2, this.period, this.window, this.repeatMode, this.shuffleModeEnabled);

            while (var4.getNext() != null && !var4.info.isLastInTimelinePeriod) {
               var4 = var4.getNext();
            }

            MediaPeriodHolder var5 = var4.getNext();
            if (var2 == -1 || var5 == null || var1.getIndexOfPeriod(var5.uid) != var2) {
               boolean var3 = this.removeAfter(var4);
               var4.info = this.getUpdatedMediaPeriodInfo(var1, var4.info);
               return var3 ^ true;
            }

            var4 = var5;
         }
      }
   }

   public MediaPeriodHolder advancePlayingPeriod() {
      MediaPeriodHolder var2 = this.playing;
      if (var2 == null) {
         return null;
      } else {
         if (var2 == this.reading) {
            this.reading = var2.getNext();
         }

         this.playing.release();
         int var1 = this.length - 1;
         this.length = var1;
         if (var1 == 0) {
            this.loading = null;
            this.oldFrontPeriodUid = this.playing.uid;
            this.oldFrontPeriodWindowSequenceNumber = this.playing.info.id.windowSequenceNumber;
         }

         this.playing = this.playing.getNext();
         this.notifyQueueUpdate();
         return this.playing;
      }
   }

   public MediaPeriodHolder advanceReadingPeriod() {
      MediaPeriodHolder var2 = this.reading;
      boolean var1;
      if (var2 != null && var2.getNext() != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      Assertions.checkState(var1);
      this.reading = this.reading.getNext();
      this.notifyQueueUpdate();
      return this.reading;
   }

   public void clear() {
      if (this.length != 0) {
         MediaPeriodHolder var1 = (MediaPeriodHolder)Assertions.checkStateNotNull(this.playing);
         this.oldFrontPeriodUid = var1.uid;

         for (this.oldFrontPeriodWindowSequenceNumber = var1.info.id.windowSequenceNumber; var1 != null; var1 = var1.getNext()) {
            var1.release();
         }

         this.playing = null;
         this.loading = null;
         this.reading = null;
         this.length = 0;
         this.notifyQueueUpdate();
      }
   }

   public MediaPeriodHolder enqueueNextMediaPeriodHolder(
      RendererCapabilities[] var1, TrackSelector var2, Allocator var3, MediaSourceList var4, MediaPeriodInfo var5, TrackSelectorResult var6
   ) {
      MediaPeriodHolder var9 = this.loading;
      long var7;
      if (var9 == null) {
         var7 = 1000000000000L;
      } else {
         var7 = var9.getRendererOffset() + this.loading.info.durationUs - var5.startPositionUs;
      }

      MediaPeriodHolder var11 = new MediaPeriodHolder(var1, var7, var2, var3, var4, var5, var6);
      MediaPeriodHolder var10 = this.loading;
      if (var10 != null) {
         var10.setNext(var11);
      } else {
         this.playing = var11;
         this.reading = var11;
      }

      this.oldFrontPeriodUid = null;
      this.loading = var11;
      this.length++;
      this.notifyQueueUpdate();
      return var11;
   }

   public MediaPeriodHolder getLoadingPeriod() {
      return this.loading;
   }

   public MediaPeriodInfo getNextMediaPeriodInfo(long var1, PlaybackInfo var3) {
      MediaPeriodInfo var4;
      if (this.loading == null) {
         var4 = this.getFirstMediaPeriodInfo(var3);
      } else {
         var4 = this.getFollowingMediaPeriodInfo(var3.timeline, this.loading, var1);
      }

      return var4;
   }

   public MediaPeriodHolder getPlayingPeriod() {
      return this.playing;
   }

   public MediaPeriodHolder getReadingPeriod() {
      return this.reading;
   }

   public MediaPeriodInfo getUpdatedMediaPeriodInfo(Timeline var1, MediaPeriodInfo var2) {
      MediaSource.MediaPeriodId var11 = var2.id;
      boolean var10 = this.isLastInPeriod(var11);
      boolean var8 = this.isLastInWindow(var1, var11);
      boolean var9 = this.isLastInTimeline(var1, var11, var10);
      var1.getPeriodByUid(var2.id.periodUid, this.period);
      long var3;
      if (!var11.isAd() && var11.nextAdGroupIndex != -1) {
         var3 = this.period.getAdGroupTimeUs(var11.nextAdGroupIndex);
      } else {
         var3 = -9223372036854775807L;
      }

      long var5;
      if (var11.isAd()) {
         var5 = this.period.getAdDurationUs(var11.adGroupIndex, var11.adIndexInAdGroup);
      } else if (var3 != -9223372036854775807L && var3 != Long.MIN_VALUE) {
         var5 = var3;
      } else {
         var5 = this.period.getDurationUs();
      }

      boolean var7;
      if (var11.isAd()) {
         var7 = this.period.isServerSideInsertedAdGroup(var11.adGroupIndex);
      } else if (var11.nextAdGroupIndex != -1 && this.period.isServerSideInsertedAdGroup(var11.nextAdGroupIndex)) {
         var7 = true;
      } else {
         var7 = false;
      }

      return new MediaPeriodInfo(var11, var2.startPositionUs, var2.requestedContentPositionUs, var3, var5, var7, var10, var8, var9);
   }

   public boolean isLoading(MediaPeriod var1) {
      MediaPeriodHolder var3 = this.loading;
      boolean var2;
      if (var3 != null && var3.mediaPeriod == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void reevaluateBuffer(long var1) {
      MediaPeriodHolder var3 = this.loading;
      if (var3 != null) {
         var3.reevaluateBuffer(var1);
      }
   }

   public boolean removeAfter(MediaPeriodHolder var1) {
      boolean var3 = false;
      boolean var2;
      if (var1 != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkState(var2);
      if (var1.equals(this.loading)) {
         return false;
      } else {
         this.loading = var1;

         for (var2 = var3; var1.getNext() != null; this.length--) {
            var1 = var1.getNext();
            if (var1 == this.reading) {
               this.reading = this.playing;
               var2 = true;
            }

            var1.release();
         }

         this.loading.setNext(null);
         this.notifyQueueUpdate();
         return var2;
      }
   }

   public MediaSource.MediaPeriodId resolveMediaPeriodIdForAds(Timeline var1, Object var2, long var3) {
      return resolveMediaPeriodIdForAds(var1, var2, var3, this.resolvePeriodIndexToWindowSequenceNumber(var1, var2), this.window, this.period);
   }

   public MediaSource.MediaPeriodId resolveMediaPeriodIdForAdsAfterPeriodPositionChange(Timeline var1, Object var2, long var3) {
      long var8 = this.resolvePeriodIndexToWindowSequenceNumber(var1, var2);
      var1.getPeriodByUid(var2, this.period);
      var1.getWindow(this.period.windowIndex, this.window);
      int var6 = var1.getIndexOfPeriod(var2);
      boolean var5 = false;

      Object var10;
      while (true) {
         var10 = var2;
         if (var6 < this.window.firstPeriodIndex) {
            break;
         }

         var10 = this.period;
         boolean var7 = true;
         var1.getPeriod(var6, (Timeline.Period)var10, true);
         if (this.period.getAdGroupCount() <= 0) {
            var7 = false;
         }

         var5 |= var7;
         var10 = this.period;
         if (((Timeline.Period)var10).getAdGroupIndexForPositionUs(((Timeline.Period)var10).durationUs) != -1) {
            var2 = Assertions.checkNotNull(this.period.uid);
         }

         if (var5) {
            var10 = var2;
            if (!var7) {
               break;
            }

            if (this.period.durationUs != 0L) {
               var10 = var2;
               break;
            }
         }

         var6--;
      }

      return resolveMediaPeriodIdForAds(var1, var10, var3, var8, this.window, this.period);
   }

   public boolean shouldLoadNextMediaPeriod() {
      MediaPeriodHolder var2 = this.loading;
      boolean var1;
      if (var2 == null || !var2.info.isFinal && this.loading.isFullyBuffered() && this.loading.info.durationUs != -9223372036854775807L && this.length < 100) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean updateQueuedPeriods(Timeline var1, long var2, long var4) {
      MediaPeriodHolder var8 = this.playing;
      MediaPeriodHolder var9 = null;

      while (true) {
         boolean var7 = true;
         if (var8 == null) {
            return true;
         }

         MediaPeriodInfo var11 = var8.info;
         MediaPeriodInfo var13;
         if (var9 == null) {
            var13 = this.getUpdatedMediaPeriodInfo(var1, var11);
         } else {
            MediaPeriodInfo var10 = this.getFollowingMediaPeriodInfo(var1, var9, var2);
            if (var10 == null) {
               return this.removeAfter(var9) ^ true;
            }

            if (!this.canKeepMediaPeriodHolder(var11, var10)) {
               return this.removeAfter(var9) ^ true;
            }

            var13 = var10;
         }

         var8.info = var13.copyWithRequestedContentPositionUs(var11.requestedContentPositionUs);
         if (!this.areDurationsCompatible(var11.durationUs, var13.durationUs)) {
            var8.updateClipping();
            if (var13.durationUs == -9223372036854775807L) {
               var2 = Long.MAX_VALUE;
            } else {
               var2 = var8.toRendererTime(var13.durationUs);
            }

            boolean var6;
            if (var8 != this.reading || var8.info.isFollowedByTransitionToSameStream || var4 != Long.MIN_VALUE && var4 < var2) {
               var6 = false;
            } else {
               var6 = true;
            }

            if (this.removeAfter(var8) || var6) {
               var7 = false;
            }

            return var7;
         }

         MediaPeriodHolder var14 = var8.getNext();
         var9 = var8;
         var8 = var14;
      }
   }

   public boolean updateRepeatMode(Timeline var1, int var2) {
      this.repeatMode = var2;
      return this.updateForPlaybackModeChange(var1);
   }

   public boolean updateShuffleModeEnabled(Timeline var1, boolean var2) {
      this.shuffleModeEnabled = var2;
      return this.updateForPlaybackModeChange(var1);
   }
}
