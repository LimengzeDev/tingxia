package com.google.android.exoplayer2;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.common.collect.ImmutableList;
import java.util.List;

final class PlaybackInfo {
   private static final MediaSource.MediaPeriodId PLACEHOLDER_MEDIA_PERIOD_ID = new MediaSource.MediaPeriodId(new Object());
   public volatile long bufferedPositionUs;
   public final long discontinuityStartPositionUs;
   public final boolean isLoading;
   public final MediaSource.MediaPeriodId loadingMediaPeriodId;
   public final boolean offloadSchedulingEnabled;
   public final MediaSource.MediaPeriodId periodId;
   public final boolean playWhenReady;
   public final ExoPlaybackException playbackError;
   public final PlaybackParameters playbackParameters;
   public final int playbackState;
   public final int playbackSuppressionReason;
   public volatile long positionUs;
   public final long requestedContentPositionUs;
   public final boolean sleepingForOffload;
   public final List<Metadata> staticMetadata;
   public final Timeline timeline;
   public volatile long totalBufferedDurationUs;
   public final TrackGroupArray trackGroups;
   public final TrackSelectorResult trackSelectorResult;

   public PlaybackInfo(
      Timeline var1,
      MediaSource.MediaPeriodId var2,
      long var3,
      long var5,
      int var7,
      ExoPlaybackException var8,
      boolean var9,
      TrackGroupArray var10,
      TrackSelectorResult var11,
      List<Metadata> var12,
      MediaSource.MediaPeriodId var13,
      boolean var14,
      int var15,
      PlaybackParameters var16,
      long var17,
      long var19,
      long var21,
      boolean var23,
      boolean var24
   ) {
      this.timeline = var1;
      this.periodId = var2;
      this.requestedContentPositionUs = var3;
      this.discontinuityStartPositionUs = var5;
      this.playbackState = var7;
      this.playbackError = var8;
      this.isLoading = var9;
      this.trackGroups = var10;
      this.trackSelectorResult = var11;
      this.staticMetadata = var12;
      this.loadingMediaPeriodId = var13;
      this.playWhenReady = var14;
      this.playbackSuppressionReason = var15;
      this.playbackParameters = var16;
      this.bufferedPositionUs = var17;
      this.totalBufferedDurationUs = var19;
      this.positionUs = var21;
      this.offloadSchedulingEnabled = var23;
      this.sleepingForOffload = var24;
   }

   public static PlaybackInfo createDummy(TrackSelectorResult var0) {
      Timeline var2 = Timeline.EMPTY;
      MediaSource.MediaPeriodId var1 = PLACEHOLDER_MEDIA_PERIOD_ID;
      return new PlaybackInfo(
         var2,
         var1,
         -9223372036854775807L,
         0L,
         1,
         null,
         false,
         TrackGroupArray.EMPTY,
         var0,
         ImmutableList.of(),
         var1,
         false,
         0,
         PlaybackParameters.DEFAULT,
         0L,
         0L,
         0L,
         false,
         false
      );
   }

   public static MediaSource.MediaPeriodId getDummyPeriodForEmptyTimeline() {
      return PLACEHOLDER_MEDIA_PERIOD_ID;
   }

   public PlaybackInfo copyWithIsLoading(boolean var1) {
      return new PlaybackInfo(
         this.timeline,
         this.periodId,
         this.requestedContentPositionUs,
         this.discontinuityStartPositionUs,
         this.playbackState,
         this.playbackError,
         var1,
         this.trackGroups,
         this.trackSelectorResult,
         this.staticMetadata,
         this.loadingMediaPeriodId,
         this.playWhenReady,
         this.playbackSuppressionReason,
         this.playbackParameters,
         this.bufferedPositionUs,
         this.totalBufferedDurationUs,
         this.positionUs,
         this.offloadSchedulingEnabled,
         this.sleepingForOffload
      );
   }

   public PlaybackInfo copyWithLoadingMediaPeriodId(MediaSource.MediaPeriodId var1) {
      return new PlaybackInfo(
         this.timeline,
         this.periodId,
         this.requestedContentPositionUs,
         this.discontinuityStartPositionUs,
         this.playbackState,
         this.playbackError,
         this.isLoading,
         this.trackGroups,
         this.trackSelectorResult,
         this.staticMetadata,
         var1,
         this.playWhenReady,
         this.playbackSuppressionReason,
         this.playbackParameters,
         this.bufferedPositionUs,
         this.totalBufferedDurationUs,
         this.positionUs,
         this.offloadSchedulingEnabled,
         this.sleepingForOffload
      );
   }

   public PlaybackInfo copyWithNewPosition(
      MediaSource.MediaPeriodId var1, long var2, long var4, long var6, long var8, TrackGroupArray var10, TrackSelectorResult var11, List<Metadata> var12
   ) {
      return new PlaybackInfo(
         this.timeline,
         var1,
         var4,
         var6,
         this.playbackState,
         this.playbackError,
         this.isLoading,
         var10,
         var11,
         var12,
         this.loadingMediaPeriodId,
         this.playWhenReady,
         this.playbackSuppressionReason,
         this.playbackParameters,
         this.bufferedPositionUs,
         var8,
         var2,
         this.offloadSchedulingEnabled,
         this.sleepingForOffload
      );
   }

