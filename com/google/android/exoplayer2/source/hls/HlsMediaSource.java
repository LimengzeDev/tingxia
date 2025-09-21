package com.google.android.exoplayer2.source.hls;

import android.os.Looper;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManagerProvider;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.SinglePeriodTimeline;
import com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistParserFactory;
import com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.FilteringHlsPlaylistParserFactory;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMultivariantPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;

public final class HlsMediaSource extends BaseMediaSource implements HlsPlaylistTracker.PrimaryPlaylistListener {
   public static final int METADATA_TYPE_EMSG = 3;
   public static final int METADATA_TYPE_ID3 = 1;
   private final boolean allowChunklessPreparation;
   private final CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
   private final HlsDataSourceFactory dataSourceFactory;
   private final DrmSessionManager drmSessionManager;
   private final long elapsedRealTimeOffsetMs;
   private final HlsExtractorFactory extractorFactory;
   private MediaItem.LiveConfiguration liveConfiguration;
   private final LoadErrorHandlingPolicy loadErrorHandlingPolicy;
   private final MediaItem.LocalConfiguration localConfiguration;
   private final MediaItem mediaItem;
   private TransferListener mediaTransferListener;
   private final int metadataType;
   private final HlsPlaylistTracker playlistTracker;
   private final boolean useSessionKeys;

   static {
      ExoPlayerLibraryInfo.registerModule("goog.exo.hls");
   }

   private HlsMediaSource(
      MediaItem var1,
      HlsDataSourceFactory var2,
      HlsExtractorFactory var3,
      CompositeSequenceableLoaderFactory var4,
      DrmSessionManager var5,
      LoadErrorHandlingPolicy var6,
      HlsPlaylistTracker var7,
      long var8,
      boolean var10,
      int var11,
      boolean var12
   ) {
      this.localConfiguration = (MediaItem.LocalConfiguration)Assertions.checkNotNull(var1.localConfiguration);
      this.mediaItem = var1;
      this.liveConfiguration = var1.liveConfiguration;
      this.dataSourceFactory = var2;
      this.extractorFactory = var3;
      this.compositeSequenceableLoaderFactory = var4;
      this.drmSessionManager = var5;
      this.loadErrorHandlingPolicy = var6;
      this.playlistTracker = var7;
      this.elapsedRealTimeOffsetMs = var8;
      this.allowChunklessPreparation = var10;
      this.metadataType = var11;
      this.useSessionKeys = var12;
   }

   private SinglePeriodTimeline createTimelineForLive(HlsMediaPlaylist var1, long var2, long var4, HlsManifest var6) {
      long var11 = var1.startTimeUs - this.playlistTracker.getInitialStartTimeUs();
      long var7;
      if (var1.hasEndTag) {
         var7 = var11 + var1.durationUs;
      } else {
         var7 = -9223372036854775807L;
      }

      long var13 = this.getLiveEdgeOffsetUs(var1);
      long var9;
      if (this.liveConfiguration.targetOffsetMs != -9223372036854775807L) {
         var9 = Util.msToUs(this.liveConfiguration.targetOffsetMs);
      } else {
         var9 = getTargetLiveOffsetUs(var1, var13);
      }

      this.updateLiveConfiguration(var1, Util.constrainValue(var9, var13, var1.durationUs + var13));
      var9 = this.getLiveWindowDefaultStartPositionUs(var1, var13);
      boolean var15;
      if (var1.playlistType == 2 && var1.hasPositiveStartOffset) {
         var15 = true;
      } else {
         var15 = false;
      }

      return new SinglePeriodTimeline(
         var2,
         var4,
         -9223372036854775807L,
         var7,
         var1.durationUs,
         var11,
         var9,
         true,
         var1.hasEndTag ^ true,
         var15,
         var6,
         this.mediaItem,
         this.liveConfiguration
      );
   }

