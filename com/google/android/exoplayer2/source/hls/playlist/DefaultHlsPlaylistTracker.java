package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.net.Uri.Builder;
import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.hls.HlsDataSourceFactory;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.Loader$Callback;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;
import com.google.android.exoplayer2.upstream.HttpDataSource.InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy.FallbackOptions;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy.FallbackSelection;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy.LoadErrorInfo;
import com.google.android.exoplayer2.upstream.Loader.LoadErrorAction;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.Iterables;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class DefaultHlsPlaylistTracker implements HlsPlaylistTracker, Loader$Callback<ParsingLoadable<HlsPlaylist>> {
   public static final double DEFAULT_PLAYLIST_STUCK_TARGET_DURATION_COEFFICIENT = 3.5;
   public static final HlsPlaylistTracker.Factory FACTORY = DefaultHlsPlaylistTracker$$ExternalSyntheticLambda0.INSTANCE;
   private final HlsDataSourceFactory dataSourceFactory;
   private MediaSourceEventListener.EventDispatcher eventDispatcher;
   private Loader initialPlaylistLoader;
   private long initialStartTimeUs;
   private boolean isLive;
   private final CopyOnWriteArrayList<HlsPlaylistTracker.PlaylistEventListener> listeners;
   private final LoadErrorHandlingPolicy loadErrorHandlingPolicy;
   private HlsMultivariantPlaylist multivariantPlaylist;
   private final HashMap<Uri, DefaultHlsPlaylistTracker.MediaPlaylistBundle> playlistBundles;
   private final HlsPlaylistParserFactory playlistParserFactory;
   private Handler playlistRefreshHandler;
   private final double playlistStuckTargetDurationCoefficient;
   private HlsMediaPlaylist primaryMediaPlaylistSnapshot;
   private Uri primaryMediaPlaylistUrl;
   private HlsPlaylistTracker.PrimaryPlaylistListener primaryPlaylistListener;

   public DefaultHlsPlaylistTracker(HlsDataSourceFactory var1, LoadErrorHandlingPolicy var2, HlsPlaylistParserFactory var3) {
      this(var1, var2, var3, 3.5);
   }

   public DefaultHlsPlaylistTracker(HlsDataSourceFactory var1, LoadErrorHandlingPolicy var2, HlsPlaylistParserFactory var3, double var4) {
      this.dataSourceFactory = var1;
      this.playlistParserFactory = var3;
      this.loadErrorHandlingPolicy = var2;
      this.playlistStuckTargetDurationCoefficient = var4;
      this.listeners = new CopyOnWriteArrayList<>();
      this.playlistBundles = new HashMap<>();
      this.initialStartTimeUs = -9223372036854775807L;
   }

   private void createBundles(List<Uri> var1) {
      int var3 = var1.size();

      for (int var2 = 0; var2 < var3; var2++) {
         Uri var4 = (Uri)var1.get(var2);
         DefaultHlsPlaylistTracker.MediaPlaylistBundle var5 = new DefaultHlsPlaylistTracker.MediaPlaylistBundle(this, var4);
         this.playlistBundles.put(var4, var5);
      }
   }

   private static HlsMediaPlaylist.Segment getFirstOldOverlappingSegment(HlsMediaPlaylist var0, HlsMediaPlaylist var1) {
      int var2 = (int)(var1.mediaSequence - var0.mediaSequence);
      List var3 = var0.segments;
      HlsMediaPlaylist.Segment var4;
      if (var2 < var3.size()) {
         var4 = (HlsMediaPlaylist.Segment)var3.get(var2);
      } else {
         var4 = null;
      }

      return var4;
   }

   private HlsMediaPlaylist getLatestPlaylistSnapshot(HlsMediaPlaylist var1, HlsMediaPlaylist var2) {
      if (!var2.isNewerThan(var1)) {
         HlsMediaPlaylist var3 = var1;
         if (var2.hasEndTag) {
            var3 = var1.copyWithEndTag();
         }

         return var3;
      } else {
         return var2.copyWith(this.getLoadedPlaylistStartTimeUs(var1, var2), this.getLoadedPlaylistDiscontinuitySequence(var1, var2));
      }
   }

   private int getLoadedPlaylistDiscontinuitySequence(HlsMediaPlaylist var1, HlsMediaPlaylist var2) {
      if (var2.hasDiscontinuitySequence) {
         return var2.discontinuitySequence;
      } else {
         HlsMediaPlaylist var4 = this.primaryMediaPlaylistSnapshot;
         int var3;
         if (var4 != null) {
            var3 = var4.discontinuitySequence;
         } else {
            var3 = 0;
         }

         if (var1 == null) {
            return var3;
         } else {
            HlsMediaPlaylist.Segment var5 = getFirstOldOverlappingSegment(var1, var2);
            return var5 != null ? var1.discontinuitySequence + var5.relativeDiscontinuitySequence - var2.segments.get(0).relativeDiscontinuitySequence : var3;
         }
      }
   }

   private long getLoadedPlaylistStartTimeUs(HlsMediaPlaylist var1, HlsMediaPlaylist var2) {
      if (var2.hasProgramDateTime) {
         return var2.startTimeUs;
      } else {
         HlsMediaPlaylist var6 = this.primaryMediaPlaylistSnapshot;
         long var4;
         if (var6 != null) {
            var4 = var6.startTimeUs;
         } else {
            var4 = 0L;
         }

         if (var1 == null) {
            return var4;
         } else {
            int var3 = var1.segments.size();
            HlsMediaPlaylist.Segment var7 = getFirstOldOverlappingSegment(var1, var2);
            if (var7 != null) {
               return var1.startTimeUs + var7.relativeStartTimeUs;
            } else {
               return (long)var3 == var2.mediaSequence - var1.mediaSequence ? var1.getEndTimeUs() : var4;
            }
         }
      }
   }

   private Uri getRequestUriForPrimaryChange(Uri var1) {
      HlsMediaPlaylist var3 = this.primaryMediaPlaylistSnapshot;
      Uri var2 = var1;
      if (var3 != null) {
         var2 = var1;
         if (var3.serverControl.canBlockReload) {
            HlsMediaPlaylist.RenditionReport var5 = this.primaryMediaPlaylistSnapshot.renditionReports.get(var1);
            var2 = var1;
            if (var5 != null) {
               Builder var4 = var1.buildUpon();
               var4.appendQueryParameter("_HLS_msn", String.valueOf(var5.lastMediaSequence));
               if (var5.lastPartIndex != -1) {
                  var4.appendQueryParameter("_HLS_part", String.valueOf(var5.lastPartIndex));
               }

               var2 = var4.build();
            }
         }
      }

      return var2;
   }

   private boolean isVariantUrl(Uri var1) {
      List var3 = this.multivariantPlaylist.variants;

      for (int var2 = 0; var2 < var3.size(); var2++) {
         if (var1.equals(((HlsMultivariantPlaylist.Variant)var3.get(var2)).url)) {
            return true;
         }
      }

      return false;
   }

   private boolean maybeSelectNewPrimaryUrl() {
      List var6 = this.multivariantPlaylist.variants;
      int var2 = var6.size();
      long var3 = SystemClock.elapsedRealtime();

      for (int var1 = 0; var1 < var2; var1++) {
         DefaultHlsPlaylistTracker.MediaPlaylistBundle var5 = (DefaultHlsPlaylistTracker.MediaPlaylistBundle)Assertions.checkNotNull(
            this.playlistBundles.get(((HlsMultivariantPlaylist.Variant)var6.get(var1)).url)
         );
         if (var3 > var5.excludeUntilMs) {
            Uri var7 = var5.playlistUrl;
            this.primaryMediaPlaylistUrl = var7;
            var5.loadPlaylistInternal(this.getRequestUriForPrimaryChange(var7));
            return true;
         }
      }

      return false;
   }

   private void maybeSetPrimaryUrl(Uri var1) {
      if (!var1.equals(this.primaryMediaPlaylistUrl) && this.isVariantUrl(var1)) {
         HlsMediaPlaylist var2 = this.primaryMediaPlaylistSnapshot;
         if (var2 == null || !var2.hasEndTag) {
            this.primaryMediaPlaylistUrl = var1;
            DefaultHlsPlaylistTracker.MediaPlaylistBundle var3 = this.playlistBundles.get(var1);
            var2 = var3.playlistSnapshot;
            if (var2 != null && var2.hasEndTag) {
               this.primaryMediaPlaylistSnapshot = var2;
               this.primaryPlaylistListener.onPrimaryPlaylistRefreshed(var2);
            } else {
               var3.loadPlaylistInternal(this.getRequestUriForPrimaryChange(var1));
            }
         }
      }
   }

   private boolean notifyPlaylistError(Uri var1, LoadErrorInfo var2, boolean var3) {
      Iterator var5 = this.listeners.iterator();
      boolean var4 = false;

      while (var5.hasNext()) {
         var4 |= ((HlsPlaylistTracker.PlaylistEventListener)var5.next()).onPlaylistError(var1, var2, var3) ^ true;
      }

      return var4;
   }

   private void onPlaylistUpdated(Uri var1, HlsMediaPlaylist var2) {
      if (var1.equals(this.primaryMediaPlaylistUrl)) {
         if (this.primaryMediaPlaylistSnapshot == null) {
            this.isLive = var2.hasEndTag ^ true;
            this.initialStartTimeUs = var2.startTimeUs;
         }

         this.primaryMediaPlaylistSnapshot = var2;
         this.primaryPlaylistListener.onPrimaryPlaylistRefreshed(var2);
      }

      Iterator var3 = this.listeners.iterator();

      while (var3.hasNext()) {
         ((HlsPlaylistTracker.PlaylistEventListener)var3.next()).onPlaylistChanged();
      }
   }

   @Override
   public void addListener(HlsPlaylistTracker.PlaylistEventListener var1) {
      Assertions.checkNotNull(var1);
      this.listeners.add(var1);
   }

   @Override
   public boolean excludeMediaPlaylist(Uri var1, long var2) {
      DefaultHlsPlaylistTracker.MediaPlaylistBundle var4 = this.playlistBundles.get(var1);
      return var4 != null ? var4.excludePlaylist(var2) ^ true : false;
   }

   @Override
   public long getInitialStartTimeUs() {
      return this.initialStartTimeUs;
   }

   @Override
   public HlsMultivariantPlaylist getMultivariantPlaylist() {
      return this.multivariantPlaylist;
   }

   @Override
   public HlsMediaPlaylist getPlaylistSnapshot(Uri var1, boolean var2) {
      HlsMediaPlaylist var3 = this.playlistBundles.get(var1).getPlaylistSnapshot();
      if (var3 != null && var2) {
         this.maybeSetPrimaryUrl(var1);
      }

      return var3;
   }

   @Override
   public boolean isLive() {
      return this.isLive;
   }

   @Override
   public boolean isSnapshotValid(Uri var1) {
      return this.playlistBundles.get(var1).isSnapshotValid();
   }

   @Override
   public void maybeThrowPlaylistRefreshError(Uri var1) throws IOException {
      this.playlistBundles.get(var1).maybeThrowPlaylistRefreshError();
   }

   @Override
   public void maybeThrowPrimaryPlaylistRefreshError() throws IOException {
      Loader var1 = this.initialPlaylistLoader;
      if (var1 != null) {
         var1.maybeThrowError();
      }

      Uri var2 = this.primaryMediaPlaylistUrl;
      if (var2 != null) {
         this.maybeThrowPlaylistRefreshError(var2);
      }
   }

   public void onLoadCanceled(ParsingLoadable<HlsPlaylist> var1, long var2, long var4, boolean var6) {
      LoadEventInfo var7 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var1.bytesLoaded());
      this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      this.eventDispatcher.loadCanceled(var7, 4);
   }

   public void onLoadCompleted(ParsingLoadable<HlsPlaylist> var1, long var2, long var4) {
      HlsPlaylist var8 = (HlsPlaylist)var1.getResult();
      boolean var6 = var8 instanceof HlsMediaPlaylist;
      HlsMultivariantPlaylist var7;
      if (var6) {
         var7 = HlsMultivariantPlaylist.createSingleVariantMultivariantPlaylist(var8.baseUri);
      } else {
         var7 = (HlsMultivariantPlaylist)var8;
      }

      this.multivariantPlaylist = var7;
      this.primaryMediaPlaylistUrl = var7.variants.get(0).url;
      this.listeners.add(new DefaultHlsPlaylistTracker.FirstPrimaryMediaPlaylistListener(this));
      this.createBundles(var7.mediaPlaylistUrls);
      LoadEventInfo var9 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var1.bytesLoaded());
      DefaultHlsPlaylistTracker.MediaPlaylistBundle var10 = this.playlistBundles.get(this.primaryMediaPlaylistUrl);
      if (var6) {
         var10.processLoadedPlaylist((HlsMediaPlaylist)var8, var9);
      } else {
         var10.loadPlaylist();
      }

      this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      this.eventDispatcher.loadCompleted(var9, 4);
   }

   public LoadErrorAction onLoadError(ParsingLoadable<HlsPlaylist> var1, long var2, long var4, IOException var6, int var7) {
      LoadEventInfo var10 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var1.bytesLoaded());
      MediaLoadData var9 = new MediaLoadData(var1.type);
      var2 = this.loadErrorHandlingPolicy.getRetryDelayMsFor(new LoadErrorInfo(var10, var9, var6, var7));
      boolean var8;
      if (var2 == -9223372036854775807L) {
         var8 = true;
      } else {
         var8 = false;
      }

      this.eventDispatcher.loadError(var10, var1.type, var6, var8);
      if (var8) {
         this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      }

      LoadErrorAction var11;
      if (var8) {
         var11 = Loader.DONT_RETRY_FATAL;
      } else {
         var11 = Loader.createRetryAction(false, var2);
      }

      return var11;
   }

   @Override
   public void refreshPlaylist(Uri var1) {
      this.playlistBundles.get(var1).loadPlaylist();
   }

   @Override
   public void removeListener(HlsPlaylistTracker.PlaylistEventListener var1) {
      this.listeners.remove(var1);
   }

   @Override
   public void start(Uri var1, MediaSourceEventListener.EventDispatcher var2, HlsPlaylistTracker.PrimaryPlaylistListener var3) {
      this.playlistRefreshHandler = Util.createHandlerForCurrentLooper();
      this.eventDispatcher = var2;
      this.primaryPlaylistListener = var3;
      ParsingLoadable var7 = new ParsingLoadable(this.dataSourceFactory.createDataSource(4), var1, 4, this.playlistParserFactory.createPlaylistParser());
      boolean var4;
      if (this.initialPlaylistLoader == null) {
         var4 = true;
      } else {
         var4 = false;
      }

      Assertions.checkState(var4);
      Loader var8 = new Loader("DefaultHlsPlaylistTracker:MultivariantPlaylist");
      this.initialPlaylistLoader = var8;
      long var5 = var8.startLoading(var7, this, this.loadErrorHandlingPolicy.getMinimumLoadableRetryCount(var7.type));
      var2.loadStarted(new LoadEventInfo(var7.loadTaskId, var7.dataSpec, var5), var7.type);
   }

   @Override
   public void stop() {
      this.primaryMediaPlaylistUrl = null;
      this.primaryMediaPlaylistSnapshot = null;
      this.multivariantPlaylist = null;
      this.initialStartTimeUs = -9223372036854775807L;
      this.initialPlaylistLoader.release();
      this.initialPlaylistLoader = null;
      Iterator var1 = this.playlistBundles.values().iterator();

      while (var1.hasNext()) {
         ((DefaultHlsPlaylistTracker.MediaPlaylistBundle)var1.next()).release();
      }

      this.playlistRefreshHandler.removeCallbacksAndMessages(null);
      this.playlistRefreshHandler = null;
      this.playlistBundles.clear();
   }

   private class FirstPrimaryMediaPlaylistListener implements HlsPlaylistTracker.PlaylistEventListener {
      final DefaultHlsPlaylistTracker this$0;

      private FirstPrimaryMediaPlaylistListener(DefaultHlsPlaylistTracker var1) {
         this.this$0 = var1;
      }

      @Override
      public void onPlaylistChanged() {
         this.this$0.listeners.remove(this);
      }

      @Override
      public boolean onPlaylistError(Uri var1, LoadErrorInfo var2, boolean var3) {
         if (this.this$0.primaryMediaPlaylistSnapshot == null) {
            long var7 = SystemClock.elapsedRealtime();
            List var9 = ((HlsMultivariantPlaylist)Util.castNonNull(this.this$0.multivariantPlaylist)).variants;
            int var5 = 0;
            int var6 = 0;

            while (var5 < var9.size()) {
               DefaultHlsPlaylistTracker.MediaPlaylistBundle var10 = this.this$0.playlistBundles.get(((HlsMultivariantPlaylist.Variant)var9.get(var5)).url);
               int var4 = var6;
               if (var10 != null) {
                  var4 = var6;
                  if (var7 < var10.excludeUntilMs) {
                     var4 = var6 + 1;
                  }
               }

               var5++;
               var6 = var4;
            }

            FallbackOptions var13 = new FallbackOptions(1, 0, this.this$0.multivariantPlaylist.variants.size(), var6);
            FallbackSelection var12 = this.this$0.loadErrorHandlingPolicy.getFallbackSelectionFor(var13, var2);
            if (var12 != null && var12.type == 2) {
               DefaultHlsPlaylistTracker.MediaPlaylistBundle var11 = this.this$0.playlistBundles.get(var1);
               if (var11 != null) {
                  var11.excludePlaylist(var12.exclusionDurationMs);
               }
            }
         }

         return false;
      }
   }

   private final class MediaPlaylistBundle implements Loader$Callback<ParsingLoadable<HlsPlaylist>> {
      private static final String BLOCK_MSN_PARAM = "_HLS_msn";
      private static final String BLOCK_PART_PARAM = "_HLS_part";
      private static final String SKIP_PARAM = "_HLS_skip";
      private long earliestNextLoadTimeMs;
      private long excludeUntilMs;
      private long lastSnapshotChangeMs;
      private long lastSnapshotLoadMs;
      private boolean loadPending;
      private final DataSource mediaPlaylistDataSource;
      private final Loader mediaPlaylistLoader;
      private IOException playlistError;
      private HlsMediaPlaylist playlistSnapshot;
      private final Uri playlistUrl;
      final DefaultHlsPlaylistTracker this$0;

      public MediaPlaylistBundle(DefaultHlsPlaylistTracker var1, Uri var2) {
         this.this$0 = var1;
         this.playlistUrl = var2;
         this.mediaPlaylistLoader = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");
         this.mediaPlaylistDataSource = var1.dataSourceFactory.createDataSource(4);
      }

      private boolean excludePlaylist(long var1) {
         this.excludeUntilMs = SystemClock.elapsedRealtime() + var1;
         boolean var3;
         if (this.playlistUrl.equals(this.this$0.primaryMediaPlaylistUrl) && !this.this$0.maybeSelectNewPrimaryUrl()) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      private Uri getMediaPlaylistUriForReload() {
         HlsMediaPlaylist var3 = this.playlistSnapshot;
         if (var3 != null && (var3.serverControl.skipUntilUs != -9223372036854775807L || this.playlistSnapshot.serverControl.canBlockReload)) {
            Builder var4 = this.playlistUrl.buildUpon();
            if (this.playlistSnapshot.serverControl.canBlockReload) {
               var4.appendQueryParameter("_HLS_msn", String.valueOf(this.playlistSnapshot.mediaSequence + (long)this.playlistSnapshot.segments.size()));
               if (this.playlistSnapshot.partTargetDurationUs != -9223372036854775807L) {
                  List var5 = this.playlistSnapshot.trailingParts;
                  int var2 = var5.size();
                  int var1 = var2;
                  if (!var5.isEmpty()) {
                     var1 = var2;
                     if (((HlsMediaPlaylist.Part)Iterables.getLast(var5)).isPreload) {
                        var1 = var2 - 1;
                     }
                  }

                  var4.appendQueryParameter("_HLS_part", String.valueOf(var1));
               }
            }

            if (this.playlistSnapshot.serverControl.skipUntilUs != -9223372036854775807L) {
               String var6;
               if (this.playlistSnapshot.serverControl.canSkipDateRanges) {
                  var6 = "v2";
               } else {
                  var6 = "YES";
               }

               var4.appendQueryParameter("_HLS_skip", var6);
            }

            return var4.build();
         } else {
            return this.playlistUrl;
         }
      }

      private void loadPlaylistImmediately(Uri var1) {
         ParsingLoadable$Parser var4 = this.this$0.playlistParserFactory.createPlaylistParser(this.this$0.multivariantPlaylist, this.playlistSnapshot);
         ParsingLoadable var5 = new ParsingLoadable(this.mediaPlaylistDataSource, var1, 4, var4);
         long var2 = this.mediaPlaylistLoader.startLoading(var5, this, this.this$0.loadErrorHandlingPolicy.getMinimumLoadableRetryCount(var5.type));
         this.this$0.eventDispatcher.loadStarted(new LoadEventInfo(var5.loadTaskId, var5.dataSpec, var2), var5.type);
      }

      private void loadPlaylistInternal(Uri var1) {
         this.excludeUntilMs = 0L;
         if (!this.loadPending && !this.mediaPlaylistLoader.isLoading() && !this.mediaPlaylistLoader.hasFatalError()) {
            long var2 = SystemClock.elapsedRealtime();
            if (var2 < this.earliestNextLoadTimeMs) {
               this.loadPending = true;
               this.this$0
                  .playlistRefreshHandler
                  .postDelayed(new DefaultHlsPlaylistTracker$MediaPlaylistBundle$$ExternalSyntheticLambda0(this, var1), this.earliestNextLoadTimeMs - var2);
            } else {
               this.loadPlaylistImmediately(var1);
            }
         }
      }

      private void processLoadedPlaylist(HlsMediaPlaylist var1, LoadEventInfo var2) {
         HlsMediaPlaylist var10 = this.playlistSnapshot;
         long var6 = SystemClock.elapsedRealtime();
         this.lastSnapshotLoadMs = var6;
         HlsMediaPlaylist var11 = this.this$0.getLatestPlaylistSnapshot(var10, var1);
         this.playlistSnapshot = var11;
         boolean var3 = false;
         Object var9 = null;
         if (var11 != var10) {
            this.playlistError = null;
            this.lastSnapshotChangeMs = var6;
            this.this$0.onPlaylistUpdated(this.playlistUrl, var11);
         } else if (!var11.hasEndTag) {
            boolean var8;
            Object var12;
            if (var1.mediaSequence + (long)var1.segments.size() < this.playlistSnapshot.mediaSequence) {
               var12 = new HlsPlaylistTracker.PlaylistResetException(this.playlistUrl);
               var8 = true;
            } else {
               var12 = var9;
               if ((double)(var6 - this.lastSnapshotChangeMs)
                  > (double)Util.usToMs(this.playlistSnapshot.targetDurationUs) * this.this$0.playlistStuckTargetDurationCoefficient) {
                  var12 = new HlsPlaylistTracker.PlaylistStuckException(this.playlistUrl);
               }

               var8 = false;
            }

            if (var12 != null) {
               this.playlistError = (IOException)var12;
               this.this$0.notifyPlaylistError(this.playlistUrl, new LoadErrorInfo(var2, new MediaLoadData(4), (IOException)var12, 1), var8);
            }
         }

         long var4 = 0L;
         if (!this.playlistSnapshot.serverControl.canBlockReload) {
            var1 = this.playlistSnapshot;
            if (var1 != var10) {
               var4 = var1.targetDurationUs;
            } else {
               var4 = var1.targetDurationUs / 2L;
            }
         }

         this.earliestNextLoadTimeMs = var6 + Util.usToMs(var4);
         if (this.playlistSnapshot.partTargetDurationUs != -9223372036854775807L || this.playlistUrl.equals(this.this$0.primaryMediaPlaylistUrl)) {
            var3 = true;
         }

         if (var3 && !this.playlistSnapshot.hasEndTag) {
            this.loadPlaylistInternal(this.getMediaPlaylistUriForReload());
         }
      }

      public HlsMediaPlaylist getPlaylistSnapshot() {
         return this.playlistSnapshot;
      }

      public boolean isSnapshotValid() {
         HlsMediaPlaylist var6 = this.playlistSnapshot;
         boolean var1 = false;
         if (var6 == null) {
            return false;
         } else {
            long var4 = SystemClock.elapsedRealtime();
            long var2 = Math.max(30000L, Util.usToMs(this.playlistSnapshot.durationUs));
            if (this.playlistSnapshot.hasEndTag
               || this.playlistSnapshot.playlistType == 2
               || this.playlistSnapshot.playlistType == 1
               || this.lastSnapshotLoadMs + var2 > var4) {
               var1 = true;
            }

            return var1;
         }
      }

      public void loadPlaylist() {
         this.loadPlaylistInternal(this.playlistUrl);
      }

      public void maybeThrowPlaylistRefreshError() throws IOException {
         this.mediaPlaylistLoader.maybeThrowError();
         IOException var1 = this.playlistError;
         if (var1 != null) {
            throw var1;
         }
      }

      public void onLoadCanceled(ParsingLoadable<HlsPlaylist> var1, long var2, long var4, boolean var6) {
         LoadEventInfo var7 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var1.bytesLoaded());
         this.this$0.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
         this.this$0.eventDispatcher.loadCanceled(var7, 4);
      }

      public void onLoadCompleted(ParsingLoadable<HlsPlaylist> var1, long var2, long var4) {
         HlsPlaylist var7 = (HlsPlaylist)var1.getResult();
         LoadEventInfo var6 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var1.bytesLoaded());
         if (var7 instanceof HlsMediaPlaylist) {
            this.processLoadedPlaylist((HlsMediaPlaylist)var7, var6);
            this.this$0.eventDispatcher.loadCompleted(var6, 4);
         } else {
            this.playlistError = ParserException.createForMalformedManifest("Loaded playlist has unexpected type.", null);
            this.this$0.eventDispatcher.loadError(var6, 4, this.playlistError, true);
         }

         this.this$0.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      }

      public LoadErrorAction onLoadError(ParsingLoadable<HlsPlaylist> var1, long var2, long var4, IOException var6, int var7) {
         LoadEventInfo var11 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var1.bytesLoaded());
         boolean var8;
         if (var1.getUri().getQueryParameter("_HLS_msn") != null) {
            var8 = 1;
         } else {
            var8 = 0;
         }

         boolean var9 = var6 instanceof HlsPlaylistParser.DeltaUpdateException;
         if (var8 || var9) {
            var8 = Integer.MAX_VALUE;
            if (var6 instanceof InvalidResponseCodeException) {
               var8 = ((InvalidResponseCodeException)var6).responseCode;
            }

            if (var9 || var8 == 400 || var8 == 503) {
               this.earliestNextLoadTimeMs = SystemClock.elapsedRealtime();
               this.loadPlaylist();
               ((MediaSourceEventListener.EventDispatcher)Util.castNonNull(this.this$0.eventDispatcher)).loadError(var11, var1.type, var6, true);
               return Loader.DONT_RETRY;
            }
         }

         LoadErrorInfo var10 = new LoadErrorInfo(var11, new MediaLoadData(var1.type), var6, var7);
         LoadErrorAction var15;
         if (this.this$0.notifyPlaylistError(this.playlistUrl, var10, false)) {
            var2 = this.this$0.loadErrorHandlingPolicy.getRetryDelayMsFor(var10);
            if (var2 != -9223372036854775807L) {
               var15 = Loader.createRetryAction(false, var2);
            } else {
               var15 = Loader.DONT_RETRY_FATAL;
            }
         } else {
            var15 = Loader.DONT_RETRY;
         }

         var9 = true ^ var15.isRetry();
         this.this$0.eventDispatcher.loadError(var11, var1.type, var6, var9);
         if (var9) {
            this.this$0.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
         }

         return var15;
      }

      public void release() {
         this.mediaPlaylistLoader.release();
      }
   }
}