   public PlaybackInfo copyWithOffloadSchedulingEnabled(boolean var1) {
      return new PlaybackInfo(
         this.timeline,
         this.periodId,
         this.requestedContentPositionUs,
         this.discontinuityStartPositionUs,
         this.playbackState,
         this.playbackError,
         this.isLoading,
         this.trackGroups,
         this.trackSelectorResult,
         this.staticMetadata,
         this.loadingMediaPeriodId,
         this.playWhenReady,
         this.playbackSuppressionReason,
         this.playbackParameters,
         this.bufferedPositionUs,
         this.totalBufferedDurationUs,
         this.positionUs,
         var1,
         this.sleepingForOffload
      );
   }

   public PlaybackInfo copyWithPlayWhenReady(boolean var1, int var2) {
      return new PlaybackInfo(
         this.timeline,
         this.periodId,
         this.requestedContentPositionUs,
         this.discontinuityStartPositionUs,
         this.playbackState,
         this.playbackError,
         this.isLoading,
         this.trackGroups,
         this.trackSelectorResult,
         this.staticMetadata,
         this.loadingMediaPeriodId,
         var1,
         var2,
         this.playbackParameters,
         this.bufferedPositionUs,
         this.totalBufferedDurationUs,
         this.positionUs,
         this.offloadSchedulingEnabled,
         this.sleepingForOffload
      );
   }

   public PlaybackInfo copyWithPlaybackError(ExoPlaybackException var1) {
      return new PlaybackInfo(
         this.timeline,
         this.periodId,
         this.requestedContentPositionUs,
         this.discontinuityStartPositionUs,
         this.playbackState,
         var1,
         this.isLoading,
         this.trackGroups,
         this.trackSelectorResult,
         this.staticMetadata,
         this.loadingMediaPeriodId,
         this.playWhenReady,
         this.playbackSuppressionReason,
         this.playbackParameters,
         this.bufferedPositionUs,
         this.totalBufferedDurationUs,
         this.positionUs,
         this.offloadSchedulingEnabled,
         this.sleepingForOffload
      );
   }

   public PlaybackInfo copyWithPlaybackParameters(PlaybackParameters var1) {
      return new PlaybackInfo(
         this.timeline,
         this.periodId,
         this.requestedContentPositionUs,
         this.discontinuityStartPositionUs,
         this.playbackState,
         this.playbackError,
         this.isLoading,
         this.trackGroups,
         this.trackSelectorResult,
         this.staticMetadata,
         this.loadingMediaPeriodId,
         this.playWhenReady,
         this.playbackSuppressionReason,
         var1,
         this.bufferedPositionUs,
         this.totalBufferedDurationUs,
         this.positionUs,
         this.offloadSchedulingEnabled,
         this.sleepingForOffload
      );
   }

   public PlaybackInfo copyWithPlaybackState(int var1) {
      return new PlaybackInfo(
         this.timeline,
         this.periodId,
         this.requestedContentPositionUs,
         this.discontinuityStartPositionUs,
         var1,
         this.playbackError,
         this.isLoading,
         this.trackGroups,
         this.trackSelectorResult,
         this.staticMetadata,
         this.loadingMediaPeriodId,
         this.playWhenReady,
         this.playbackSuppressionReason,
         this.playbackParameters,
         this.bufferedPositionUs,
         this.totalBufferedDurationUs,
         this.positionUs,
         this.offloadSchedulingEnabled,
         this.sleepingForOffload
      );
   }

   public PlaybackInfo copyWithSleepingForOffload(boolean var1) {
      return new PlaybackInfo(
         this.timeline,
         this.periodId,
         this.requestedContentPositionUs,
         this.discontinuityStartPositionUs,
         this.playbackState,
         this.playbackError,
         this.isLoading,
         this.trackGroups,
         this.trackSelectorResult,
         this.staticMetadata,
         this.loadingMediaPeriodId,
         this.playWhenReady,
         this.playbackSuppressionReason,
         this.playbackParameters,
         this.bufferedPositionUs,
         this.totalBufferedDurationUs,
         this.positionUs,
         this.offloadSchedulingEnabled,
         var1
      );
   }

   public PlaybackInfo copyWithTimeline(Timeline var1) {
      return new PlaybackInfo(
         var1,
         this.periodId,
         this.requestedContentPositionUs,
         this.discontinuityStartPositionUs,
         this.playbackState,
         this.playbackError,
         this.isLoading,
         this.trackGroups,
         this.trackSelectorResult,
         this.staticMetadata,
         this.loadingMediaPeriodId,
         this.playWhenReady,
         this.playbackSuppressionReason,
         this.playbackParameters,
         this.bufferedPositionUs,
         this.totalBufferedDurationUs,
         this.positionUs,
         this.offloadSchedulingEnabled,
         this.sleepingForOffload
      );
   }
}
