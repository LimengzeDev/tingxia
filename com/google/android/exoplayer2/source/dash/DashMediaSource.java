package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManagerProvider;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.offline.FilteringManifestParser;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.dash.manifest.AdaptationSet;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.source.dash.manifest.DashManifestParser;
import com.google.android.exoplayer2.source.dash.manifest.Period;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.source.dash.manifest.UtcTimingElement;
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
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.SntpClient;
import com.google.android.exoplayer2.util.SntpClient$InitializationCallback;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Charsets;
import com.google.common.math.LongMath;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;

public final class DashMediaSource extends BaseMediaSource {
   public static final long DEFAULT_FALLBACK_TARGET_LIVE_OFFSET_MS = 30000L;
   @Deprecated
   public static final long DEFAULT_LIVE_PRESENTATION_DELAY_MS = 30000L;
   public static final String DEFAULT_MEDIA_ID = "DashMediaSource";
   private static final long DEFAULT_NOTIFY_MANIFEST_INTERVAL_MS = 5000L;
   private static final long MIN_LIVE_DEFAULT_START_POSITION_US = 5000000L;
   private static final String TAG = "DashMediaSource";
   private final BaseUrlExclusionList baseUrlExclusionList;
   private final DashChunkSource.Factory chunkSourceFactory;
   private final CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
   private DataSource dataSource;
   private final DrmSessionManager drmSessionManager;
   private long elapsedRealtimeOffsetMs;
   private long expiredManifestPublishTimeUs;
   private final long fallbackTargetLiveOffsetMs;
   private int firstPeriodId;
   private Handler handler;
   private Uri initialManifestUri;
   private MediaItem.LiveConfiguration liveConfiguration;
   private final LoadErrorHandlingPolicy loadErrorHandlingPolicy;
   private Loader loader;
   private DashManifest manifest;
   private final DashMediaSource.ManifestCallback manifestCallback;
   private final com.google.android.exoplayer2.upstream.DataSource.Factory manifestDataSourceFactory;
   private final MediaSourceEventListener.EventDispatcher manifestEventDispatcher;
   private IOException manifestFatalError;
   private long manifestLoadEndTimestampMs;
   private final LoaderErrorThrower manifestLoadErrorThrower;
   private boolean manifestLoadPending;
   private long manifestLoadStartTimestampMs;
   private final ParsingLoadable$Parser<? extends DashManifest> manifestParser;
   private Uri manifestUri;
   private final Object manifestUriLock;
   private final MediaItem mediaItem;
   private TransferListener mediaTransferListener;
   private final SparseArray<DashMediaPeriod> periodsById;
   private final PlayerEmsgHandler.PlayerEmsgCallback playerEmsgCallback;
   private final Runnable refreshManifestRunnable;
   private final boolean sideloadedManifest;
   private final Runnable simulateManifestRefreshRunnable;
   private int staleManifestReloadAttempt;

   static {
      ExoPlayerLibraryInfo.registerModule("goog.exo.dash");
   }

   private DashMediaSource(
      MediaItem var1,
      DashManifest var2,
      com.google.android.exoplayer2.upstream.DataSource.Factory var3,
      ParsingLoadable$Parser<? extends DashManifest> var4,
      DashChunkSource.Factory var5,
      CompositeSequenceableLoaderFactory var6,
      DrmSessionManager var7,
      LoadErrorHandlingPolicy var8,
      long var9
   ) {
      this.mediaItem = var1;
      this.liveConfiguration = var1.liveConfiguration;
      this.manifestUri = ((MediaItem.LocalConfiguration)Assertions.checkNotNull(var1.localConfiguration)).uri;
      this.initialManifestUri = var1.localConfiguration.uri;
      this.manifest = var2;
      this.manifestDataSourceFactory = var3;
      this.manifestParser = var4;
      this.chunkSourceFactory = var5;
      this.drmSessionManager = var7;
      this.loadErrorHandlingPolicy = var8;
      this.fallbackTargetLiveOffsetMs = var9;
      this.compositeSequenceableLoaderFactory = var6;
      this.baseUrlExclusionList = new BaseUrlExclusionList();
      boolean var11;
      if (var2 != null) {
         var11 = true;
      } else {
         var11 = false;
      }

      this.sideloadedManifest = var11;
      this.manifestEventDispatcher = this.createEventDispatcher(null);
      this.manifestUriLock = new Object();
      this.periodsById = new SparseArray();
      this.playerEmsgCallback = new DashMediaSource.DefaultPlayerEmsgCallback(this);
      this.expiredManifestPublishTimeUs = -9223372036854775807L;
      this.elapsedRealtimeOffsetMs = -9223372036854775807L;
      if (var11) {
         Assertions.checkState(true ^ var2.dynamic);
         this.manifestCallback = null;
         this.refreshManifestRunnable = null;
         this.simulateManifestRefreshRunnable = null;
         this.manifestLoadErrorThrower = new Dummy();
      } else {
         this.manifestCallback = new DashMediaSource.ManifestCallback(this);
         this.manifestLoadErrorThrower = new DashMediaSource.ManifestLoadErrorThrower(this);
         this.refreshManifestRunnable = new DashMediaSource$$ExternalSyntheticLambda1(this);
         this.simulateManifestRefreshRunnable = new DashMediaSource$$ExternalSyntheticLambda0(this);
      }
   }

   private static long getAvailableEndTimeInManifestUs(Period var0, long var1, long var3) {
      long var10 = Util.msToUs(var0.startMs);
      boolean var14 = hasVideoOrAudioAdaptationSets(var0);
      long var6 = Long.MAX_VALUE;
      int var5 = 0;

      while (var5 < var0.adaptationSets.size()) {
         long var8;
         label27: {
            AdaptationSet var15 = var0.adaptationSets.get(var5);
            List var16 = var15.representations;
            if (var14) {
               var8 = var6;
               if (var15.type == 3) {
                  break label27;
               }
            }

            if (var16.isEmpty()) {
               var8 = var6;
            } else {
               DashSegmentIndex var19 = ((Representation)var16.get(0)).getIndex();
               if (var19 == null) {
                  return var10 + var1;
               }

               var8 = var19.getAvailableSegmentCount(var1, var3);
               if (var8 == 0L) {
                  return var10;
               }

               long var12 = var19.getFirstAvailableSegmentNum(var1, var3) + var8 - 1L;
               var8 = var19.getTimeUs(var12);
               var8 = Math.min(var6, var19.getDurationUs(var12, var1) + var8 + var10);
            }
         }

         var5++;
         var6 = var8;
      }

      return var6;
   }

