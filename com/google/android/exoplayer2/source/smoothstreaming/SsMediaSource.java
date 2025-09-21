package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManagerProvider;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.offline.FilteringManifestParser;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.SinglePeriodTimeline;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.Loader$Callback;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy.LoadErrorInfo;
import com.google.android.exoplayer2.upstream.Loader.LoadErrorAction;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower.Dummy;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class SsMediaSource extends BaseMediaSource implements Loader$Callback<ParsingLoadable<SsManifest>> {
   public static final long DEFAULT_LIVE_PRESENTATION_DELAY_MS = 30000L;
   private static final int MINIMUM_MANIFEST_REFRESH_PERIOD_MS = 5000;
   private static final long MIN_LIVE_DEFAULT_START_POSITION_US = 5000000L;
   private final SsChunkSource.Factory chunkSourceFactory;
   private final CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
   private final DrmSessionManager drmSessionManager;
   private final long livePresentationDelayMs;
   private final LoadErrorHandlingPolicy loadErrorHandlingPolicy;
   private final MediaItem.LocalConfiguration localConfiguration;
   private SsManifest manifest;
   private DataSource manifestDataSource;
   private final com.google.android.exoplayer2.upstream.DataSource.Factory manifestDataSourceFactory;
   private final MediaSourceEventListener.EventDispatcher manifestEventDispatcher;
   private long manifestLoadStartTimestamp;
   private Loader manifestLoader;
   private LoaderErrorThrower manifestLoaderErrorThrower;
   private final ParsingLoadable$Parser<? extends SsManifest> manifestParser;
   private Handler manifestRefreshHandler;
   private final Uri manifestUri;
   private final MediaItem mediaItem;
   private final ArrayList<SsMediaPeriod> mediaPeriods;
   private TransferListener mediaTransferListener;
   private final boolean sideloadedManifest;

   static {
      ExoPlayerLibraryInfo.registerModule("goog.exo.smoothstreaming");
   }

   private SsMediaSource(
      MediaItem var1,
      SsManifest var2,
      com.google.android.exoplayer2.upstream.DataSource.Factory var3,
      ParsingLoadable$Parser<? extends SsManifest> var4,
      SsChunkSource.Factory var5,
      CompositeSequenceableLoaderFactory var6,
      DrmSessionManager var7,
      LoadErrorHandlingPolicy var8,
      long var9
   ) {
      boolean var12 = false;
      boolean var11;
      if (var2 != null && var2.isLive) {
         var11 = false;
      } else {
         var11 = true;
      }

      Assertions.checkState(var11);
      this.mediaItem = var1;
      MediaItem.LocalConfiguration var13 = (MediaItem.LocalConfiguration)Assertions.checkNotNull(var1.localConfiguration);
      this.localConfiguration = var13;
      this.manifest = var2;
      Uri var14;
      if (var13.uri.equals(Uri.EMPTY)) {
         var14 = null;
      } else {
         var14 = Util.fixSmoothStreamingIsmManifestUri(var13.uri);
      }

      this.manifestUri = var14;
      this.manifestDataSourceFactory = var3;
      this.manifestParser = var4;
      this.chunkSourceFactory = var5;
      this.compositeSequenceableLoaderFactory = var6;
      this.drmSessionManager = var7;
      this.loadErrorHandlingPolicy = var8;
      this.livePresentationDelayMs = var9;
      this.manifestEventDispatcher = this.createEventDispatcher(null);
      var11 = var12;
      if (var2 != null) {
         var11 = true;
      }

      this.sideloadedManifest = var11;
      this.mediaPeriods = new ArrayList<>();
   }

   private void processManifest() {
      for (int var1 = 0; var1 < this.mediaPeriods.size(); var1++) {
         this.mediaPeriods.get(var1).updateManifest(this.manifest);
      }

      long var5 = Long.MIN_VALUE;
      SsManifest.StreamElement[] var11 = this.manifest.streamElements;
      int var2 = var11.length;
      long var3 = Long.MAX_VALUE;
      int var13 = 0;

      while (var13 < var2) {
         SsManifest.StreamElement var12 = var11[var13];
         long var9 = var5;
         long var7 = var3;
         if (var12.chunkCount > 0) {
            var7 = Math.min(var3, var12.getStartTimeUs(0));
            var9 = Math.max(var5, var12.getStartTimeUs(var12.chunkCount - 1) + var12.getChunkDurationUs(var12.chunkCount - 1));
         }

         var13++;
         var5 = var9;
         var3 = var7;
      }

      SinglePeriodTimeline var20;
      if (var3 == Long.MAX_VALUE) {
         if (this.manifest.isLive) {
            var3 = -9223372036854775807L;
         } else {
            var3 = 0L;
         }

         var20 = new SinglePeriodTimeline(var3, 0L, 0L, 0L, true, this.manifest.isLive, this.manifest.isLive, this.manifest, this.mediaItem);
      } else if (this.manifest.isLive) {
         long var18 = var3;
         if (this.manifest.dvrWindowLengthUs != -9223372036854775807L) {
            var18 = var3;
            if (this.manifest.dvrWindowLengthUs > 0L) {
               var18 = Math.max(var3, var5 - this.manifest.dvrWindowLengthUs);
            }
         }

         long var19 = var5 - var18;
         var5 = var19 - Util.msToUs(this.livePresentationDelayMs);
         var3 = var5;
         if (var5 < 5000000L) {
            var3 = Math.min(5000000L, var19 / 2L);
         }

         var20 = new SinglePeriodTimeline(-9223372036854775807L, var19, var18, var3, true, true, true, this.manifest, this.mediaItem);
      } else {
         if (this.manifest.durationUs != -9223372036854775807L) {
            var5 = this.manifest.durationUs;
         } else {
            var5 -= var3;
         }

         var20 = new SinglePeriodTimeline(var3 + var5, var5, var3, 0L, true, false, false, this.manifest, this.mediaItem);
      }

      this.refreshSourceInfo(var20);
   }

   private void scheduleManifestRefresh() {
      if (this.manifest.isLive) {
         long var1 = Math.max(0L, this.manifestLoadStartTimestamp + 5000L - SystemClock.elapsedRealtime());
         this.manifestRefreshHandler.postDelayed(new SsMediaSource$$ExternalSyntheticLambda0(this), var1);
      }
   }

   private void startLoadingManifest() {
      if (!this.manifestLoader.hasFatalError()) {
         ParsingLoadable var3 = new ParsingLoadable(this.manifestDataSource, this.manifestUri, 4, this.manifestParser);
         long var1 = this.manifestLoader.startLoading(var3, this, this.loadErrorHandlingPolicy.getMinimumLoadableRetryCount(var3.type));
         this.manifestEventDispatcher.loadStarted(new LoadEventInfo(var3.loadTaskId, var3.dataSpec, var1), var3.type);
      }
   }

   @Override
   public MediaPeriod createPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3) {
      MediaSourceEventListener.EventDispatcher var5 = this.createEventDispatcher(var1);
      DrmSessionEventListener.EventDispatcher var6 = this.createDrmEventDispatcher(var1);
      SsMediaPeriod var7 = new SsMediaPeriod(
         this.manifest,
         this.chunkSourceFactory,
         this.mediaTransferListener,
         this.compositeSequenceableLoaderFactory,
         this.drmSessionManager,
         var6,
         this.loadErrorHandlingPolicy,
         var5,
         this.manifestLoaderErrorThrower,
         var2
      );
      this.mediaPeriods.add(var7);
      return var7;
   }

   @Override
   public MediaItem getMediaItem() {
      return this.mediaItem;
   }

   @Override
   public void maybeThrowSourceInfoRefreshError() throws IOException {
      this.manifestLoaderErrorThrower.maybeThrowError();
   }

   public void onLoadCanceled(ParsingLoadable<SsManifest> var1, long var2, long var4, boolean var6) {
      LoadEventInfo var7 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var1.bytesLoaded());
      this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      this.manifestEventDispatcher.loadCanceled(var7, var1.type);
   }

   public void onLoadCompleted(ParsingLoadable<SsManifest> var1, long var2, long var4) {
      LoadEventInfo var6 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var1.bytesLoaded());
      this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      this.manifestEventDispatcher.loadCompleted(var6, var1.type);
      this.manifest = (SsManifest)var1.getResult();
      this.manifestLoadStartTimestamp = var2 - var4;
      this.processManifest();
      this.scheduleManifestRefresh();
   }

   public LoadErrorAction onLoadError(ParsingLoadable<SsManifest> var1, long var2, long var4, IOException var6, int var7) {
      LoadEventInfo var10 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var1.bytesLoaded());
      MediaLoadData var9 = new MediaLoadData(var1.type);
      var2 = this.loadErrorHandlingPolicy.getRetryDelayMsFor(new LoadErrorInfo(var10, var9, var6, var7));
      LoadErrorAction var12;
      if (var2 == -9223372036854775807L) {
         var12 = Loader.DONT_RETRY_FATAL;
      } else {
         var12 = Loader.createRetryAction(false, var2);
      }

      boolean var8 = var12.isRetry() ^ true;
      this.manifestEventDispatcher.loadError(var10, var1.type, var6, var8);
      if (var8) {
         this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      }

      return var12;
   }

   @Override
   protected void prepareSourceInternal(TransferListener var1) {
      this.mediaTransferListener = var1;
      this.drmSessionManager.prepare();
      this.drmSessionManager.setPlayer(Looper.myLooper(), this.getPlayerId());
      if (this.sideloadedManifest) {
         this.manifestLoaderErrorThrower = new Dummy();
         this.processManifest();
      } else {
         this.manifestDataSource = this.manifestDataSourceFactory.createDataSource();
         Loader var2 = new Loader("SsMediaSource");
         this.manifestLoader = var2;
         this.manifestLoaderErrorThrower = var2;
         this.manifestRefreshHandler = Util.createHandlerForCurrentLooper();
         this.startLoadingManifest();
      }
   }

   @Override
   public void releasePeriod(MediaPeriod var1) {
      ((SsMediaPeriod)var1).release();
      this.mediaPeriods.remove(var1);
   }

   @Override
   protected void releaseSourceInternal() {
      SsManifest var1;
      if (this.sideloadedManifest) {
         var1 = this.manifest;
      } else {
         var1 = null;
      }

      this.manifest = var1;
      this.manifestDataSource = null;
      this.manifestLoadStartTimestamp = 0L;
      Loader var2 = this.manifestLoader;
      if (var2 != null) {
         var2.release();
         this.manifestLoader = null;
      }

      Handler var3 = this.manifestRefreshHandler;
      if (var3 != null) {
         var3.removeCallbacksAndMessages(null);
         this.manifestRefreshHandler = null;
      }

      this.drmSessionManager.release();
   }

   public static final class Factory implements MediaSourceFactory {
      private final SsChunkSource.Factory chunkSourceFactory;
      private CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
      private DrmSessionManagerProvider drmSessionManagerProvider;
      private long livePresentationDelayMs;
      private LoadErrorHandlingPolicy loadErrorHandlingPolicy;
      private final com.google.android.exoplayer2.upstream.DataSource.Factory manifestDataSourceFactory;
      private ParsingLoadable$Parser<? extends SsManifest> manifestParser;

      public Factory(SsChunkSource.Factory var1, com.google.android.exoplayer2.upstream.DataSource.Factory var2) {
         this.chunkSourceFactory = (SsChunkSource.Factory)Assertions.checkNotNull(var1);
         this.manifestDataSourceFactory = var2;
         this.drmSessionManagerProvider = new DefaultDrmSessionManagerProvider();
         this.loadErrorHandlingPolicy = new DefaultLoadErrorHandlingPolicy();
         this.livePresentationDelayMs = 30000L;
         this.compositeSequenceableLoaderFactory = new DefaultCompositeSequenceableLoaderFactory();
      }

      public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory var1) {
         this(new DefaultSsChunkSource.Factory(var1), var1);
      }

      public SsMediaSource createMediaSource(MediaItem var1) {
         Assertions.checkNotNull(var1.localConfiguration);
         ParsingLoadable$Parser var3 = this.manifestParser;
         Object var2 = var3;
         if (var3 == null) {
            var2 = new SsManifestParser();
         }

         List var4 = var1.localConfiguration.streamKeys;
         if (!var4.isEmpty()) {
            var2 = new FilteringManifestParser((ParsingLoadable$Parser)var2, var4);
         }

         return new SsMediaSource(
            var1,
            null,
            this.manifestDataSourceFactory,
            (ParsingLoadable$Parser)var2,
            this.chunkSourceFactory,
            this.compositeSequenceableLoaderFactory,
            this.drmSessionManagerProvider.get(var1),
            this.loadErrorHandlingPolicy,
            this.livePresentationDelayMs
         );
      }

      public SsMediaSource createMediaSource(SsManifest var1) {
         return this.createMediaSource(var1, MediaItem.fromUri(Uri.EMPTY));
      }

      public SsMediaSource createMediaSource(SsManifest var1, MediaItem var2) {
         boolean var4 = var1.isLive;
         boolean var3 = true;
         Assertions.checkArgument(var4 ^ true);
         Object var6;
         if (var2.localConfiguration != null) {
            var6 = var2.localConfiguration.streamKeys;
         } else {
            var6 = ImmutableList.of();
         }

         var1 = var1;
         if (!var6.isEmpty()) {
            var1 = var1.copy((List<StreamKey>)var6);
         }

         if (var2.localConfiguration == null) {
            var3 = false;
         }

         MediaItem.Builder var10 = var2.buildUpon().setMimeType("application/vnd.ms-sstr+xml");
         Uri var8;
         if (var3) {
            var8 = var2.localConfiguration.uri;
         } else {
            var8 = Uri.EMPTY;
         }

         var2 = var10.setUri(var8).build();
         return new SsMediaSource(
            var2,
            var1,
            null,
            null,
            this.chunkSourceFactory,
            this.compositeSequenceableLoaderFactory,
            this.drmSessionManagerProvider.get(var2),
            this.loadErrorHandlingPolicy,
            this.livePresentationDelayMs
         );
      }

      @Override
      public int[] getSupportedTypes() {
         return new int[]{1};
      }

      public SsMediaSource.Factory setCompositeSequenceableLoaderFactory(CompositeSequenceableLoaderFactory var1) {
         if (var1 == null) {
            var1 = new DefaultCompositeSequenceableLoaderFactory();
         }

         this.compositeSequenceableLoaderFactory = (CompositeSequenceableLoaderFactory)var1;
         return this;
      }

      public SsMediaSource.Factory setDrmSessionManagerProvider(DrmSessionManagerProvider var1) {
         if (var1 == null) {
            var1 = new DefaultDrmSessionManagerProvider();
         }

         this.drmSessionManagerProvider = (DrmSessionManagerProvider)var1;
         return this;
      }

      public SsMediaSource.Factory setLivePresentationDelayMs(long var1) {
         this.livePresentationDelayMs = var1;
         return this;
      }

      public SsMediaSource.Factory setLoadErrorHandlingPolicy(LoadErrorHandlingPolicy var1) {
         if (var1 == null) {
            var1 = new DefaultLoadErrorHandlingPolicy();
         }

         this.loadErrorHandlingPolicy = (LoadErrorHandlingPolicy)var1;
         return this;
      }

      public SsMediaSource.Factory setManifestParser(ParsingLoadable$Parser<? extends SsManifest> var1) {
         this.manifestParser = var1;
         return this;
      }
   }
}