   private SinglePeriodTimeline createTimelineForOnDemand(HlsMediaPlaylist var1, long var2, long var4, HlsManifest var6) {
      long var7;
      if (var1.startOffsetUs == -9223372036854775807L || var1.segments.isEmpty()) {
         var7 = 0L;
      } else if (!var1.preciseStart && var1.startOffsetUs != var1.durationUs) {
         var7 = findClosestPrecedingSegment(var1.segments, var1.startOffsetUs).relativeStartTimeUs;
      } else {
         var7 = var1.startOffsetUs;
      }

      return new SinglePeriodTimeline(
         var2, var4, -9223372036854775807L, var1.durationUs, var1.durationUs, 0L, var7, true, false, true, var6, this.mediaItem, null
      );
   }

   private static HlsMediaPlaylist.Part findClosestPrecedingIndependentPart(List<HlsMediaPlaylist.Part> var0, long var1) {
      HlsMediaPlaylist.Part var5 = null;
      int var3 = 0;

      while (var3 < var0.size()) {
         HlsMediaPlaylist.Part var6 = (HlsMediaPlaylist.Part)var0.get(var3);
         HlsMediaPlaylist.Part var4;
         if (var6.relativeStartTimeUs <= var1 && var6.isIndependent) {
            var4 = var6;
         } else {
            var4 = var5;
            if (var6.relativeStartTimeUs > var1) {
               break;
            }
         }

         var3++;
         var5 = var4;
      }

      return var5;
   }

   private static HlsMediaPlaylist.Segment findClosestPrecedingSegment(List<HlsMediaPlaylist.Segment> var0, long var1) {
      return (HlsMediaPlaylist.Segment)var0.get(Util.binarySearchFloor(var0, var1, true, true));
   }

   private long getLiveEdgeOffsetUs(HlsMediaPlaylist var1) {
      long var2;
      if (var1.hasProgramDateTime) {
         var2 = Util.msToUs(Util.getNowUnixTimeMs(this.elapsedRealTimeOffsetMs)) - var1.getEndTimeUs();
      } else {
         var2 = 0L;
      }

      return var2;
   }

   private long getLiveWindowDefaultStartPositionUs(HlsMediaPlaylist var1, long var2) {
      if (var1.startOffsetUs != -9223372036854775807L) {
         var2 = var1.startOffsetUs;
      } else {
         var2 = var1.durationUs + var2 - Util.msToUs(this.liveConfiguration.targetOffsetMs);
      }

      if (var1.preciseStart) {
         return var2;
      } else {
         HlsMediaPlaylist.Part var4 = findClosestPrecedingIndependentPart(var1.trailingParts, var2);
         if (var4 != null) {
            return var4.relativeStartTimeUs;
         } else if (var1.segments.isEmpty()) {
            return 0L;
         } else {
            HlsMediaPlaylist.Segment var5 = findClosestPrecedingSegment(var1.segments, var2);
            var4 = findClosestPrecedingIndependentPart(var5.parts, var2);
            return var4 != null ? var4.relativeStartTimeUs : var5.relativeStartTimeUs;
         }
      }
   }

   private static long getTargetLiveOffsetUs(HlsMediaPlaylist var0, long var1) {
      HlsMediaPlaylist.ServerControl var5 = var0.serverControl;
      long var3;
      if (var0.startOffsetUs != -9223372036854775807L) {
         var3 = var0.durationUs - var0.startOffsetUs;
      } else if (var5.partHoldBackUs != -9223372036854775807L && var0.partTargetDurationUs != -9223372036854775807L) {
         var3 = var5.partHoldBackUs;
      } else if (var5.holdBackUs != -9223372036854775807L) {
         var3 = var5.holdBackUs;
      } else {
         var3 = 3L * var0.targetDurationUs;
      }

      return var3 + var1;
   }

   private void updateLiveConfiguration(HlsMediaPlaylist var1, long var2) {
      boolean var6;
      if (this.mediaItem.liveConfiguration.minPlaybackSpeed == -Float.MAX_VALUE
         && this.mediaItem.liveConfiguration.maxPlaybackSpeed == -Float.MAX_VALUE
         && var1.serverControl.holdBackUs == -9223372036854775807L
         && var1.serverControl.partHoldBackUs == -9223372036854775807L) {
         var6 = true;
      } else {
         var6 = false;
      }

      MediaItem.LiveConfiguration.Builder var7 = new MediaItem.LiveConfiguration.Builder().setTargetOffsetMs(Util.usToMs(var2));
      float var5 = 1.0F;
      float var4;
      if (var6) {
         var4 = 1.0F;
      } else {
         var4 = this.liveConfiguration.minPlaybackSpeed;
      }

      MediaItem.LiveConfiguration.Builder var8 = var7.setMinPlaybackSpeed(var4);
      if (var6) {
         var4 = var5;
      } else {
         var4 = this.liveConfiguration.maxPlaybackSpeed;
      }

      this.liveConfiguration = var8.setMaxPlaybackSpeed(var4).build();
   }