   private static long getAvailableStartTimeInManifestUs(Period var0, long var1, long var3) {
      long var10 = Util.msToUs(var0.startMs);
      boolean var12 = hasVideoOrAudioAdaptationSets(var0);
      long var6 = var10;
      int var5 = 0;

      while (var5 < var0.adaptationSets.size()) {
         long var8;
         label27: {
            AdaptationSet var14 = var0.adaptationSets.get(var5);
            List var13 = var14.representations;
            if (var12) {
               var8 = var6;
               if (var14.type == 3) {
                  break label27;
               }
            }

            if (var13.isEmpty()) {
               var8 = var6;
            } else {
               DashSegmentIndex var15 = ((Representation)var13.get(0)).getIndex();
               if (var15 == null) {
                  return var10;
               }

               if (var15.getAvailableSegmentCount(var1, var3) == 0L) {
                  return var10;
               }

               var8 = Math.max(var6, var15.getTimeUs(var15.getFirstAvailableSegmentNum(var1, var3)) + var10);
            }
         }

         var5++;
         var6 = var8;
      }

      return var6;
   }

   private static long getIntervalUntilNextManifestRefreshMs(DashManifest var0, long var1) {
      int var3 = var0.getPeriodCount() - 1;
      Period var16 = var0.getPeriod(var3);
      long var8 = Util.msToUs(var16.startMs);
      long var10 = var0.getPeriodDurationUs(var3);
      long var12 = Util.msToUs(var1);
      long var14 = Util.msToUs(var0.availabilityStartTimeMs);
      var1 = Util.msToUs(5000L);
      var3 = 0;

      while (var3 < var16.adaptationSets.size()) {
         List var17 = var16.adaptationSets.get(var3).representations;
         long var4;
         if (var17.isEmpty()) {
            var4 = var1;
         } else {
            DashSegmentIndex var18 = ((Representation)var17.get(0)).getIndex();
            var4 = var1;
            label23:
            if (var18 != null) {
               long var6 = var14 + var8 + var18.getNextSegmentAvailableTimeUs(var10, var12) - var12;
               if (var6 >= var1 - 100000L) {
                  var4 = var1;
                  if (var6 <= var1) {
                     break label23;
                  }

                  var4 = var1;
                  if (var6 >= var1 + 100000L) {
                     break label23;
                  }
               }

               var4 = var6;
            }
         }

         var3++;
         var1 = var4;
      }

      return LongMath.divide(var1, 1000L, RoundingMode.CEILING);
   }

   private long getManifestLoadRetryDelayMillis() {
      return (long)Math.min((this.staleManifestReloadAttempt - 1) * 1000, 5000);
   }

   private static boolean hasVideoOrAudioAdaptationSets(Period var0) {
      for (int var1 = 0; var1 < var0.adaptationSets.size(); var1++) {
         int var2 = var0.adaptationSets.get(var1).type;
         if (var2 == 1 || var2 == 2) {
            return true;
         }
      }

      return false;
   }

   private static boolean isIndexExplicit(Period var0) {
      for (int var1 = 0; var1 < var0.adaptationSets.size(); var1++) {
         DashSegmentIndex var2 = var0.adaptationSets.get(var1).representations.get(0).getIndex();
         if (var2 == null || var2.isExplicit()) {
            return true;
         }
      }

      return false;
   }

   private void loadNtpTimeOffset() {
      SntpClient.initialize(this.loader, new SntpClient$InitializationCallback(this) {
         final DashMediaSource this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onInitializationFailed(IOException var1) {
            this.this$0.onUtcTimestampResolutionError(var1);
         }

         @Override
         public void onInitialized() {
            this.this$0.onUtcTimestampResolved(SntpClient.getElapsedRealtimeOffsetMs());
         }
      });
   }

   private void onUtcTimestampResolutionError(IOException var1) {
      Log.e("DashMediaSource", "Failed to resolve time offset.", var1);
      this.processManifest(true);
   }

   private void onUtcTimestampResolved(long var1) {
      this.elapsedRealtimeOffsetMs = var1;
      this.processManifest(true);
   }

   private void processManifest(boolean var1) {
      boolean var18 = false;

      for (int var2 = 0; var2 < this.periodsById.size(); var2++) {
         int var3 = this.periodsById.keyAt(var2);
         if (var3 >= this.firstPeriodId) {
            ((DashMediaPeriod)this.periodsById.valueAt(var2)).updateManifest(this.manifest, var3 - this.firstPeriodId);
         }
      }

      Period var19 = this.manifest.getPeriod(0);
      int var22 = this.manifest.getPeriodCount() - 1;
      Period var20 = this.manifest.getPeriod(var22);
      long var6 = this.manifest.getPeriodDurationUs(var22);
      long var8 = Util.msToUs(Util.getNowUnixTimeMs(this.elapsedRealtimeOffsetMs));
      long var4 = getAvailableStartTimeInManifestUs(var19, this.manifest.getPeriodDurationUs(0), var8);
      long var10 = getAvailableEndTimeInManifestUs(var20, var6, var8);
      boolean var23;
      if (this.manifest.dynamic && !isIndexExplicit(var20)) {
         var23 = true;
      } else {
         var23 = false;
      }

      var6 = var4;
      if (var23) {
         var6 = var4;
         if (this.manifest.timeShiftBufferDepthMs != -9223372036854775807L) {
            var6 = Math.max(var4, var10 - Util.msToUs(this.manifest.timeShiftBufferDepthMs));
         }
      }

      long var12 = var10 - var6;
      if (this.manifest.dynamic) {
         if (this.manifest.availabilityStartTimeMs != -9223372036854775807L) {
            var18 = true;
         }

         Assertions.checkState(var18);
         var4 = var8 - Util.msToUs(this.manifest.availabilityStartTimeMs) - var6;
         this.updateLiveConfiguration(var4, var12);
         var10 = this.manifest.availabilityStartTimeMs;
         var8 = Util.usToMs(var6);
         var4 -= Util.msToUs(this.liveConfiguration.targetOffsetMs);
         var8 = var10 + var8;
         var10 = Math.min(5000000L, var12 / 2L);
         if (var4 < var10) {
            var4 = var10;
         }
      } else {
         var8 = -9223372036854775807L;
         var4 = 0L;
      }

      long var14 = Util.msToUs(var19.startMs);
      long var16 = this.manifest.availabilityStartTimeMs;
      var10 = this.elapsedRealtimeOffsetMs;
      int var24 = this.firstPeriodId;
      DashManifest var36 = this.manifest;
      MediaItem var21 = this.mediaItem;
      MediaItem.LiveConfiguration var35;
      if (var36.dynamic) {
         var35 = this.liveConfiguration;
      } else {
         var35 = null;
      }

      this.refreshSourceInfo(new DashMediaSource.DashTimeline(var16, var8, var10, var24, var6 - var14, var12, var4, var36, var21, var35));
      if (!this.sideloadedManifest) {
         this.handler.removeCallbacks(this.simulateManifestRefreshRunnable);
         if (var23) {
            this.handler
               .postDelayed(
                  this.simulateManifestRefreshRunnable,
                  getIntervalUntilNextManifestRefreshMs(this.manifest, Util.getNowUnixTimeMs(this.elapsedRealtimeOffsetMs))
               );
         }

         if (this.manifestLoadPending) {
            this.startLoadingManifest();
         } else if (var1 && this.manifest.dynamic && this.manifest.minUpdatePeriodMs != -9223372036854775807L) {
            var6 = this.manifest.minUpdatePeriodMs;
            var4 = var6;
            if (var6 == 0L) {
               var4 = 5000L;
            }

            this.scheduleManifestRefresh(Math.max(0L, this.manifestLoadStartTimestampMs + var4 - SystemClock.elapsedRealtime()));
         }
      }
   }

