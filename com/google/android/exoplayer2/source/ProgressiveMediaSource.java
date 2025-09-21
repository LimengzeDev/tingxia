package com.google.android.exoplayer2.source;

import android.os.Looper;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManagerProvider;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;

public final class ProgressiveMediaSource extends BaseMediaSource implements ProgressiveMediaPeriod.Listener {
   public static final int DEFAULT_LOADING_CHECK_INTERVAL_BYTES = 1048576;
   private final int continueLoadingCheckIntervalBytes;
   private final com.google.android.exoplayer2.upstream.DataSource.Factory dataSourceFactory;
   private final DrmSessionManager drmSessionManager;
   private final LoadErrorHandlingPolicy loadableLoadErrorHandlingPolicy;
   private final MediaItem.LocalConfiguration localConfiguration;
   private final MediaItem mediaItem;
   private final ProgressiveMediaExtractor.Factory progressiveMediaExtractorFactory;
   private long timelineDurationUs;
   private boolean timelineIsLive;
   private boolean timelineIsPlaceholder;
   private boolean timelineIsSeekable;
   private TransferListener transferListener;

   private ProgressiveMediaSource(
      MediaItem var1,
      com.google.android.exoplayer2.upstream.DataSource.Factory var2,
      ProgressiveMediaExtractor.Factory var3,
      DrmSessionManager var4,
      LoadErrorHandlingPolicy var5,
      int var6
   ) {
      this.localConfiguration = (MediaItem.LocalConfiguration)Assertions.checkNotNull(var1.localConfiguration);
      this.mediaItem = var1;
      this.dataSourceFactory = var2;
      this.progressiveMediaExtractorFactory = var3;
      this.drmSessionManager = var4;
      this.loadableLoadErrorHandlingPolicy = var5;
      this.continueLoadingCheckIntervalBytes = var6;
      this.timelineIsPlaceholder = true;
      this.timelineDurationUs = -9223372036854775807L;
   }

   private void notifySourceInfoRefreshed() {
      SinglePeriodTimeline var2 = new SinglePeriodTimeline(this.timelineDurationUs, this.timelineIsSeekable, false, this.timelineIsLive, null, this.mediaItem);
      Object var1 = var2;
      if (this.timelineIsPlaceholder) {
         var1 = new ForwardingTimeline(this, var2) {
            @Override
            public Timeline.Period getPeriod(int var1, Timeline.Period var2, boolean var3) {
               super.getPeriod(var1, var2, var3);
               var2.isPlaceholder = true;
               return var2;
            }

            @Override
            public Timeline.Window getWindow(int var1, Timeline.Window var2, long var3) {
               super.getWindow(var1, var2, var3);
               var2.isPlaceholder = true;
               return var2;
            }
         };
      }

      this.refreshSourceInfo((Timeline)var1);
   }

