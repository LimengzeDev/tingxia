package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.CompositeMediaSource;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MaskingMediaPeriod;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.ui.AdViewProvider;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class AdsMediaSource extends CompositeMediaSource<MediaSource.MediaPeriodId> {
   private static final MediaSource.MediaPeriodId CHILD_SOURCE_MEDIA_PERIOD_ID = new MediaSource.MediaPeriodId(new Object());
   private final MediaSource.Factory adMediaSourceFactory;
   private AdsMediaSource.AdMediaSourceHolder[][] adMediaSourceHolders;
   private AdPlaybackState adPlaybackState;
   private final DataSpec adTagDataSpec;
   private final AdViewProvider adViewProvider;
   private final Object adsId;
   private final AdsLoader adsLoader;
   private AdsMediaSource.ComponentListener componentListener;
   private final MediaSource contentMediaSource;
   private Timeline contentTimeline;
   private final Handler mainHandler;
   private final Timeline.Period period;

   public AdsMediaSource(MediaSource var1, DataSpec var2, Object var3, MediaSource.Factory var4, AdsLoader var5, AdViewProvider var6) {
      this.contentMediaSource = var1;
      this.adMediaSourceFactory = var4;
      this.adsLoader = var5;
      this.adViewProvider = var6;
      this.adTagDataSpec = var2;
      this.adsId = var3;
      this.mainHandler = new Handler(Looper.getMainLooper());
      this.period = new Timeline.Period();
      this.adMediaSourceHolders = new AdsMediaSource.AdMediaSourceHolder[0][];
      var5.setSupportedContentTypes(var4.getSupportedTypes());
   }

   private long[][] getAdDurationsUs() {
      long[][] var5 = new long[this.adMediaSourceHolders.length][];
      int var1 = 0;

      while (true) {
         AdsMediaSource.AdMediaSourceHolder[][] var6 = this.adMediaSourceHolders;
         if (var1 >= var6.length) {
            return var5;
         }

         var5[var1] = new long[var6[var1].length];
         int var2 = 0;

         while (true) {
            var6 = this.adMediaSourceHolders;
            if (var2 >= var6[var1].length) {
               var1++;
               break;
            }

            AdsMediaSource.AdMediaSourceHolder var7 = var6[var1][var2];
            long[] var9 = var5[var1];
            long var3;
            if (var7 == null) {
               var3 = -9223372036854775807L;
            } else {
               var3 = var7.getDurationUs();
            }

            var9[var2] = var3;
            var2++;
         }
      }
   }

   private void maybeUpdateAdMediaSources() {
      AdPlaybackState var3 = this.adPlaybackState;
      if (var3 != null) {
         for (int var1 = 0; var1 < this.adMediaSourceHolders.length; var1++) {
            int var2 = 0;

            while (true) {
               AdsMediaSource.AdMediaSourceHolder[][] var4 = this.adMediaSourceHolders;
               if (var2 >= var4[var1].length) {
                  break;
               }

               AdsMediaSource.AdMediaSourceHolder var8 = var4[var1][var2];
               AdPlaybackState.AdGroup var5 = var3.getAdGroup(var1);
               if (var8 != null && !var8.hasMediaSource() && var2 < var5.uris.length) {
                  Uri var9 = var5.uris[var2];
                  if (var9 != null) {
                     MediaItem.Builder var7 = new MediaItem.Builder().setUri(var9);
                     MediaItem.LocalConfiguration var6 = this.contentMediaSource.getMediaItem().localConfiguration;
                     if (var6 != null) {
                        var7.setDrmConfiguration(var6.drmConfiguration);
                     }

                     var8.initializeWithMediaSource(this.adMediaSourceFactory.createMediaSource(var7.build()), var9);
                  }
               }

               var2++;
            }
         }
      }
   }

   private void maybeUpdateSourceInfo() {
      Timeline var1 = this.contentTimeline;
      AdPlaybackState var2 = this.adPlaybackState;
      if (var2 != null && var1 != null) {
         if (var2.adGroupCount == 0) {
            this.refreshSourceInfo(var1);
         } else {
            this.adPlaybackState = this.adPlaybackState.withAdDurationsUs(this.getAdDurationsUs());
            this.refreshSourceInfo(new SinglePeriodAdTimeline(var1, this.adPlaybackState));
         }
      }
   }

   private void onAdPlaybackState(AdPlaybackState var1) {
      AdPlaybackState var3 = this.adPlaybackState;
      boolean var2 = false;
      if (var3 == null) {
         AdsMediaSource.AdMediaSourceHolder[][] var4 = new AdsMediaSource.AdMediaSourceHolder[var1.adGroupCount][];
         this.adMediaSourceHolders = var4;
         Arrays.fill(var4, new AdsMediaSource.AdMediaSourceHolder[0]);
      } else {
         if (var1.adGroupCount == this.adPlaybackState.adGroupCount) {
            var2 = true;
         }

         Assertions.checkState(var2);
      }

      this.adPlaybackState = var1;
      this.maybeUpdateAdMediaSources();
      this.maybeUpdateSourceInfo();
   }

   @Override
   public MediaPeriod createPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3) {
      if (((AdPlaybackState)Assertions.checkNotNull(this.adPlaybackState)).adGroupCount > 0 && var1.isAd()) {
         int var6 = var1.adGroupIndex;
         int var5 = var1.adIndexInAdGroup;
         AdsMediaSource.AdMediaSourceHolder[][] var7 = this.adMediaSourceHolders;
         if (var7[var6].length <= var5) {
            var7[var6] = Arrays.copyOf(var7[var6], var5 + 1);
         }

         AdsMediaSource.AdMediaSourceHolder var8 = this.adMediaSourceHolders[var6][var5];
         AdsMediaSource.AdMediaSourceHolder var10 = var8;
         if (var8 == null) {
            var10 = new AdsMediaSource.AdMediaSourceHolder(this, var1);
            this.adMediaSourceHolders[var6][var5] = var10;
            this.maybeUpdateAdMediaSources();
         }

         return var10.createMediaPeriod(var1, var2, var3);
      } else {
         MaskingMediaPeriod var9 = new MaskingMediaPeriod(var1, var2, var3);
         var9.setMediaSource(this.contentMediaSource);
         var9.createPeriod(var1);
         return var9;
      }
   }

   @Override
   public MediaItem getMediaItem() {
      return this.contentMediaSource.getMediaItem();
   }

   protected MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(MediaSource.MediaPeriodId var1, MediaSource.MediaPeriodId var2) {
      if (!var1.isAd()) {
         var1 = var2;
      }

      return var1;
   }

   protected void onChildSourceInfoRefreshed(MediaSource.MediaPeriodId var1, MediaSource var2, Timeline var3) {
      if (var1.isAd()) {
         int var5 = var1.adGroupIndex;
         int var4 = var1.adIndexInAdGroup;
         ((AdsMediaSource.AdMediaSourceHolder)Assertions.checkNotNull(this.adMediaSourceHolders[var5][var4])).handleSourceInfoRefresh(var3);
      } else {
         int var7 = var3.getPeriodCount();
         boolean var6 = true;
         if (var7 != 1) {
            var6 = false;
         }

         Assertions.checkArgument(var6);
         this.contentTimeline = var3;
      }

      this.maybeUpdateSourceInfo();
   }

   @Override
   protected void prepareSourceInternal(TransferListener var1) {
      super.prepareSourceInternal(var1);
      AdsMediaSource.ComponentListener var2 = new AdsMediaSource.ComponentListener(this);
      this.componentListener = var2;
      this.prepareChildSource(CHILD_SOURCE_MEDIA_PERIOD_ID, this.contentMediaSource);
      this.mainHandler.post(new AdsMediaSource$$ExternalSyntheticLambda0(this, var2));
   }

   @Override
   public void releasePeriod(MediaPeriod var1) {
      MaskingMediaPeriod var2 = (MaskingMediaPeriod)var1;
      MediaSource.MediaPeriodId var3 = var2.id;
      if (var3.isAd()) {
         AdsMediaSource.AdMediaSourceHolder var4 = (AdsMediaSource.AdMediaSourceHolder)Assertions.checkNotNull(
            this.adMediaSourceHolders[var3.adGroupIndex][var3.adIndexInAdGroup]
         );
         var4.releaseMediaPeriod(var2);
         if (var4.isInactive()) {
            var4.release();
            this.adMediaSourceHolders[var3.adGroupIndex][var3.adIndexInAdGroup] = null;
         }
      } else {
         var2.releasePeriod();
      }
   }

   @Override
   protected void releaseSourceInternal() {
      super.releaseSourceInternal();
      AdsMediaSource.ComponentListener var1 = (AdsMediaSource.ComponentListener)Assertions.checkNotNull(this.componentListener);
      this.componentListener = null;
      var1.stop();
      this.contentTimeline = null;
      this.adPlaybackState = null;
      this.adMediaSourceHolders = new AdsMediaSource.AdMediaSourceHolder[0][];
      this.mainHandler.post(new AdsMediaSource$$ExternalSyntheticLambda1(this, var1));
   }

   public static final class AdLoadException extends IOException {
      public static final int TYPE_AD = 0;
      public static final int TYPE_AD_GROUP = 1;
      public static final int TYPE_ALL_ADS = 2;
      public static final int TYPE_UNEXPECTED = 3;
      public final int type;

      private AdLoadException(int var1, Exception var2) {
         super(var2);
         this.type = var1;
      }

      public static AdsMediaSource.AdLoadException createForAd(Exception var0) {
         return new AdsMediaSource.AdLoadException(0, var0);
      }

      public static AdsMediaSource.AdLoadException createForAdGroup(Exception var0, int var1) {
         StringBuilder var2 = new StringBuilder(35);
         var2.append("Failed to load ad group ");
         var2.append(var1);
         return new AdsMediaSource.AdLoadException(1, new IOException(var2.toString(), var0));
      }

      public static AdsMediaSource.AdLoadException createForAllAds(Exception var0) {
         return new AdsMediaSource.AdLoadException(2, var0);
      }

      public static AdsMediaSource.AdLoadException createForUnexpected(RuntimeException var0) {
         return new AdsMediaSource.AdLoadException(3, var0);
      }

      public RuntimeException getRuntimeExceptionForUnexpected() {
         boolean var1;
         if (this.type == 3) {
            var1 = true;
         } else {
            var1 = false;
         }

         Assertions.checkState(var1);
         return (RuntimeException)Assertions.checkNotNull(this.getCause());
      }

      @Documented
      @Retention(RetentionPolicy.SOURCE)
      @Target({ElementType.TYPE_USE})
      public @interface Type {
      }
   }

   private final class AdMediaSourceHolder {
      private final List<MaskingMediaPeriod> activeMediaPeriods;
      private MediaSource adMediaSource;
      private Uri adUri;
      private final MediaSource.MediaPeriodId id;
      final AdsMediaSource this$0;
      private Timeline timeline;

      public AdMediaSourceHolder(AdsMediaSource var1, MediaSource.MediaPeriodId var2) {
         this.this$0 = var1;
         this.id = var2;
         this.activeMediaPeriods = new ArrayList<>();
      }

      public MediaPeriod createMediaPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3) {
         MaskingMediaPeriod var6 = new MaskingMediaPeriod(var1, var2, var3);
         this.activeMediaPeriods.add(var6);
         MediaSource var5 = this.adMediaSource;
         if (var5 != null) {
            var6.setMediaSource(var5);
            var6.setPrepareListener(this.this$0.new AdPrepareListener(this.this$0, (Uri)Assertions.checkNotNull(this.adUri)));
         }

         Timeline var7 = this.timeline;
         if (var7 != null) {
            var6.createPeriod(new MediaSource.MediaPeriodId(var7.getUidOfPeriod(0), var1.windowSequenceNumber));
         }

         return var6;
      }

      public long getDurationUs() {
         Timeline var3 = this.timeline;
         long var1;
         if (var3 == null) {
            var1 = -9223372036854775807L;
         } else {
            var1 = var3.getPeriod(0, this.this$0.period).getDurationUs();
         }

         return var1;
      }

      public void handleSourceInfoRefresh(Timeline var1) {
         int var3 = var1.getPeriodCount();
         int var2 = 0;
         boolean var4 = true;
         if (var3 != 1) {
            var4 = false;
         }

         Assertions.checkArgument(var4);
         if (this.timeline == null) {
            for (Object var6 = var1.getUidOfPeriod(0); var2 < this.activeMediaPeriods.size(); var2++) {
               MaskingMediaPeriod var5 = this.activeMediaPeriods.get(var2);
               var5.createPeriod(new MediaSource.MediaPeriodId(var6, var5.id.windowSequenceNumber));
            }
         }

         this.timeline = var1;
      }

      public boolean hasMediaSource() {
         boolean var1;
         if (this.adMediaSource != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void initializeWithMediaSource(MediaSource var1, Uri var2) {
         this.adMediaSource = var1;
         this.adUri = var2;

         for (int var3 = 0; var3 < this.activeMediaPeriods.size(); var3++) {
            MaskingMediaPeriod var4 = this.activeMediaPeriods.get(var3);
            var4.setMediaSource(var1);
            var4.setPrepareListener(this.this$0.new AdPrepareListener(this.this$0, var2));
         }

         this.this$0.prepareChildSource(this.id, var1);
      }

      public boolean isInactive() {
         return this.activeMediaPeriods.isEmpty();
      }

      public void release() {
         if (this.hasMediaSource()) {
            this.this$0.releaseChildSource(this.id);
         }
      }

      public void releaseMediaPeriod(MaskingMediaPeriod var1) {
         this.activeMediaPeriods.remove(var1);
         var1.releasePeriod();
      }
   }

   private final class AdPrepareListener implements MaskingMediaPeriod.PrepareListener {
      private final Uri adUri;
      final AdsMediaSource this$0;

      public AdPrepareListener(AdsMediaSource var1, Uri var2) {
         this.this$0 = var1;
         this.adUri = var2;
      }

      @Override
      public void onPrepareComplete(MediaSource.MediaPeriodId var1) {
         this.this$0.mainHandler.post(new AdsMediaSource$AdPrepareListener$$ExternalSyntheticLambda0(this, var1));
      }

      @Override
      public void onPrepareError(MediaSource.MediaPeriodId var1, IOException var2) {
         this.this$0
            .createEventDispatcher(var1)
            .loadError(
               new LoadEventInfo(LoadEventInfo.getNewId(), new DataSpec(this.adUri), SystemClock.elapsedRealtime()),
               6,
               AdsMediaSource.AdLoadException.createForAd(var2),
               true
            );
         this.this$0.mainHandler.post(new AdsMediaSource$AdPrepareListener$$ExternalSyntheticLambda1(this, var1, var2));
      }
   }

   private final class ComponentListener implements AdsLoader.EventListener {
      private final Handler playerHandler;
      private volatile boolean stopped;
      final AdsMediaSource this$0;

      public ComponentListener(AdsMediaSource var1) {
         this.this$0 = var1;
         this.playerHandler = Util.createHandlerForCurrentLooper();
      }

      @Override
      public void onAdLoadError(AdsMediaSource.AdLoadException var1, DataSpec var2) {
         if (!this.stopped) {
            this.this$0.createEventDispatcher(null).loadError(new LoadEventInfo(LoadEventInfo.getNewId(), var2, SystemClock.elapsedRealtime()), 6, var1, true);
         }
      }

      @Override
      public void onAdPlaybackState(AdPlaybackState var1) {
         if (!this.stopped) {
            this.playerHandler.post(new AdsMediaSource$ComponentListener$$ExternalSyntheticLambda0(this, var1));
         }
      }

      public void stop() {
         this.stopped = true;
         this.playerHandler.removeCallbacksAndMessages(null);
      }
   }
}