   private void resolveUtcTimingElement(UtcTimingElement var1) {
      String var2 = var1.schemeIdUri;
      if (Util.areEqual(var2, "urn:mpeg:dash:utc:direct:2014") || Util.areEqual(var2, "urn:mpeg:dash:utc:direct:2012")) {
         this.resolveUtcTimingElementDirect(var1);
      } else if (Util.areEqual(var2, "urn:mpeg:dash:utc:http-iso:2014") || Util.areEqual(var2, "urn:mpeg:dash:utc:http-iso:2012")) {
         this.resolveUtcTimingElementHttp(var1, new DashMediaSource.Iso8601Parser());
      } else if (Util.areEqual(var2, "urn:mpeg:dash:utc:http-xsdate:2014") || Util.areEqual(var2, "urn:mpeg:dash:utc:http-xsdate:2012")) {
         this.resolveUtcTimingElementHttp(var1, new DashMediaSource.XsDateTimeParser());
      } else if (!Util.areEqual(var2, "urn:mpeg:dash:utc:ntp:2014") && !Util.areEqual(var2, "urn:mpeg:dash:utc:ntp:2012")) {
         this.onUtcTimestampResolutionError(new IOException("Unsupported UTC timing scheme"));
      } else {
         this.loadNtpTimeOffset();
      }
   }

   private void resolveUtcTimingElementDirect(UtcTimingElement var1) {
      try {
         this.onUtcTimestampResolved(Util.parseXsDateTime(var1.value) - this.manifestLoadEndTimestampMs);
      } catch (ParserException var2) {
         this.onUtcTimestampResolutionError(var2);
      }
   }

   private void resolveUtcTimingElementHttp(UtcTimingElement var1, ParsingLoadable$Parser<Long> var2) {
      this.startLoading(new ParsingLoadable(this.dataSource, Uri.parse(var1.value), 5, var2), new DashMediaSource.UtcTimestampCallback(this), 1);
   }

   private void scheduleManifestRefresh(long var1) {
      this.handler.postDelayed(this.refreshManifestRunnable, var1);
   }