   @Override
   public MediaPeriod createPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3) {
      MediaSourceEventListener.EventDispatcher var5 = this.createEventDispatcher(var1);
      DrmSessionEventListener.EventDispatcher var6 = this.createDrmEventDispatcher(var1);
      return new HlsMediaPeriod(
         this.extractorFactory,
         this.playlistTracker,
         this.dataSourceFactory,
         this.mediaTransferListener,
         this.drmSessionManager,
         var6,
         this.loadErrorHandlingPolicy,
         var5,
         var2,
         this.compositeSequenceableLoaderFactory,
         this.allowChunklessPreparation,
         this.metadataType,
         this.useSessionKeys,
         this.getPlayerId()
      );
   }

   @Override
   public MediaItem getMediaItem() {
      return this.mediaItem;
   }

   @Override
   public void maybeThrowSourceInfoRefreshError() throws IOException {
      this.playlistTracker.maybeThrowPrimaryPlaylistRefreshError();
   }

   @Override
   public void onPrimaryPlaylistRefreshed(HlsMediaPlaylist var1) {
      long var2;
      if (var1.hasProgramDateTime) {
         var2 = Util.usToMs(var1.startTimeUs);
      } else {
         var2 = -9223372036854775807L;
      }

      long var4;
      if (var1.playlistType != 2 && var1.playlistType != 1) {
         var4 = -9223372036854775807L;
      } else {
         var4 = var2;
      }

      HlsManifest var6 = new HlsManifest((HlsMultivariantPlaylist)Assertions.checkNotNull(this.playlistTracker.getMultivariantPlaylist()), var1);
      SinglePeriodTimeline var7;
      if (this.playlistTracker.isLive()) {
         var7 = this.createTimelineForLive(var1, var4, var2, var6);
      } else {
         var7 = this.createTimelineForOnDemand(var1, var4, var2, var6);
      }

      this.refreshSourceInfo(var7);
   }

   @Override
   protected void prepareSourceInternal(TransferListener var1) {
      this.mediaTransferListener = var1;
      this.drmSessionManager.prepare();
      this.drmSessionManager.setPlayer((Looper)Assertions.checkNotNull(Looper.myLooper()), this.getPlayerId());
      MediaSourceEventListener.EventDispatcher var2 = this.createEventDispatcher(null);
      this.playlistTracker.start(this.localConfiguration.uri, var2, this);
   }

   @Override
   public void releasePeriod(MediaPeriod var1) {
      ((HlsMediaPeriod)var1).release();
   }

   @Override
   protected void releaseSourceInternal() {
      this.playlistTracker.stop();
      this.drmSessionManager.release();
   }

   public static final class Factory implements MediaSourceFactory {
      private boolean allowChunklessPreparation;
      private CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
      private DrmSessionManagerProvider drmSessionManagerProvider;
      private long elapsedRealTimeOffsetMs;
      private HlsExtractorFactory extractorFactory;
      private final HlsDataSourceFactory hlsDataSourceFactory;
      private LoadErrorHandlingPolicy loadErrorHandlingPolicy;
      private int metadataType;
      private HlsPlaylistParserFactory playlistParserFactory;
      private HlsPlaylistTracker.Factory playlistTrackerFactory;
      private boolean useSessionKeys;

      public Factory(HlsDataSourceFactory var1) {
         this.hlsDataSourceFactory = (HlsDataSourceFactory)Assertions.checkNotNull(var1);
         this.drmSessionManagerProvider = new DefaultDrmSessionManagerProvider();
         this.playlistParserFactory = new DefaultHlsPlaylistParserFactory();
         this.playlistTrackerFactory = DefaultHlsPlaylistTracker.FACTORY;
         this.extractorFactory = HlsExtractorFactory.DEFAULT;
         this.loadErrorHandlingPolicy = new DefaultLoadErrorHandlingPolicy();
         this.compositeSequenceableLoaderFactory = new DefaultCompositeSequenceableLoaderFactory();
         this.metadataType = 1;
         this.elapsedRealTimeOffsetMs = -9223372036854775807L;
         this.allowChunklessPreparation = true;
      }

      public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory var1) {
         this(new DefaultHlsDataSourceFactory(var1));
      }

      public HlsMediaSource createMediaSource(MediaItem var1) {
         Assertions.checkNotNull(var1.localConfiguration);
         HlsPlaylistParserFactory var3 = this.playlistParserFactory;
         List var4 = var1.localConfiguration.streamKeys;
         Object var2 = var3;
         if (!var4.isEmpty()) {
            var2 = new FilteringHlsPlaylistParserFactory(var3, var4);
         }

         HlsDataSourceFactory var6 = this.hlsDataSourceFactory;
         HlsExtractorFactory var5 = this.extractorFactory;
         CompositeSequenceableLoaderFactory var8 = this.compositeSequenceableLoaderFactory;
         DrmSessionManager var9 = this.drmSessionManagerProvider.get(var1);
         LoadErrorHandlingPolicy var7 = this.loadErrorHandlingPolicy;
         return new HlsMediaSource(
            var1,
            var6,
            var5,
            var8,
            var9,
            var7,
            this.playlistTrackerFactory.createTracker(this.hlsDataSourceFactory, var7, (HlsPlaylistParserFactory)var2),
            this.elapsedRealTimeOffsetMs,
            this.allowChunklessPreparation,
            this.metadataType,
            this.useSessionKeys
         );
      }

      @Override
      public int[] getSupportedTypes() {
         return new int[]{2};
      }

      public HlsMediaSource.Factory setAllowChunklessPreparation(boolean var1) {
         this.allowChunklessPreparation = var1;
         return this;
      }

      public HlsMediaSource.Factory setCompositeSequenceableLoaderFactory(CompositeSequenceableLoaderFactory var1) {
         if (var1 == null) {
            var1 = new DefaultCompositeSequenceableLoaderFactory();
         }

         this.compositeSequenceableLoaderFactory = (CompositeSequenceableLoaderFactory)var1;
         return this;
      }

      public HlsMediaSource.Factory setDrmSessionManagerProvider(DrmSessionManagerProvider var1) {
         if (var1 == null) {
            var1 = new DefaultDrmSessionManagerProvider();
         }

         this.drmSessionManagerProvider = (DrmSessionManagerProvider)var1;
         return this;
      }

      HlsMediaSource.Factory setElapsedRealTimeOffsetMs(long var1) {
         this.elapsedRealTimeOffsetMs = var1;
         return this;
      }

      public HlsMediaSource.Factory setExtractorFactory(HlsExtractorFactory var1) {
         if (var1 == null) {
            var1 = HlsExtractorFactory.DEFAULT;
         }

         this.extractorFactory = var1;
         return this;
      }

      public HlsMediaSource.Factory setLoadErrorHandlingPolicy(LoadErrorHandlingPolicy var1) {
         if (var1 == null) {
            var1 = new DefaultLoadErrorHandlingPolicy();
         }

         this.loadErrorHandlingPolicy = (LoadErrorHandlingPolicy)var1;
         return this;
      }

      public HlsMediaSource.Factory setMetadataType(int var1) {
         this.metadataType = var1;
         return this;
      }

      public HlsMediaSource.Factory setPlaylistParserFactory(HlsPlaylistParserFactory var1) {
         if (var1 == null) {
            var1 = new DefaultHlsPlaylistParserFactory();
         }

         this.playlistParserFactory = (HlsPlaylistParserFactory)var1;
         return this;
      }

      public HlsMediaSource.Factory setPlaylistTrackerFactory(HlsPlaylistTracker.Factory var1) {
         if (var1 == null) {
            var1 = DefaultHlsPlaylistTracker.FACTORY;
         }

         this.playlistTrackerFactory = var1;
         return this;
      }

      public HlsMediaSource.Factory setUseSessionKeys(boolean var1) {
         this.useSessionKeys = var1;
         return this;
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface MetadataType {
   }
}