   @Override
   public MediaPeriod createPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3) {
      DataSource var6 = this.dataSourceFactory.createDataSource();
      TransferListener var5 = this.transferListener;
      if (var5 != null) {
         var6.addTransferListener(var5);
      }

      return new ProgressiveMediaPeriod(
         this.localConfiguration.uri,
         var6,
         this.progressiveMediaExtractorFactory.createProgressiveMediaExtractor(this.getPlayerId()),
         this.drmSessionManager,
         this.createDrmEventDispatcher(var1),
         this.loadableLoadErrorHandlingPolicy,
         this.createEventDispatcher(var1),
         this,
         var2,
         this.localConfiguration.customCacheKey,
         this.continueLoadingCheckIntervalBytes
      );
   }

   @Override
   public MediaItem getMediaItem() {
      return this.mediaItem;
   }

   @Override
   public void maybeThrowSourceInfoRefreshError() {
   }

   @Override
   public void onSourceInfoRefreshed(long var1, boolean var3, boolean var4) {
      long var5 = var1;
      if (var1 == -9223372036854775807L) {
         var5 = this.timelineDurationUs;
      }

      if (this.timelineIsPlaceholder || this.timelineDurationUs != var5 || this.timelineIsSeekable != var3 || this.timelineIsLive != var4) {
         this.timelineDurationUs = var5;
         this.timelineIsSeekable = var3;
         this.timelineIsLive = var4;
         this.timelineIsPlaceholder = false;
         this.notifySourceInfoRefreshed();
      }
   }

   @Override
   protected void prepareSourceInternal(TransferListener var1) {
      this.transferListener = var1;
      this.drmSessionManager.prepare();
      this.drmSessionManager.setPlayer((Looper)Assertions.checkNotNull(Looper.myLooper()), this.getPlayerId());
      this.notifySourceInfoRefreshed();
   }

   @Override
   public void releasePeriod(MediaPeriod var1) {
      ((ProgressiveMediaPeriod)var1).release();
   }

   @Override
   protected void releaseSourceInternal() {
      this.drmSessionManager.release();
   }

   public static final class Factory implements MediaSourceFactory {
      private int continueLoadingCheckIntervalBytes;
      private String customCacheKey;
      private final com.google.android.exoplayer2.upstream.DataSource.Factory dataSourceFactory;
      private DrmSessionManagerProvider drmSessionManagerProvider;
      private LoadErrorHandlingPolicy loadErrorHandlingPolicy;
      private ProgressiveMediaExtractor.Factory progressiveMediaExtractorFactory;
      private Object tag;

      public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory var1) {
         this(var1, new DefaultExtractorsFactory());
      }

      public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory var1, ExtractorsFactory var2) {
         this(var1, new ProgressiveMediaSource$Factory$$ExternalSyntheticLambda0(var2));
      }

      public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory var1, ProgressiveMediaExtractor.Factory var2) {
         this(var1, var2, new DefaultDrmSessionManagerProvider(), new DefaultLoadErrorHandlingPolicy(), 1048576);
      }

      public Factory(
         com.google.android.exoplayer2.upstream.DataSource.Factory var1,
         ProgressiveMediaExtractor.Factory var2,
         DrmSessionManagerProvider var3,
         LoadErrorHandlingPolicy var4,
         int var5
      ) {
         this.dataSourceFactory = var1;
         this.progressiveMediaExtractorFactory = var2;
         this.drmSessionManagerProvider = var3;
         this.loadErrorHandlingPolicy = var4;
         this.continueLoadingCheckIntervalBytes = var5;
      }

      public ProgressiveMediaSource createMediaSource(MediaItem var1) {
         Assertions.checkNotNull(var1.localConfiguration);
         Object var4 = var1.localConfiguration.tag;
         boolean var3 = true;
         boolean var2;
         if (var4 == null && this.tag != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var1.localConfiguration.customCacheKey != null || this.customCacheKey == null) {
            var3 = false;
         }

         if (var2 && var3) {
            var4 = var1.buildUpon().setTag(this.tag).setCustomCacheKey(this.customCacheKey).build();
         } else if (var2) {
            var4 = var1.buildUpon().setTag(this.tag).build();
         } else {
            var4 = var1;
            if (var3) {
               var4 = var1.buildUpon().setCustomCacheKey(this.customCacheKey).build();
            }
         }

         return new ProgressiveMediaSource(
            (MediaItem)var4,
            this.dataSourceFactory,
            this.progressiveMediaExtractorFactory,
            this.drmSessionManagerProvider.get((MediaItem)var4),
            this.loadErrorHandlingPolicy,
            this.continueLoadingCheckIntervalBytes
         );
      }

      @Override
      public int[] getSupportedTypes() {
         return new int[]{4};
      }

      public ProgressiveMediaSource.Factory setContinueLoadingCheckIntervalBytes(int var1) {
         this.continueLoadingCheckIntervalBytes = var1;
         return this;
      }

      public ProgressiveMediaSource.Factory setDrmSessionManagerProvider(DrmSessionManagerProvider var1) {
         if (var1 == null) {
            var1 = new DefaultDrmSessionManagerProvider();
         }

         this.drmSessionManagerProvider = (DrmSessionManagerProvider)var1;
         return this;
      }

      public ProgressiveMediaSource.Factory setLoadErrorHandlingPolicy(LoadErrorHandlingPolicy var1) {
         if (var1 == null) {
            var1 = new DefaultLoadErrorHandlingPolicy();
         }

         this.loadErrorHandlingPolicy = (LoadErrorHandlingPolicy)var1;
         return this;
      }
   }
}