   private <T> void startLoading(ParsingLoadable<T> var1, Loader$Callback<ParsingLoadable<T>> var2, int var3) {
      long var4 = this.loader.startLoading(var1, var2, var3);
      this.manifestEventDispatcher.loadStarted(new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var4), var1.type);
   }

   private void startLoadingManifest() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/source/dash/DashMediaSource.handler Landroid/os/Handler;
      // 04: aload 0
      // 05: getfield com/google/android/exoplayer2/source/dash/DashMediaSource.refreshManifestRunnable Ljava/lang/Runnable;
      // 08: invokevirtual android/os/Handler.removeCallbacks (Ljava/lang/Runnable;)V
      // 0b: aload 0
      // 0c: getfield com/google/android/exoplayer2/source/dash/DashMediaSource.loader Lcom/google/android/exoplayer2/upstream/Loader;
      // 0f: invokevirtual com/google/android/exoplayer2/upstream/Loader.hasFatalError ()Z
      // 12: ifeq 16
      // 15: return
      // 16: aload 0
      // 17: getfield com/google/android/exoplayer2/source/dash/DashMediaSource.loader Lcom/google/android/exoplayer2/upstream/Loader;
      // 1a: invokevirtual com/google/android/exoplayer2/upstream/Loader.isLoading ()Z
      // 1d: ifeq 26
      // 20: aload 0
      // 21: bipush 1
      // 22: putfield com/google/android/exoplayer2/source/dash/DashMediaSource.manifestLoadPending Z
      // 25: return
      // 26: aload 0
      // 27: getfield com/google/android/exoplayer2/source/dash/DashMediaSource.manifestUriLock Ljava/lang/Object;
      // 2a: astore 1
      // 2b: aload 1
      // 2c: monitorenter
      // 2d: aload 0
      // 2e: getfield com/google/android/exoplayer2/source/dash/DashMediaSource.manifestUri Landroid/net/Uri;
      // 31: astore 2
      // 32: aload 1
      // 33: monitorexit
      // 34: aload 0
      // 35: bipush 0
      // 36: putfield com/google/android/exoplayer2/source/dash/DashMediaSource.manifestLoadPending Z
      // 39: aload 0
      // 3a: new com/google/android/exoplayer2/upstream/ParsingLoadable
      // 3d: dup
      // 3e: aload 0
      // 3f: getfield com/google/android/exoplayer2/source/dash/DashMediaSource.dataSource Lcom/google/android/exoplayer2/upstream/DataSource;
      // 42: aload 2
      // 43: bipush 4
      // 44: aload 0
      // 45: getfield com/google/android/exoplayer2/source/dash/DashMediaSource.manifestParser Lcom/google/android/exoplayer2/upstream/ParsingLoadable$Parser;
      // 48: invokespecial com/google/android/exoplayer2/upstream/ParsingLoadable.<init> (Lcom/google/android/exoplayer2/upstream/DataSource;Landroid/net/Uri;ILcom/google/android/exoplayer2/upstream/ParsingLoadable$Parser;)V
      // 4b: aload 0
      // 4c: getfield com/google/android/exoplayer2/source/dash/DashMediaSource.manifestCallback Lcom/google/android/exoplayer2/source/dash/DashMediaSource$ManifestCallback;
      // 4f: aload 0
      // 50: getfield com/google/android/exoplayer2/source/dash/DashMediaSource.loadErrorHandlingPolicy Lcom/google/android/exoplayer2/upstream/LoadErrorHandlingPolicy;
      // 53: bipush 4
      // 54: invokeinterface com/google/android/exoplayer2/upstream/LoadErrorHandlingPolicy.getMinimumLoadableRetryCount (I)I 2
      // 59: invokespecial com/google/android/exoplayer2/source/dash/DashMediaSource.startLoading (Lcom/google/android/exoplayer2/upstream/ParsingLoadable;Lcom/google/android/exoplayer2/upstream/Loader$Callback;I)V
      // 5c: return
      // 5d: astore 2
      // 5e: aload 1
      // 5f: monitorexit
      // 60: aload 2
      // 61: athrow
   }

   private void updateLiveConfiguration(long var1, long var3) {
      long var11;
      long var15;
      label98: {
         var15 = Util.usToMs(var1);
         long var9;
         if (this.mediaItem.liveConfiguration.maxOffsetMs != -9223372036854775807L) {
            var9 = Math.min(var15, this.mediaItem.liveConfiguration.maxOffsetMs);
         } else {
            if (this.manifest.serviceDescription == null || this.manifest.serviceDescription.maxOffsetMs == -9223372036854775807L) {
               var11 = var15;
               break label98;
            }

            var9 = Math.min(var15, this.manifest.serviceDescription.maxOffsetMs);
         }

         var11 = var9;
      }

      long var13 = Util.usToMs(var1 - var3);
      long var17 = var13;
      if (var13 < 0L) {
         var17 = var13;
         if (var11 > 0L) {
            var17 = 0L;
         }
      }

      var13 = var17;
      if (this.manifest.minBufferTimeMs != -9223372036854775807L) {
         var13 = Math.min(var17 + this.manifest.minBufferTimeMs, var15);
      }

      if (this.mediaItem.liveConfiguration.minOffsetMs != -9223372036854775807L) {
         var17 = Util.constrainValue(this.mediaItem.liveConfiguration.minOffsetMs, var13, var15);
      } else {
         var17 = var13;
         if (this.manifest.serviceDescription != null) {
            var17 = var13;
            if (this.manifest.serviceDescription.minOffsetMs != -9223372036854775807L) {
               var17 = Util.constrainValue(this.manifest.serviceDescription.minOffsetMs, var13, var15);
            }
         }
      }

      var15 = var11;
      if (var17 > var11) {
         var15 = var17;
      }

      if (this.liveConfiguration.targetOffsetMs != -9223372036854775807L) {
         var11 = this.liveConfiguration.targetOffsetMs;
      } else if (this.manifest.serviceDescription != null && this.manifest.serviceDescription.targetOffsetMs != -9223372036854775807L) {
         var11 = this.manifest.serviceDescription.targetOffsetMs;
      } else if (this.manifest.suggestedPresentationDelayMs != -9223372036854775807L) {
         var11 = this.manifest.suggestedPresentationDelayMs;
      } else {
         var11 = this.fallbackTargetLiveOffsetMs;
      }

      var13 = var11;
      if (var11 < var17) {
         var13 = var17;
      }

      var11 = var13;
      if (var13 > var15) {
         var11 = Util.constrainValue(Util.usToMs(var1 - Math.min(5000000L, var3 / 2L)), var17, var15);
      }

      float var5;
      if (this.mediaItem.liveConfiguration.minPlaybackSpeed != -Float.MAX_VALUE) {
         var5 = this.mediaItem.liveConfiguration.minPlaybackSpeed;
      } else if (this.manifest.serviceDescription != null) {
         var5 = this.manifest.serviceDescription.minPlaybackSpeed;
      } else {
         var5 = -Float.MAX_VALUE;
      }

      float var6;
      if (this.mediaItem.liveConfiguration.maxPlaybackSpeed != -Float.MAX_VALUE) {
         var6 = this.mediaItem.liveConfiguration.maxPlaybackSpeed;
      } else if (this.manifest.serviceDescription != null) {
         var6 = this.manifest.serviceDescription.maxPlaybackSpeed;
      } else {
         var6 = -Float.MAX_VALUE;
      }

      float var8 = var5;
      float var7 = var6;
      if (var5 == -Float.MAX_VALUE) {
         var8 = var5;
         var7 = var6;
         label69:
         if (var6 == -Float.MAX_VALUE) {
            if (this.manifest.serviceDescription != null) {
               var8 = var5;
               var7 = var6;
               if (this.manifest.serviceDescription.targetOffsetMs != -9223372036854775807L) {
                  break label69;
               }
            }

            var8 = 1.0F;
            var7 = 1.0F;
         }
      }

      this.liveConfiguration = new MediaItem.LiveConfiguration.Builder()
         .setTargetOffsetMs(var11)
         .setMinOffsetMs(var17)
         .setMaxOffsetMs(var15)
         .setMinPlaybackSpeed(var8)
         .setMaxPlaybackSpeed(var7)
         .build();
   }

   @Override
   public MediaPeriod createPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3) {
      int var5 = (Integer)var1.periodUid - this.firstPeriodId;
      MediaSourceEventListener.EventDispatcher var6 = this.createEventDispatcher(var1, this.manifest.getPeriod(var5).startMs);
      DrmSessionEventListener.EventDispatcher var7 = this.createDrmEventDispatcher(var1);
      DashMediaPeriod var8 = new DashMediaPeriod(
         var5 + this.firstPeriodId,
         this.manifest,
         this.baseUrlExclusionList,
         var5,
         this.chunkSourceFactory,
         this.mediaTransferListener,
         this.drmSessionManager,
         var7,
         this.loadErrorHandlingPolicy,
         var6,
         this.elapsedRealtimeOffsetMs,
         this.manifestLoadErrorThrower,
         var2,
         this.compositeSequenceableLoaderFactory,
         this.playerEmsgCallback,
         this.getPlayerId()
      );
      this.periodsById.put(var8.id, var8);
      return var8;
   }

   @Override
   public MediaItem getMediaItem() {
      return this.mediaItem;
   }

   @Override
   public void maybeThrowSourceInfoRefreshError() throws IOException {
      this.manifestLoadErrorThrower.maybeThrowError();
   }

   void onDashManifestPublishTimeExpired(long var1) {
      long var3 = this.expiredManifestPublishTimeUs;
      if (var3 == -9223372036854775807L || var3 < var1) {
         this.expiredManifestPublishTimeUs = var1;
      }
   }

   void onDashManifestRefreshRequested() {
      this.handler.removeCallbacks(this.simulateManifestRefreshRunnable);
      this.startLoadingManifest();
   }

   void onLoadCanceled(ParsingLoadable<?> var1, long var2, long var4) {
      LoadEventInfo var6 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var1.bytesLoaded());
      this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      this.manifestEventDispatcher.loadCanceled(var6, var1.type);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void onManifestLoadCompleted(ParsingLoadable<DashManifest> var1, long var2, long var4) {
      LoadEventInfo var15 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var1.bytesLoaded());
      this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      this.manifestEventDispatcher.loadCompleted(var15, var1.type);
      DashManifest var64 = (DashManifest)var1.getResult();
      DashManifest var16 = this.manifest;
      boolean var9 = false;
      int var6;
      if (var16 == null) {
         var6 = 0;
      } else {
         var6 = var16.getPeriodCount();
      }

      long var11 = var64.getPeriod(0).startMs;
      int var7 = 0;

      while (var7 < var6 && this.manifest.getPeriod(var7).startMs < var11) {
         var7++;
      }

      if (var64.dynamic) {
         boolean var8;
         label541: {
            if (var6 - var7 > var64.getPeriodCount()) {
               Log.w("DashMediaSource", "Loaded out of sync manifest");
            } else {
               if (this.expiredManifestPublishTimeUs == -9223372036854775807L || var64.publishTimeMs * 1000L > this.expiredManifestPublishTimeUs) {
                  var8 = false;
                  break label541;
               }

               long var13 = var64.publishTimeMs;
               var11 = this.expiredManifestPublishTimeUs;
               StringBuilder var66 = new StringBuilder(73);
               var66.append("Loaded stale dynamic manifest: ");
               var66.append(var13);
               var66.append(", ");
               var66.append(var11);
               Log.w("DashMediaSource", var66.toString());
            }

            var8 = true;
         }

         if (var8) {
            var6 = this.staleManifestReloadAttempt++;
            if (var6 < this.loadErrorHandlingPolicy.getMinimumLoadableRetryCount(var1.type)) {
               this.scheduleManifestRefresh(this.getManifestLoadRetryDelayMillis());
            } else {
               this.manifestFatalError = new DashManifestStaleException();
            }

            return;
         }

         this.staleManifestReloadAttempt = 0;
      }

      this.manifest = var64;
      boolean var10 = this.manifestLoadPending;
      this.manifestLoadPending = var64.dynamic & var10;
      this.manifestLoadStartTimestampMs = var2 - var4;
      this.manifestLoadEndTimestampMs = var2;
      var15 = (LoadEventInfo)this.manifestUriLock;
      synchronized (var15){} // $VF: monitorenter 
      boolean var62 = var9;

      label537: {
         Throwable var10000;
         label538: {
            label509: {
               try {
                  if (var1.dataSpec.uri != this.manifestUri) {
                     break label509;
                  }
               } catch (Throwable var58) {
                  var10000 = var58;
                  boolean var10001 = false;
                  break label538;
               }

               var62 = true;
            }

            if (var62) {
               label500: {
                  try {
                     if (this.manifest.location != null) {
                        var59 = this.manifest.location;
                        break label500;
                     }
                  } catch (Throwable var57) {
                     var10000 = var57;
                     boolean var67 = false;
                     break label538;
                  }

                  try {
                     var59 = var1.getUri();
                  } catch (Throwable var56) {
                     var10000 = var56;
                     boolean var68 = false;
                     break label538;
                  }
               }

               try {
                  this.manifestUri = var59;
               } catch (Throwable var55) {
                  var10000 = var55;
                  boolean var69 = false;
                  break label538;
               }
            }

            label490:
            try {
               // $VF: monitorexit
               break label537;
            } catch (Throwable var54) {
               var10000 = var54;
               boolean var70 = false;
               break label490;
            }
         }

         while (true) {
            Throwable var60 = var10000;

            try {
               // $VF: monitorexit
               throw var60;
            } catch (Throwable var53) {
               var10000 = var53;
               boolean var71 = false;
               continue;
            }
         }
      }

      if (var6 == 0) {
         if (this.manifest.dynamic) {
            if (this.manifest.utcTiming != null) {
               this.resolveUtcTimingElement(this.manifest.utcTiming);
            } else {
               this.loadNtpTimeOffset();
            }
         } else {
            this.processManifest(true);
         }
      } else {
         this.firstPeriodId += var7;
         this.processManifest(true);
      }
   }

   LoadErrorAction onManifestLoadError(ParsingLoadable<DashManifest> var1, long var2, long var4, IOException var6, int var7) {
      LoadEventInfo var10 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var1.bytesLoaded());
      LoadErrorInfo var9 = new LoadErrorInfo(var10, new MediaLoadData(var1.type), var6, var7);
      var2 = this.loadErrorHandlingPolicy.getRetryDelayMsFor(var9);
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

   void onUtcTimestampLoadCompleted(ParsingLoadable<Long> var1, long var2, long var4) {
      LoadEventInfo var6 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var1.bytesLoaded());
      this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      this.manifestEventDispatcher.loadCompleted(var6, var1.type);
      this.onUtcTimestampResolved((Long)var1.getResult() - var2);
   }

   LoadErrorAction onUtcTimestampLoadError(ParsingLoadable<Long> var1, long var2, long var4, IOException var6) {
      this.manifestEventDispatcher
         .loadError(
            new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var1.bytesLoaded()), var1.type, var6, true
         );
      this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      this.onUtcTimestampResolutionError(var6);
      return Loader.DONT_RETRY;
   }

   @Override
   protected void prepareSourceInternal(TransferListener var1) {
      this.mediaTransferListener = var1;
      this.drmSessionManager.prepare();
      this.drmSessionManager.setPlayer(Looper.myLooper(), this.getPlayerId());
      if (this.sideloadedManifest) {
         this.processManifest(false);
      } else {
         this.dataSource = this.manifestDataSourceFactory.createDataSource();
         this.loader = new Loader("DashMediaSource");
         this.handler = Util.createHandlerForCurrentLooper();
         this.startLoadingManifest();
      }
   }

   @Override
   public void releasePeriod(MediaPeriod var1) {
      DashMediaPeriod var2 = (DashMediaPeriod)var1;
      var2.release();
      this.periodsById.remove(var2.id);
   }

   @Override
   protected void releaseSourceInternal() {
      this.manifestLoadPending = false;
      this.dataSource = null;
      Loader var1 = this.loader;
      if (var1 != null) {
         var1.release();
         this.loader = null;
      }

      this.manifestLoadStartTimestampMs = 0L;
      this.manifestLoadEndTimestampMs = 0L;
      DashManifest var2;
      if (this.sideloadedManifest) {
         var2 = this.manifest;
      } else {
         var2 = null;
      }

      this.manifest = var2;
      this.manifestUri = this.initialManifestUri;
      this.manifestFatalError = null;
      Handler var3 = this.handler;
      if (var3 != null) {
         var3.removeCallbacksAndMessages(null);
         this.handler = null;
      }

      this.elapsedRealtimeOffsetMs = -9223372036854775807L;
      this.staleManifestReloadAttempt = 0;
      this.expiredManifestPublishTimeUs = -9223372036854775807L;
      this.firstPeriodId = 0;
      this.periodsById.clear();
      this.baseUrlExclusionList.reset();
      this.drmSessionManager.release();
   }

   public void replaceManifestUri(Uri param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/source/dash/DashMediaSource.manifestUriLock Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 1
      // 09: putfield com/google/android/exoplayer2/source/dash/DashMediaSource.manifestUri Landroid/net/Uri;
      // 0c: aload 0
      // 0d: aload 1
      // 0e: putfield com/google/android/exoplayer2/source/dash/DashMediaSource.initialManifestUri Landroid/net/Uri;
      // 11: aload 2
      // 12: monitorexit
      // 13: return
      // 14: astore 1
      // 15: aload 2
      // 16: monitorexit
      // 17: aload 1
      // 18: athrow
   }

   private static final class DashTimeline extends Timeline {
      private final long elapsedRealtimeEpochOffsetMs;
      private final int firstPeriodId;
      private final MediaItem.LiveConfiguration liveConfiguration;
      private final DashManifest manifest;
      private final MediaItem mediaItem;
      private final long offsetInFirstPeriodUs;
      private final long presentationStartTimeMs;
      private final long windowDefaultStartPositionUs;
      private final long windowDurationUs;
      private final long windowStartTimeMs;

      public DashTimeline(
         long var1, long var3, long var5, int var7, long var8, long var10, long var12, DashManifest var14, MediaItem var15, MediaItem.LiveConfiguration var16
      ) {
         boolean var19 = var14.dynamic;
         boolean var18 = true;
         boolean var17;
         if (var16 != null) {
            var17 = true;
         } else {
            var17 = false;
         }

         if (var19 == var17) {
            var17 = var18;
         } else {
            var17 = false;
         }

         Assertions.checkState(var17);
         this.presentationStartTimeMs = var1;
         this.windowStartTimeMs = var3;
         this.elapsedRealtimeEpochOffsetMs = var5;
         this.firstPeriodId = var7;
         this.offsetInFirstPeriodUs = var8;
         this.windowDurationUs = var10;
         this.windowDefaultStartPositionUs = var12;
         this.manifest = var14;
         this.mediaItem = var15;
         this.liveConfiguration = var16;
      }

      private long getAdjustedWindowDefaultStartPositionUs(long var1) {
         long var6 = this.windowDefaultStartPositionUs;
         if (!isMovingLiveWindow(this.manifest)) {
            return var6;
         } else {
            long var4 = var6;
            if (var1 > 0L) {
               var1 = var6 + var1;
               var4 = var1;
               if (var1 > this.windowDurationUs) {
                  return -9223372036854775807L;
               }
            }

            var1 = this.offsetInFirstPeriodUs + var4;
            var6 = this.manifest.getPeriodDurationUs(0);

            int var3;
            for (var3 = 0; var3 < this.manifest.getPeriodCount() - 1 && var1 >= var6; var6 = this.manifest.getPeriodDurationUs(++var3)) {
               var1 -= var6;
            }

            com.google.android.exoplayer2.source.dash.manifest.Period var10 = this.manifest.getPeriod(var3);
            var3 = var10.getAdaptationSetIndex(2);
            if (var3 == -1) {
               return var4;
            } else {
               DashSegmentIndex var15 = var10.adaptationSets.get(var3).representations.get(0).getIndex();
               long var8 = var4;
               if (var15 != null) {
                  if (var15.getSegmentCount(var6) == 0L) {
                     var8 = var4;
                  } else {
                     var8 = var4 + var15.getTimeUs(var15.getSegmentNum(var1, var6)) - var1;
                  }
               }

               return var8;
            }
         }
      }

      private static boolean isMovingLiveWindow(DashManifest var0) {
         boolean var1;
         if (var0.dynamic && var0.minUpdatePeriodMs != -9223372036854775807L && var0.durationMs == -9223372036854775807L) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public int getIndexOfPeriod(Object var1) {
         boolean var5 = var1 instanceof Integer;
         byte var4 = -1;
         if (!var5) {
            return -1;
         } else {
            int var3 = (Integer)var1 - this.firstPeriodId;
            int var2 = var4;
            if (var3 >= 0) {
               if (var3 >= this.getPeriodCount()) {
                  var2 = var4;
               } else {
                  var2 = var3;
               }
            }

            return var2;
         }
      }

      @Override
      public Timeline.Period getPeriod(int var1, Timeline.Period var2, boolean var3) {
         Assertions.checkIndex(var1, 0, this.getPeriodCount());
         Integer var5 = null;
         String var4;
         if (var3) {
            var4 = this.manifest.getPeriod(var1).id;
         } else {
            var4 = null;
         }

         if (var3) {
            var5 = this.firstPeriodId + var1;
         }

         return var2.set(
            var4,
            var5,
            0,
            this.manifest.getPeriodDurationUs(var1),
            Util.msToUs(this.manifest.getPeriod(var1).startMs - this.manifest.getPeriod(0).startMs) - this.offsetInFirstPeriodUs
         );
      }

      @Override
      public int getPeriodCount() {
         return this.manifest.getPeriodCount();
      }

      @Override
      public Object getUidOfPeriod(int var1) {
         Assertions.checkIndex(var1, 0, this.getPeriodCount());
         return this.firstPeriodId + var1;
      }

      @Override
      public Timeline.Window getWindow(int var1, Timeline.Window var2, long var3) {
         Assertions.checkIndex(var1, 0, 1);
         var3 = this.getAdjustedWindowDefaultStartPositionUs(var3);
         Object var5 = Timeline.Window.SINGLE_WINDOW_UID;
         MediaItem var6 = this.mediaItem;
         DashManifest var7 = this.manifest;
         return var2.set(
            var5,
            var6,
            var7,
            this.presentationStartTimeMs,
            this.windowStartTimeMs,
            this.elapsedRealtimeEpochOffsetMs,
            true,
            isMovingLiveWindow(var7),
            this.liveConfiguration,
            var3,
            this.windowDurationUs,
            0,
            this.getPeriodCount() - 1,
            this.offsetInFirstPeriodUs
         );
      }

      @Override
      public int getWindowCount() {
         return 1;
      }
   }

   private final class DefaultPlayerEmsgCallback implements PlayerEmsgHandler.PlayerEmsgCallback {
      final DashMediaSource this$0;

      private DefaultPlayerEmsgCallback(DashMediaSource var1) {
         this.this$0 = var1;
      }

      @Override
      public void onDashManifestPublishTimeExpired(long var1) {
         this.this$0.onDashManifestPublishTimeExpired(var1);
      }

      @Override
      public void onDashManifestRefreshRequested() {
         this.this$0.onDashManifestRefreshRequested();
      }
   }

   public static final class Factory implements MediaSourceFactory {
      private final DashChunkSource.Factory chunkSourceFactory;
      private CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
      private DrmSessionManagerProvider drmSessionManagerProvider;
      private long fallbackTargetLiveOffsetMs;
      private LoadErrorHandlingPolicy loadErrorHandlingPolicy;
      private final com.google.android.exoplayer2.upstream.DataSource.Factory manifestDataSourceFactory;
      private ParsingLoadable$Parser<? extends DashManifest> manifestParser;

      public Factory(DashChunkSource.Factory var1, com.google.android.exoplayer2.upstream.DataSource.Factory var2) {
         this.chunkSourceFactory = (DashChunkSource.Factory)Assertions.checkNotNull(var1);
         this.manifestDataSourceFactory = var2;
         this.drmSessionManagerProvider = new DefaultDrmSessionManagerProvider();
         this.loadErrorHandlingPolicy = new DefaultLoadErrorHandlingPolicy();
         this.fallbackTargetLiveOffsetMs = 30000L;
         this.compositeSequenceableLoaderFactory = new DefaultCompositeSequenceableLoaderFactory();
      }

      public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory var1) {
         this(new DefaultDashChunkSource.Factory(var1), var1);
      }

      public DashMediaSource createMediaSource(MediaItem var1) {
         Assertions.checkNotNull(var1.localConfiguration);
         ParsingLoadable$Parser var3 = this.manifestParser;
         Object var2 = var3;
         if (var3 == null) {
            var2 = new DashManifestParser();
         }

         List var4 = var1.localConfiguration.streamKeys;
         if (!var4.isEmpty()) {
            var2 = new FilteringManifestParser((ParsingLoadable$Parser)var2, var4);
         }

         return new DashMediaSource(
            var1,
            null,
            this.manifestDataSourceFactory,
            (ParsingLoadable$Parser)var2,
            this.chunkSourceFactory,
            this.compositeSequenceableLoaderFactory,
            this.drmSessionManagerProvider.get(var1),
            this.loadErrorHandlingPolicy,
            this.fallbackTargetLiveOffsetMs
         );
      }

      public DashMediaSource createMediaSource(DashManifest var1) {
         return this.createMediaSource(
            var1, new MediaItem.Builder().setUri(Uri.EMPTY).setMediaId("DashMediaSource").setMimeType("application/dash+xml").build()
         );
      }

      public DashMediaSource createMediaSource(DashManifest var1, MediaItem var2) {
         Assertions.checkArgument(var1.dynamic ^ true);
         MediaItem.Builder var3 = var2.buildUpon().setMimeType("application/dash+xml");
         if (var2.localConfiguration == null) {
            var3.setUri(Uri.EMPTY);
         }

         var2 = var3.build();
         return new DashMediaSource(
            var2,
            var1,
            null,
            null,
            this.chunkSourceFactory,
            this.compositeSequenceableLoaderFactory,
            this.drmSessionManagerProvider.get(var2),
            this.loadErrorHandlingPolicy,
            this.fallbackTargetLiveOffsetMs
         );
      }

      @Override
      public int[] getSupportedTypes() {
         return new int[]{0};
      }

      public DashMediaSource.Factory setCompositeSequenceableLoaderFactory(CompositeSequenceableLoaderFactory var1) {
         if (var1 == null) {
            var1 = new DefaultCompositeSequenceableLoaderFactory();
         }

         this.compositeSequenceableLoaderFactory = (CompositeSequenceableLoaderFactory)var1;
         return this;
      }

      public DashMediaSource.Factory setDrmSessionManagerProvider(DrmSessionManagerProvider var1) {
         if (var1 == null) {
            var1 = new DefaultDrmSessionManagerProvider();
         }

         this.drmSessionManagerProvider = (DrmSessionManagerProvider)var1;
         return this;
      }

      public DashMediaSource.Factory setFallbackTargetLiveOffsetMs(long var1) {
         this.fallbackTargetLiveOffsetMs = var1;
         return this;
      }

      public DashMediaSource.Factory setLoadErrorHandlingPolicy(LoadErrorHandlingPolicy var1) {
         if (var1 == null) {
            var1 = new DefaultLoadErrorHandlingPolicy();
         }

         this.loadErrorHandlingPolicy = (LoadErrorHandlingPolicy)var1;
         return this;
      }

      public DashMediaSource.Factory setManifestParser(ParsingLoadable$Parser<? extends DashManifest> var1) {
         this.manifestParser = var1;
         return this;
      }
   }

   static final class Iso8601Parser implements ParsingLoadable$Parser<Long> {
      private static final Pattern TIMESTAMP_WITH_TIMEZONE_PATTERN = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      public Long parse(Uri var1, InputStream var2) throws IOException {
         String var24 = new BufferedReader(new InputStreamReader(var2, Charsets.UTF_8)).readLine();

         ParseException var10000;
         label77: {
            label90: {
               label84: {
                  try {
                     var19 = TIMESTAMP_WITH_TIMEZONE_PATTERN.matcher(var24);
                     if (var19.matches()) {
                        break label84;
                     }

                     String var20 = String.valueOf(var24);
                     if (var20.length() != 0) {
                        var21 = "Couldn't parse timestamp: ".concat(var20);
                        break label90;
                     }
                  } catch (ParseException var18) {
                     var10000 = var18;
                     boolean var10001 = false;
                     break label77;
                  }

                  try {
                     var21 = new String("Couldn't parse timestamp: ");
                     break label90;
                  } catch (ParseException var17) {
                     var10000 = var17;
                     boolean var27 = false;
                     break label77;
                  }
               }

               long var7;
               try {
                  String var11 = var19.group(1);
                  SimpleDateFormat var25 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                  var25.setTimeZone(TimeZone.getTimeZone("UTC"));
                  var7 = var25.parse(var11).getTime();
                  if ("Z".equals(var19.group(2))) {
                     return var7;
                  }
               } catch (ParseException var16) {
                  var10000 = var16;
                  boolean var29 = false;
                  break label77;
               }

               long var3;
               label54: {
                  label53: {
                     try {
                        if ("+".equals(var19.group(4))) {
                           break label53;
                        }
                     } catch (ParseException var15) {
                        var10000 = var15;
                        boolean var30 = false;
                        break label77;
                     }

                     var3 = -1L;
                     break label54;
                  }

                  var3 = 1L;
               }

               long var5;
               long var9;
               label47: {
                  label46: {
                     try {
                        var9 = Long.parseLong(var19.group(5));
                        var22 = var19.group(7);
                        if (TextUtils.isEmpty(var22)) {
                           break label46;
                        }
                     } catch (ParseException var14) {
                        var10000 = var14;
                        boolean var31 = false;
                        break label77;
                     }

                     try {
                        var5 = Long.parseLong(var22);
                        break label47;
                     } catch (ParseException var13) {
                        var10000 = var13;
                        boolean var32 = false;
                        break label77;
                     }
                  }

                  var5 = 0L;
               }

               var3 = var7 - var3 * (var9 * 60L + var5) * 60L * 1000L;
               return var3;
            }

            try {
               throw ParserException.createForMalformedManifest(var21, null);
            } catch (ParseException var12) {
               var10000 = var12;
               boolean var28 = false;
            }
         }

         ParseException var23 = var10000;
         throw ParserException.createForMalformedManifest(null, var23);
      }
   }

   private final class ManifestCallback implements Loader$Callback<ParsingLoadable<DashManifest>> {
      final DashMediaSource this$0;

      private ManifestCallback(DashMediaSource var1) {
         this.this$0 = var1;
      }

      public void onLoadCanceled(ParsingLoadable<DashManifest> var1, long var2, long var4, boolean var6) {
         this.this$0.onLoadCanceled(var1, var2, var4);
      }

      public void onLoadCompleted(ParsingLoadable<DashManifest> var1, long var2, long var4) {
         this.this$0.onManifestLoadCompleted(var1, var2, var4);
      }

      public LoadErrorAction onLoadError(ParsingLoadable<DashManifest> var1, long var2, long var4, IOException var6, int var7) {
         return this.this$0.onManifestLoadError(var1, var2, var4, var6, var7);
      }
   }

   final class ManifestLoadErrorThrower implements LoaderErrorThrower {
      final DashMediaSource this$0;

      ManifestLoadErrorThrower(DashMediaSource var1) {
         this.this$0 = var1;
      }

      private void maybeThrowManifestError() throws IOException {
         if (this.this$0.manifestFatalError != null) {
            throw this.this$0.manifestFatalError;
         }
      }

      @Override
      public void maybeThrowError() throws IOException {
         this.this$0.loader.maybeThrowError();
         this.maybeThrowManifestError();
      }

      @Override
      public void maybeThrowError(int var1) throws IOException {
         this.this$0.loader.maybeThrowError(var1);
         this.maybeThrowManifestError();
      }
   }

   private final class UtcTimestampCallback implements Loader$Callback<ParsingLoadable<Long>> {
      final DashMediaSource this$0;

      private UtcTimestampCallback(DashMediaSource var1) {
         this.this$0 = var1;
      }

      public void onLoadCanceled(ParsingLoadable<Long> var1, long var2, long var4, boolean var6) {
         this.this$0.onLoadCanceled(var1, var2, var4);
      }

      public void onLoadCompleted(ParsingLoadable<Long> var1, long var2, long var4) {
         this.this$0.onUtcTimestampLoadCompleted(var1, var2, var4);
      }

      public LoadErrorAction onLoadError(ParsingLoadable<Long> var1, long var2, long var4, IOException var6, int var7) {
         return this.this$0.onUtcTimestampLoadError(var1, var2, var4, var6);
      }
   }

   private static final class XsDateTimeParser implements ParsingLoadable$Parser<Long> {
      private XsDateTimeParser() {
      }

      public Long parse(Uri var1, InputStream var2) throws IOException {
         return Util.parseXsDateTime(new BufferedReader(new InputStreamReader(var2)).readLine());
      }
   }
}
