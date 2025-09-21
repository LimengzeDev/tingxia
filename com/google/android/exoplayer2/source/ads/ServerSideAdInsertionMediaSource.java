package com.google.android.exoplayer2.source.ads;

import android.os.Handler;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.EmptySampleStream;
import com.google.android.exoplayer2.source.ForwardingTimeline;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.google.common.collect.ListMultimap;
import com.google.common.collect.UnmodifiableIterator;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class ServerSideAdInsertionMediaSource
   extends BaseMediaSource
   implements MediaSource.MediaSourceCaller,
   MediaSourceEventListener,
   DrmSessionEventListener {
   private final ServerSideAdInsertionMediaSource.AdPlaybackStateUpdater adPlaybackStateUpdater;
   private ImmutableMap<Object, AdPlaybackState> adPlaybackStates;
   private Timeline contentTimeline;
   private final DrmSessionEventListener.EventDispatcher drmEventDispatcherWithoutId;
   private ServerSideAdInsertionMediaSource.SharedMediaPeriod lastUsedMediaPeriod;
   private final ListMultimap<Pair<Long, Object>, ServerSideAdInsertionMediaSource.SharedMediaPeriod> mediaPeriods;
   private final MediaSource mediaSource;
   private final MediaSourceEventListener.EventDispatcher mediaSourceEventDispatcherWithoutId;
   private Handler playbackHandler;

   public ServerSideAdInsertionMediaSource(MediaSource var1, ServerSideAdInsertionMediaSource.AdPlaybackStateUpdater var2) {
      this.mediaSource = var1;
      this.adPlaybackStateUpdater = var2;
      this.mediaPeriods = ArrayListMultimap.create();
      this.adPlaybackStates = ImmutableMap.of();
      this.mediaSourceEventDispatcherWithoutId = this.createEventDispatcher(null);
      this.drmEventDispatcherWithoutId = this.createDrmEventDispatcher(null);
   }

   private static MediaLoadData correctMediaLoadData(ServerSideAdInsertionMediaSource.MediaPeriodImpl var0, MediaLoadData var1, AdPlaybackState var2) {
      return new MediaLoadData(
         var1.dataType,
         var1.trackType,
         var1.trackFormat,
         var1.trackSelectionReason,
         var1.trackSelectionData,
         correctMediaLoadDataPositionMs(var1.mediaStartTimeMs, var0, var2),
         correctMediaLoadDataPositionMs(var1.mediaEndTimeMs, var0, var2)
      );
   }

   private static long correctMediaLoadDataPositionMs(long var0, ServerSideAdInsertionMediaSource.MediaPeriodImpl var2, AdPlaybackState var3) {
      if (var0 == -9223372036854775807L) {
         return -9223372036854775807L;
      } else {
         var0 = Util.msToUs(var0);
         MediaSource.MediaPeriodId var6 = var2.mediaPeriodId;
         if (var6.isAd()) {
            var0 = ServerSideAdInsertionUtil.getMediaPeriodPositionUsForAd(var0, var6.adGroupIndex, var6.adIndexInAdGroup, var3);
         } else {
            var0 = ServerSideAdInsertionUtil.getMediaPeriodPositionUsForContent(var0, -1, var3);
         }

         return Util.usToMs(var0);
      }
   }

   private static long getMediaPeriodEndPositionUs(ServerSideAdInsertionMediaSource.MediaPeriodImpl var0, AdPlaybackState var1) {
      MediaSource.MediaPeriodId var5 = var0.mediaPeriodId;
      if (var5.isAd()) {
         AdPlaybackState.AdGroup var7 = var1.getAdGroup(var5.adGroupIndex);
         long var8;
         if (var7.count == -1) {
            var8 = 0L;
         } else {
            var8 = var7.durationsUs[var5.adIndexInAdGroup];
         }

         return var8;
      } else {
         int var2 = var5.nextAdGroupIndex;
         long var3 = Long.MAX_VALUE;
         if (var2 == -1) {
            return Long.MAX_VALUE;
         } else {
            AdPlaybackState.AdGroup var6 = var1.getAdGroup(var5.nextAdGroupIndex);
            if (var6.timeUs != Long.MIN_VALUE) {
               var3 = var6.timeUs;
            }

            return var3;
         }
      }
   }

   private ServerSideAdInsertionMediaSource.MediaPeriodImpl getMediaPeriodForEvent(MediaSource.MediaPeriodId var1, MediaLoadData var2, boolean var3) {
      if (var1 == null) {
         return null;
      } else {
         List var6 = this.mediaPeriods.get(new Pair(var1.windowSequenceNumber, var1.periodUid));
         if (var6.isEmpty()) {
            return null;
         } else if (var3) {
            ServerSideAdInsertionMediaSource.SharedMediaPeriod var7 = (ServerSideAdInsertionMediaSource.SharedMediaPeriod)Iterables.getLast(var6);
            ServerSideAdInsertionMediaSource.MediaPeriodImpl var8;
            if (var7.loadingPeriod != null) {
               var8 = var7.loadingPeriod;
            } else {
               var8 = (ServerSideAdInsertionMediaSource.MediaPeriodImpl)Iterables.getLast(var7.mediaPeriods);
            }

            return var8;
         } else {
            for (int var4 = 0; var4 < var6.size(); var4++) {
               ServerSideAdInsertionMediaSource.MediaPeriodImpl var5 = ((ServerSideAdInsertionMediaSource.SharedMediaPeriod)var6.get(var4))
                  .getMediaPeriodForEvent(var2);
               if (var5 != null) {
                  return var5;
               }
            }

            return ((ServerSideAdInsertionMediaSource.SharedMediaPeriod)var6.get(0)).mediaPeriods.get(0);
         }
      }
   }

   private void releaseLastUsedMediaPeriod() {
      ServerSideAdInsertionMediaSource.SharedMediaPeriod var1 = this.lastUsedMediaPeriod;
      if (var1 != null) {
         var1.release(this.mediaSource);
         this.lastUsedMediaPeriod = null;
      }
   }

   @Override
   public MediaPeriod createPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3) {
      Pair var11 = new Pair(var1.windowSequenceNumber, var1.periodUid);
      ServerSideAdInsertionMediaSource.SharedMediaPeriod var9 = this.lastUsedMediaPeriod;
      boolean var5 = false;
      boolean var6 = false;
      ServerSideAdInsertionMediaSource.SharedMediaPeriod var10;
      if (var9 != null) {
         if (var9.periodUid.equals(var1.periodUid)) {
            var10 = this.lastUsedMediaPeriod;
            this.mediaPeriods.put(var11, var10);
            var5 = true;
         } else {
            this.lastUsedMediaPeriod.release(this.mediaSource);
            var10 = null;
            var5 = var6;
         }

         this.lastUsedMediaPeriod = null;
      } else {
         var10 = null;
      }

      var9 = var10;
      if (var10 == null) {
         var9 = (ServerSideAdInsertionMediaSource.SharedMediaPeriod)Iterables.getLast(this.mediaPeriods.get(var11), null);
         if (var9 == null || !var9.canReuseMediaPeriod(var1, var3)) {
            AdPlaybackState var14 = (AdPlaybackState)Assertions.checkNotNull((AdPlaybackState)this.adPlaybackStates.get(var1.periodUid));
            long var7 = ServerSideAdInsertionUtil.getStreamPositionUs(var3, var1, var14);
            var9 = new ServerSideAdInsertionMediaSource.SharedMediaPeriod(
               this.mediaSource.createPeriod(new MediaSource.MediaPeriodId(var1.periodUid, var1.windowSequenceNumber), var2, var7), var1.periodUid, var14
            );
            this.mediaPeriods.put(var11, var9);
         }
      }

      ServerSideAdInsertionMediaSource.MediaPeriodImpl var12 = new ServerSideAdInsertionMediaSource.MediaPeriodImpl(
         var9, var1, this.createEventDispatcher(var1), this.createDrmEventDispatcher(var1)
      );
      var9.add(var12);
      if (var5 && var9.trackSelections.length > 0) {
         var12.seekToUs(var3);
      }

      return var12;
   }

   @Override
   protected void disableInternal() {
      this.releaseLastUsedMediaPeriod();
      this.mediaSource.disable(this);
   }

   @Override
   protected void enableInternal() {
      this.mediaSource.enable(this);
   }

   @Override
   public MediaItem getMediaItem() {
      return this.mediaSource.getMediaItem();
   }

   @Override
   public void maybeThrowSourceInfoRefreshError() throws IOException {
      this.mediaSource.maybeThrowSourceInfoRefreshError();
   }

   @Override
   public void onDownstreamFormatChanged(int var1, MediaSource.MediaPeriodId var2, MediaLoadData var3) {
      ServerSideAdInsertionMediaSource.MediaPeriodImpl var4 = this.getMediaPeriodForEvent(var2, var3, false);
      if (var4 == null) {
         this.mediaSourceEventDispatcherWithoutId.downstreamFormatChanged(var3);
      } else {
         var4.sharedPeriod.onDownstreamFormatChanged(var4, var3);
         var4.mediaSourceEventDispatcher
            .downstreamFormatChanged(
               correctMediaLoadData(
                  var4, var3, (AdPlaybackState)Assertions.checkNotNull((AdPlaybackState)this.adPlaybackStates.get(var4.mediaPeriodId.periodUid))
               )
            );
      }
   }

   @Override
   public void onDrmKeysLoaded(int var1, MediaSource.MediaPeriodId var2) {
      ServerSideAdInsertionMediaSource.MediaPeriodImpl var3 = this.getMediaPeriodForEvent(var2, null, false);
      if (var3 == null) {
         this.drmEventDispatcherWithoutId.drmKeysLoaded();
      } else {
         var3.drmEventDispatcher.drmKeysLoaded();
      }
   }

   @Override
   public void onDrmKeysRemoved(int var1, MediaSource.MediaPeriodId var2) {
      ServerSideAdInsertionMediaSource.MediaPeriodImpl var3 = this.getMediaPeriodForEvent(var2, null, false);
      if (var3 == null) {
         this.drmEventDispatcherWithoutId.drmKeysRemoved();
      } else {
         var3.drmEventDispatcher.drmKeysRemoved();
      }
   }

   @Override
   public void onDrmKeysRestored(int var1, MediaSource.MediaPeriodId var2) {
      ServerSideAdInsertionMediaSource.MediaPeriodImpl var3 = this.getMediaPeriodForEvent(var2, null, false);
      if (var3 == null) {
         this.drmEventDispatcherWithoutId.drmKeysRestored();
      } else {
         var3.drmEventDispatcher.drmKeysRestored();
      }
   }

   @Override
   public void onDrmSessionAcquired(int var1, MediaSource.MediaPeriodId var2, int var3) {
      ServerSideAdInsertionMediaSource.MediaPeriodImpl var4 = this.getMediaPeriodForEvent(var2, null, true);
      if (var4 == null) {
         this.drmEventDispatcherWithoutId.drmSessionAcquired(var3);
      } else {
         var4.drmEventDispatcher.drmSessionAcquired(var3);
      }
   }

   @Override
   public void onDrmSessionManagerError(int var1, MediaSource.MediaPeriodId var2, Exception var3) {
      ServerSideAdInsertionMediaSource.MediaPeriodImpl var4 = this.getMediaPeriodForEvent(var2, null, false);
      if (var4 == null) {
         this.drmEventDispatcherWithoutId.drmSessionManagerError(var3);
      } else {
         var4.drmEventDispatcher.drmSessionManagerError(var3);
      }
   }

   @Override
   public void onDrmSessionReleased(int var1, MediaSource.MediaPeriodId var2) {
      ServerSideAdInsertionMediaSource.MediaPeriodImpl var3 = this.getMediaPeriodForEvent(var2, null, false);
      if (var3 == null) {
         this.drmEventDispatcherWithoutId.drmSessionReleased();
      } else {
         var3.drmEventDispatcher.drmSessionReleased();
      }
   }

   @Override
   public void onLoadCanceled(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4) {
      ServerSideAdInsertionMediaSource.MediaPeriodImpl var5 = this.getMediaPeriodForEvent(var2, var4, true);
      if (var5 == null) {
         this.mediaSourceEventDispatcherWithoutId.loadCanceled(var3, var4);
      } else {
         var5.sharedPeriod.onLoadFinished(var3);
         var5.mediaSourceEventDispatcher
            .loadCanceled(
               var3,
               correctMediaLoadData(
                  var5, var4, (AdPlaybackState)Assertions.checkNotNull((AdPlaybackState)this.adPlaybackStates.get(var5.mediaPeriodId.periodUid))
               )
            );
      }
   }

   @Override
   public void onLoadCompleted(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4) {
      ServerSideAdInsertionMediaSource.MediaPeriodImpl var5 = this.getMediaPeriodForEvent(var2, var4, true);
      if (var5 == null) {
         this.mediaSourceEventDispatcherWithoutId.loadCompleted(var3, var4);
      } else {
         var5.sharedPeriod.onLoadFinished(var3);
         var5.mediaSourceEventDispatcher
            .loadCompleted(
               var3,
               correctMediaLoadData(
                  var5, var4, (AdPlaybackState)Assertions.checkNotNull((AdPlaybackState)this.adPlaybackStates.get(var5.mediaPeriodId.periodUid))
               )
            );
      }
   }

   @Override
   public void onLoadError(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4, IOException var5, boolean var6) {
      ServerSideAdInsertionMediaSource.MediaPeriodImpl var7 = this.getMediaPeriodForEvent(var2, var4, true);
      if (var7 == null) {
         this.mediaSourceEventDispatcherWithoutId.loadError(var3, var4, var5, var6);
      } else {
         if (var6) {
            var7.sharedPeriod.onLoadFinished(var3);
         }

         var7.mediaSourceEventDispatcher
            .loadError(
               var3,
               correctMediaLoadData(
                  var7, var4, (AdPlaybackState)Assertions.checkNotNull((AdPlaybackState)this.adPlaybackStates.get(var7.mediaPeriodId.periodUid))
               ),
               var5,
               var6
            );
      }
   }

   @Override
   public void onLoadStarted(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4) {
      ServerSideAdInsertionMediaSource.MediaPeriodImpl var5 = this.getMediaPeriodForEvent(var2, var4, true);
      if (var5 == null) {
         this.mediaSourceEventDispatcherWithoutId.loadStarted(var3, var4);
      } else {
         var5.sharedPeriod.onLoadStarted(var3, var4);
         var5.mediaSourceEventDispatcher
            .loadStarted(
               var3,
               correctMediaLoadData(
                  var5, var4, (AdPlaybackState)Assertions.checkNotNull((AdPlaybackState)this.adPlaybackStates.get(var5.mediaPeriodId.periodUid))
               )
            );
      }
   }

   @Override
   public void onSourceInfoRefreshed(MediaSource var1, Timeline var2) {
      this.contentTimeline = var2;
      ServerSideAdInsertionMediaSource.AdPlaybackStateUpdater var3 = this.adPlaybackStateUpdater;
      if ((var3 == null || !var3.onAdPlaybackStateUpdateRequested(var2)) && !this.adPlaybackStates.isEmpty()) {
         this.refreshSourceInfo(new ServerSideAdInsertionMediaSource.ServerSideAdInsertionTimeline(var2, this.adPlaybackStates));
      }
   }

   @Override
   public void onUpstreamDiscarded(int var1, MediaSource.MediaPeriodId var2, MediaLoadData var3) {
      ServerSideAdInsertionMediaSource.MediaPeriodImpl var4 = this.getMediaPeriodForEvent(var2, var3, false);
      if (var4 == null) {
         this.mediaSourceEventDispatcherWithoutId.upstreamDiscarded(var3);
      } else {
         var4.mediaSourceEventDispatcher
            .upstreamDiscarded(
               correctMediaLoadData(
                  var4, var3, (AdPlaybackState)Assertions.checkNotNull((AdPlaybackState)this.adPlaybackStates.get(var4.mediaPeriodId.periodUid))
               )
            );
      }
   }

   @Override
   protected void prepareSourceInternal(TransferListener param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: invokestatic com/google/android/exoplayer2/util/Util.createHandlerForCurrentLooper ()Landroid/os/Handler;
      // 03: astore 2
      // 04: aload 0
      // 05: monitorenter
      // 06: aload 0
      // 07: aload 2
      // 08: putfield com/google/android/exoplayer2/source/ads/ServerSideAdInsertionMediaSource.playbackHandler Landroid/os/Handler;
      // 0b: aload 0
      // 0c: monitorexit
      // 0d: aload 0
      // 0e: getfield com/google/android/exoplayer2/source/ads/ServerSideAdInsertionMediaSource.mediaSource Lcom/google/android/exoplayer2/source/MediaSource;
      // 11: aload 2
      // 12: aload 0
      // 13: invokeinterface com/google/android/exoplayer2/source/MediaSource.addEventListener (Landroid/os/Handler;Lcom/google/android/exoplayer2/source/MediaSourceEventListener;)V 3
      // 18: aload 0
      // 19: getfield com/google/android/exoplayer2/source/ads/ServerSideAdInsertionMediaSource.mediaSource Lcom/google/android/exoplayer2/source/MediaSource;
      // 1c: aload 2
      // 1d: aload 0
      // 1e: invokeinterface com/google/android/exoplayer2/source/MediaSource.addDrmEventListener (Landroid/os/Handler;Lcom/google/android/exoplayer2/drm/DrmSessionEventListener;)V 3
      // 23: aload 0
      // 24: getfield com/google/android/exoplayer2/source/ads/ServerSideAdInsertionMediaSource.mediaSource Lcom/google/android/exoplayer2/source/MediaSource;
      // 27: aload 0
      // 28: aload 1
      // 29: aload 0
      // 2a: invokevirtual com/google/android/exoplayer2/source/ads/ServerSideAdInsertionMediaSource.getPlayerId ()Lcom/google/android/exoplayer2/analytics/PlayerId;
      // 2d: invokeinterface com/google/android/exoplayer2/source/MediaSource.prepareSource (Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;Lcom/google/android/exoplayer2/upstream/TransferListener;Lcom/google/android/exoplayer2/analytics/PlayerId;)V 4
      // 32: return
      // 33: astore 1
      // 34: aload 0
      // 35: monitorexit
      // 36: aload 1
      // 37: athrow
   }

   @Override
   public void releasePeriod(MediaPeriod var1) {
      ServerSideAdInsertionMediaSource.MediaPeriodImpl var2 = (ServerSideAdInsertionMediaSource.MediaPeriodImpl)var1;
      var2.sharedPeriod.remove(var2);
      if (var2.sharedPeriod.isUnused()) {
         this.mediaPeriods.remove(new Pair(var2.mediaPeriodId.windowSequenceNumber, var2.mediaPeriodId.periodUid), var2.sharedPeriod);
         if (this.mediaPeriods.isEmpty()) {
            this.lastUsedMediaPeriod = var2.sharedPeriod;
         } else {
            var2.sharedPeriod.release(this.mediaSource);
         }
      }
   }

   @Override
   protected void releaseSourceInternal() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokespecial com/google/android/exoplayer2/source/ads/ServerSideAdInsertionMediaSource.releaseLastUsedMediaPeriod ()V
      // 04: aload 0
      // 05: aconst_null
      // 06: putfield com/google/android/exoplayer2/source/ads/ServerSideAdInsertionMediaSource.contentTimeline Lcom/google/android/exoplayer2/Timeline;
      // 09: aload 0
      // 0a: monitorenter
      // 0b: aload 0
      // 0c: aconst_null
      // 0d: putfield com/google/android/exoplayer2/source/ads/ServerSideAdInsertionMediaSource.playbackHandler Landroid/os/Handler;
      // 10: aload 0
      // 11: monitorexit
      // 12: aload 0
      // 13: getfield com/google/android/exoplayer2/source/ads/ServerSideAdInsertionMediaSource.mediaSource Lcom/google/android/exoplayer2/source/MediaSource;
      // 16: aload 0
      // 17: invokeinterface com/google/android/exoplayer2/source/MediaSource.releaseSource (Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V 2
      // 1c: aload 0
      // 1d: getfield com/google/android/exoplayer2/source/ads/ServerSideAdInsertionMediaSource.mediaSource Lcom/google/android/exoplayer2/source/MediaSource;
      // 20: aload 0
      // 21: invokeinterface com/google/android/exoplayer2/source/MediaSource.removeEventListener (Lcom/google/android/exoplayer2/source/MediaSourceEventListener;)V 2
      // 26: aload 0
      // 27: getfield com/google/android/exoplayer2/source/ads/ServerSideAdInsertionMediaSource.mediaSource Lcom/google/android/exoplayer2/source/MediaSource;
      // 2a: aload 0
      // 2b: invokeinterface com/google/android/exoplayer2/source/MediaSource.removeDrmEventListener (Lcom/google/android/exoplayer2/drm/DrmSessionEventListener;)V 2
      // 30: return
      // 31: astore 1
      // 32: aload 0
      // 33: monitorexit
      // 34: aload 1
      // 35: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setAdPlaybackStates(ImmutableMap<Object, AdPlaybackState> var1) {
      Assertions.checkArgument(var1.isEmpty() ^ true);
      Handler var5 = (Handler)Assertions.checkNotNull(((AdPlaybackState)var1.values().asList().get(0)).adsId);
      UnmodifiableIterator var4 = var1.entrySet().iterator();

      while (var4.hasNext()) {
         Entry var6 = (Entry)var4.next();
         Object var7 = var6.getKey();
         AdPlaybackState var43 = (AdPlaybackState)var6.getValue();
         Assertions.checkArgument(Util.areEqual(var5, var43.adsId));
         var7 = (AdPlaybackState)this.adPlaybackStates.get(var7);
         if (var7 != null) {
            for (int var2 = var43.removedAdGroupCount; var2 < var43.adGroupCount; var2++) {
               AdPlaybackState.AdGroup var8 = var43.getAdGroup(var2);
               Assertions.checkArgument(var8.isServerSideInserted);
               if (var2 < ((AdPlaybackState)var7).adGroupCount) {
                  boolean var3;
                  if (ServerSideAdInsertionUtil.getAdCountInGroup(var43, var2) >= ServerSideAdInsertionUtil.getAdCountInGroup((AdPlaybackState)var7, var2)) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }

                  Assertions.checkArgument(var3);
               }

               if (var8.timeUs == Long.MIN_VALUE) {
                  boolean var40;
                  if (ServerSideAdInsertionUtil.getAdCountInGroup(var43, var2) == 0) {
                     var40 = true;
                  } else {
                     var40 = false;
                  }

                  Assertions.checkArgument(var40);
               }
            }
         }
      }

      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label319: {
         try {
            var5 = this.playbackHandler;
         } catch (Throwable var38) {
            var10000 = var38;
            boolean var10001 = false;
            break label319;
         }

         if (var5 == null) {
            try {
               this.adPlaybackStates = var1;
            } catch (Throwable var37) {
               var10000 = var37;
               boolean var45 = false;
               break label319;
            }
         } else {
            try {
               ServerSideAdInsertionMediaSource$$ExternalSyntheticLambda0 var41 = new ServerSideAdInsertionMediaSource$$ExternalSyntheticLambda0(this, var1);
               var5.post(var41);
            } catch (Throwable var36) {
               var10000 = var36;
               boolean var46 = false;
               break label319;
            }
         }

         label292:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var35) {
            var10000 = var35;
            boolean var47 = false;
            break label292;
         }
      }

      while (true) {
         Throwable var39 = var10000;

         try {
            // $VF: monitorexit
            throw var39;
         } catch (Throwable var34) {
            var10000 = var34;
            boolean var48 = false;
            continue;
         }
      }
   }

   public interface AdPlaybackStateUpdater {
      boolean onAdPlaybackStateUpdateRequested(Timeline var1);
   }

   private static final class MediaPeriodImpl implements MediaPeriod {
      public MediaPeriod.Callback callback;
      public final DrmSessionEventListener.EventDispatcher drmEventDispatcher;
      public boolean[] hasNotifiedDownstreamFormatChange;
      public long lastStartPositionUs;
      public final MediaSource.MediaPeriodId mediaPeriodId;
      public final MediaSourceEventListener.EventDispatcher mediaSourceEventDispatcher;
      public final ServerSideAdInsertionMediaSource.SharedMediaPeriod sharedPeriod;

      public MediaPeriodImpl(
         ServerSideAdInsertionMediaSource.SharedMediaPeriod var1,
         MediaSource.MediaPeriodId var2,
         MediaSourceEventListener.EventDispatcher var3,
         DrmSessionEventListener.EventDispatcher var4
      ) {
         this.sharedPeriod = var1;
         this.mediaPeriodId = var2;
         this.mediaSourceEventDispatcher = var3;
         this.drmEventDispatcher = var4;
         this.hasNotifiedDownstreamFormatChange = new boolean[0];
      }

      @Override
      public boolean continueLoading(long var1) {
         return this.sharedPeriod.continueLoading(this, var1);
      }

      @Override
      public void discardBuffer(long var1, boolean var3) {
         this.sharedPeriod.discardBuffer(this, var1, var3);
      }

      @Override
      public long getAdjustedSeekPositionUs(long var1, SeekParameters var3) {
         return this.sharedPeriod.getAdjustedSeekPositionUs(this, var1, var3);
      }

      @Override
      public long getBufferedPositionUs() {
         return this.sharedPeriod.getBufferedPositionUs(this);
      }

      @Override
      public long getNextLoadPositionUs() {
         return this.sharedPeriod.getNextLoadPositionUs(this);
      }

      @Override
      public List<StreamKey> getStreamKeys(List<ExoTrackSelection> var1) {
         return this.sharedPeriod.getStreamKeys(var1);
      }

      @Override
      public TrackGroupArray getTrackGroups() {
         return this.sharedPeriod.getTrackGroups();
      }

      @Override
      public boolean isLoading() {
         return this.sharedPeriod.isLoading(this);
      }

      @Override
      public void maybeThrowPrepareError() throws IOException {
         this.sharedPeriod.maybeThrowPrepareError();
      }

      @Override
      public void prepare(MediaPeriod.Callback var1, long var2) {
         this.callback = var1;
         this.sharedPeriod.prepare(this, var2);
      }

      @Override
      public long readDiscontinuity() {
         return this.sharedPeriod.readDiscontinuity(this);
      }

      @Override
      public void reevaluateBuffer(long var1) {
         this.sharedPeriod.reevaluateBuffer(this, var1);
      }

      @Override
      public long seekToUs(long var1) {
         return this.sharedPeriod.seekToUs(this, var1);
      }

      @Override
      public long selectTracks(ExoTrackSelection[] var1, boolean[] var2, SampleStream[] var3, boolean[] var4, long var5) {
         if (this.hasNotifiedDownstreamFormatChange.length == 0) {
            this.hasNotifiedDownstreamFormatChange = new boolean[var3.length];
         }

         return this.sharedPeriod.selectTracks(this, var1, var2, var3, var4, var5);
      }
   }

   private static final class SampleStreamImpl implements SampleStream {
      private final ServerSideAdInsertionMediaSource.MediaPeriodImpl mediaPeriod;
      private final int streamIndex;

      public SampleStreamImpl(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1, int var2) {
         this.mediaPeriod = var1;
         this.streamIndex = var2;
      }

      @Override
      public boolean isReady() {
         return this.mediaPeriod.sharedPeriod.isReady(this.streamIndex);
      }

      @Override
      public void maybeThrowError() throws IOException {
         this.mediaPeriod.sharedPeriod.maybeThrowError(this.streamIndex);
      }

      @Override
      public int readData(FormatHolder var1, DecoderInputBuffer var2, int var3) {
         return this.mediaPeriod.sharedPeriod.readData(this.mediaPeriod, this.streamIndex, var1, var2, var3);
      }

      @Override
      public int skipData(long var1) {
         return this.mediaPeriod.sharedPeriod.skipData(this.mediaPeriod, this.streamIndex, var1);
      }
   }

   private static final class ServerSideAdInsertionTimeline extends ForwardingTimeline {
      private final ImmutableMap<Object, AdPlaybackState> adPlaybackStates;

      public ServerSideAdInsertionTimeline(Timeline var1, ImmutableMap<Object, AdPlaybackState> var2) {
         super(var1);
         int var4 = var1.getWindowCount();
         int var3 = 0;
         boolean var5;
         if (var4 == 1) {
            var5 = true;
         } else {
            var5 = false;
         }

         Assertions.checkState(var5);

         for (Timeline.Period var6 = new Timeline.Period(); var3 < var1.getPeriodCount(); var3++) {
            var1.getPeriod(var3, var6, true);
            Assertions.checkState(var2.containsKey(Assertions.checkNotNull(var6.uid)));
         }

         this.adPlaybackStates = var2;
      }

      @Override
      public Timeline.Period getPeriod(int var1, Timeline.Period var2, boolean var3) {
         super.getPeriod(var1, var2, true);
         AdPlaybackState var12 = (AdPlaybackState)Assertions.checkNotNull((AdPlaybackState)this.adPlaybackStates.get(var2.uid));
         long var5 = var2.durationUs;
         long var9;
         if (var5 == -9223372036854775807L) {
            var9 = var12.contentDurationUs;
         } else {
            var9 = ServerSideAdInsertionUtil.getMediaPeriodPositionUsForContent(var5, -1, var12);
         }

         Timeline.Period var11 = new Timeline.Period();
         int var4 = 0;

         for (var5 = 0L; var4 < var1 + 1; var4++) {
            this.timeline.getPeriod(var4, var11, true);
            AdPlaybackState var13 = (AdPlaybackState)Assertions.checkNotNull((AdPlaybackState)this.adPlaybackStates.get(var11.uid));
            long var7 = var5;
            if (var4 == 0) {
               var7 = -ServerSideAdInsertionUtil.getMediaPeriodPositionUsForContent(-var11.getPositionInWindowUs(), -1, var13);
            }

            var5 = var7;
            if (var4 != var1) {
               var5 = var7 + ServerSideAdInsertionUtil.getMediaPeriodPositionUsForContent(var11.durationUs, -1, var13);
            }
         }

         var2.set(var2.id, var2.uid, var2.windowIndex, var9, var5, var12, var2.isPlaceholder);
         return var2;
      }

      @Override
      public Timeline.Window getWindow(int var1, Timeline.Window var2, long var3) {
         super.getWindow(var1, var2, var3);
         AdPlaybackState var9 = (AdPlaybackState)Assertions.checkNotNull(this.getPeriod(var2.firstPeriodIndex, new Timeline.Period(), true).uid);
         var9 = (AdPlaybackState)Assertions.checkNotNull((AdPlaybackState)this.adPlaybackStates.get(var9));
         long var5 = ServerSideAdInsertionUtil.getMediaPeriodPositionUsForContent(var2.positionInFirstPeriodUs, -1, var9);
         long var7 = var2.durationUs;
         var3 = -9223372036854775807L;
         if (var7 == -9223372036854775807L) {
            if (var9.contentDurationUs != -9223372036854775807L) {
               var2.durationUs = var9.contentDurationUs - var5;
            }
         } else {
            Timeline.Period var13 = this.getPeriod(var2.lastPeriodIndex, new Timeline.Period());
            if (var13.durationUs != -9223372036854775807L) {
               var3 = var13.positionInWindowUs;
               var3 = var13.durationUs + var3;
            }

            var2.durationUs = var3;
         }

         var2.positionInFirstPeriodUs = var5;
         return var2;
      }
   }

   private static final class SharedMediaPeriod implements MediaPeriod.Callback {
      private final Map<Long, Pair<LoadEventInfo, MediaLoadData>> activeLoads;
      private final MediaPeriod actualMediaPeriod;
      private AdPlaybackState adPlaybackState;
      private boolean hasStartedPreparing;
      private boolean isPrepared;
      public MediaLoadData[] lastDownstreamFormatChangeData;
      private ServerSideAdInsertionMediaSource.MediaPeriodImpl loadingPeriod;
      private final List<ServerSideAdInsertionMediaSource.MediaPeriodImpl> mediaPeriods;
      private final Object periodUid;
      public SampleStream[] sampleStreams;
      public ExoTrackSelection[] trackSelections;

      public SharedMediaPeriod(MediaPeriod var1, Object var2, AdPlaybackState var3) {
         this.actualMediaPeriod = var1;
         this.periodUid = var2;
         this.adPlaybackState = var3;
         this.mediaPeriods = new ArrayList<>();
         this.activeLoads = new HashMap<>();
         this.trackSelections = new ExoTrackSelection[0];
         this.sampleStreams = new SampleStream[0];
         this.lastDownstreamFormatChangeData = new MediaLoadData[0];
      }

      private int findMatchingStreamIndex(MediaLoadData var1) {
         if (var1.trackFormat == null) {
            return -1;
         } else {
            int var2 = 0;

            while (true) {
               ExoTrackSelection[] var5 = this.trackSelections;
               if (var2 >= var5.length) {
                  return -1;
               }

               if (var5[var2] != null) {
                  TrackGroup var7 = var5[var2].getTrackGroup();
                  boolean var3;
                  if (var1.trackType == 0 && var7.equals(this.getTrackGroups().get(0))) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }

                  for (int var4 = 0; var4 < var7.length; var4++) {
                     Format var6 = var7.getFormat(var4);
                     if (var6.equals(var1.trackFormat) || var3 && var6.id != null && var6.id.equals(var1.trackFormat.id)) {
                        return var2;
                     }
                  }
               }

               var2++;
            }
         }
      }

      private long getMediaPeriodPositionUsWithEndOfSourceHandling(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1, long var2) {
         long var4 = Long.MIN_VALUE;
         if (var2 == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
         } else {
            var2 = ServerSideAdInsertionUtil.getMediaPeriodPositionUs(var2, var1.mediaPeriodId, this.adPlaybackState);
            if (var2 >= ServerSideAdInsertionMediaSource.getMediaPeriodEndPositionUs(var1, this.adPlaybackState)) {
               var2 = var4;
            }

            return var2;
         }
      }

      private long getStreamPositionUsWithNotYetStartedHandling(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1, long var2) {
         return var2 < var1.lastStartPositionUs
            ? ServerSideAdInsertionUtil.getStreamPositionUs(var1.lastStartPositionUs, var1.mediaPeriodId, this.adPlaybackState)
               - (var1.lastStartPositionUs - var2)
            : ServerSideAdInsertionUtil.getStreamPositionUs(var2, var1.mediaPeriodId, this.adPlaybackState);
      }

      private void maybeNotifyDownstreamFormatChanged(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1, int var2) {
         if (!var1.hasNotifiedDownstreamFormatChange[var2] && this.lastDownstreamFormatChangeData[var2] != null) {
            var1.hasNotifiedDownstreamFormatChange[var2] = true;
            var1.mediaSourceEventDispatcher
               .downstreamFormatChanged(
                  ServerSideAdInsertionMediaSource.correctMediaLoadData(var1, this.lastDownstreamFormatChangeData[var2], this.adPlaybackState)
               );
         }
      }

      public void add(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1) {
         this.mediaPeriods.add(var1);
      }

      public boolean canReuseMediaPeriod(MediaSource.MediaPeriodId var1, long var2) {
         ServerSideAdInsertionMediaSource.MediaPeriodImpl var7 = (ServerSideAdInsertionMediaSource.MediaPeriodImpl)Iterables.getLast(this.mediaPeriods);
         long var4 = ServerSideAdInsertionUtil.getStreamPositionUs(
            ServerSideAdInsertionMediaSource.getMediaPeriodEndPositionUs(var7, this.adPlaybackState), var7.mediaPeriodId, this.adPlaybackState
         );
         boolean var6;
         if (ServerSideAdInsertionUtil.getStreamPositionUs(var2, var1, this.adPlaybackState) == var4) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      }

      public boolean continueLoading(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1, long var2) {
         ServerSideAdInsertionMediaSource.MediaPeriodImpl var5 = this.loadingPeriod;
         if (var5 != null && !var1.equals(var5)) {
            for (Pair var6 : this.activeLoads.values()) {
               var5.mediaSourceEventDispatcher
                  .loadCompleted(
                     (LoadEventInfo)var6.first, ServerSideAdInsertionMediaSource.correctMediaLoadData(var5, (MediaLoadData)var6.second, this.adPlaybackState)
                  );
               var1.mediaSourceEventDispatcher
                  .loadStarted(
                     (LoadEventInfo)var6.first, ServerSideAdInsertionMediaSource.correctMediaLoadData(var1, (MediaLoadData)var6.second, this.adPlaybackState)
                  );
            }
         }

         this.loadingPeriod = var1;
         var2 = this.getStreamPositionUsWithNotYetStartedHandling(var1, var2);
         return this.actualMediaPeriod.continueLoading(var2);
      }

      public void discardBuffer(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1, long var2, boolean var4) {
         var2 = ServerSideAdInsertionUtil.getStreamPositionUs(var2, var1.mediaPeriodId, this.adPlaybackState);
         this.actualMediaPeriod.discardBuffer(var2, var4);
      }

      public long getAdjustedSeekPositionUs(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1, long var2, SeekParameters var4) {
         var2 = ServerSideAdInsertionUtil.getStreamPositionUs(var2, var1.mediaPeriodId, this.adPlaybackState);
         return ServerSideAdInsertionUtil.getMediaPeriodPositionUs(
            this.actualMediaPeriod.getAdjustedSeekPositionUs(var2, var4), var1.mediaPeriodId, this.adPlaybackState
         );
      }

      public long getBufferedPositionUs(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1) {
         return this.getMediaPeriodPositionUsWithEndOfSourceHandling(var1, this.actualMediaPeriod.getBufferedPositionUs());
      }

      public ServerSideAdInsertionMediaSource.MediaPeriodImpl getMediaPeriodForEvent(MediaLoadData var1) {
         if (var1 != null && var1.mediaStartTimeMs != -9223372036854775807L) {
            for (int var2 = 0; var2 < this.mediaPeriods.size(); var2++) {
               ServerSideAdInsertionMediaSource.MediaPeriodImpl var7 = this.mediaPeriods.get(var2);
               long var3 = ServerSideAdInsertionUtil.getMediaPeriodPositionUs(Util.msToUs(var1.mediaStartTimeMs), var7.mediaPeriodId, this.adPlaybackState);
               long var5 = ServerSideAdInsertionMediaSource.getMediaPeriodEndPositionUs(var7, this.adPlaybackState);
               if (var3 >= 0L && var3 < var5) {
                  return var7;
               }
            }
         }

         return null;
      }

      public long getNextLoadPositionUs(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1) {
         return this.getMediaPeriodPositionUsWithEndOfSourceHandling(var1, this.actualMediaPeriod.getNextLoadPositionUs());
      }

      public List<StreamKey> getStreamKeys(List<ExoTrackSelection> var1) {
         return this.actualMediaPeriod.getStreamKeys(var1);
      }

      public TrackGroupArray getTrackGroups() {
         return this.actualMediaPeriod.getTrackGroups();
      }

      public boolean isLoading(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1) {
         boolean var2;
         if (var1.equals(this.loadingPeriod) && this.actualMediaPeriod.isLoading()) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public boolean isReady(int var1) {
         return ((SampleStream)Util.castNonNull(this.sampleStreams[var1])).isReady();
      }

      public boolean isUnused() {
         return this.mediaPeriods.isEmpty();
      }

      public void maybeThrowError(int var1) throws IOException {
         ((SampleStream)Util.castNonNull(this.sampleStreams[var1])).maybeThrowError();
      }

      public void maybeThrowPrepareError() throws IOException {
         this.actualMediaPeriod.maybeThrowPrepareError();
      }

      public void onContinueLoadingRequested(MediaPeriod var1) {
         ServerSideAdInsertionMediaSource.MediaPeriodImpl var2 = this.loadingPeriod;
         if (var2 != null) {
            ((MediaPeriod.Callback)Assertions.checkNotNull(var2.callback)).onContinueLoadingRequested(this.loadingPeriod);
         }
      }

      public void onDownstreamFormatChanged(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1, MediaLoadData var2) {
         int var3 = this.findMatchingStreamIndex(var2);
         if (var3 != -1) {
            this.lastDownstreamFormatChangeData[var3] = var2;
            var1.hasNotifiedDownstreamFormatChange[var3] = true;
         }
      }

      public void onLoadFinished(LoadEventInfo var1) {
         this.activeLoads.remove(var1.loadTaskId);
      }

      public void onLoadStarted(LoadEventInfo var1, MediaLoadData var2) {
         this.activeLoads.put(var1.loadTaskId, Pair.create(var1, var2));
      }

      @Override
      public void onPrepared(MediaPeriod var1) {
         this.isPrepared = true;

         for (int var2 = 0; var2 < this.mediaPeriods.size(); var2++) {
            ServerSideAdInsertionMediaSource.MediaPeriodImpl var3 = this.mediaPeriods.get(var2);
            if (var3.callback != null) {
               var3.callback.onPrepared(var3);
            }
         }
      }

      public void prepare(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1, long var2) {
         var1.lastStartPositionUs = var2;
         if (this.hasStartedPreparing) {
            if (this.isPrepared) {
               ((MediaPeriod.Callback)Assertions.checkNotNull(var1.callback)).onPrepared(var1);
            }
         } else {
            this.hasStartedPreparing = true;
            var2 = ServerSideAdInsertionUtil.getStreamPositionUs(var2, var1.mediaPeriodId, this.adPlaybackState);
            this.actualMediaPeriod.prepare(this, var2);
         }
      }

      public int readData(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1, int var2, FormatHolder var3, DecoderInputBuffer var4, int var5) {
         int var6 = ((SampleStream)Util.castNonNull(this.sampleStreams[var2])).readData(var3, var4, var5 | 1 | 4);
         long var7 = this.getMediaPeriodPositionUsWithEndOfSourceHandling(var1, var4.timeUs);
         if ((var6 != -4 || var7 != Long.MIN_VALUE) && (var6 != -3 || this.getBufferedPositionUs(var1) != Long.MIN_VALUE || var4.waitingForKeys)) {
            if (var6 == -4) {
               this.maybeNotifyDownstreamFormatChanged(var1, var2);
               ((SampleStream)Util.castNonNull(this.sampleStreams[var2])).readData(var3, var4, var5);
               var4.timeUs = var7;
            }

            return var6;
         } else {
            this.maybeNotifyDownstreamFormatChanged(var1, var2);
            var4.clear();
            var4.addFlag(4);
            return -4;
         }
      }

      public long readDiscontinuity(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1) {
         boolean var6 = var1.equals(this.mediaPeriods.get(0));
         long var2 = -9223372036854775807L;
         if (!var6) {
            return -9223372036854775807L;
         } else {
            long var4 = this.actualMediaPeriod.readDiscontinuity();
            if (var4 != -9223372036854775807L) {
               var2 = ServerSideAdInsertionUtil.getMediaPeriodPositionUs(var4, var1.mediaPeriodId, this.adPlaybackState);
            }

            return var2;
         }
      }

      public void reevaluateBuffer(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1, long var2) {
         this.actualMediaPeriod.reevaluateBuffer(this.getStreamPositionUsWithNotYetStartedHandling(var1, var2));
      }

      public void release(MediaSource var1) {
         var1.releasePeriod(this.actualMediaPeriod);
      }

      public void remove(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1) {
         if (var1.equals(this.loadingPeriod)) {
            this.loadingPeriod = null;
            this.activeLoads.clear();
         }

         this.mediaPeriods.remove(var1);
      }

      public long seekToUs(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1, long var2) {
         var2 = ServerSideAdInsertionUtil.getStreamPositionUs(var2, var1.mediaPeriodId, this.adPlaybackState);
         return ServerSideAdInsertionUtil.getMediaPeriodPositionUs(this.actualMediaPeriod.seekToUs(var2), var1.mediaPeriodId, this.adPlaybackState);
      }

      public long selectTracks(
         ServerSideAdInsertionMediaSource.MediaPeriodImpl var1, ExoTrackSelection[] var2, boolean[] var3, SampleStream[] var4, boolean[] var5, long var6
      ) {
         var1.lastStartPositionUs = var6;
         List var11 = this.mediaPeriods;
         int var8 = 0;
         if (!var1.equals(var11.get(0))) {
            for (int var14 = 0; var14 < var2.length; var14++) {
               ExoTrackSelection var17 = var2[var14];
               boolean var10 = true;
               if (var17 != null) {
                  boolean var9 = var10;
                  if (var3[var14]) {
                     if (var4[var14] == null) {
                        var9 = var10;
                     } else {
                        var9 = false;
                     }
                  }

                  var5[var14] = var9;
                  if (var5[var14]) {
                     if (Util.areEqual(this.trackSelections[var14], var2[var14])) {
                        var11 = new ServerSideAdInsertionMediaSource.SampleStreamImpl(var1, var14);
                     } else {
                        var11 = new EmptySampleStream();
                     }

                     var4[var14] = var11;
                  }
               } else {
                  var4[var14] = null;
                  var5[var14] = true;
               }
            }

            return var6;
         } else {
            this.trackSelections = Arrays.copyOf(var2, var2.length);
            var6 = ServerSideAdInsertionUtil.getStreamPositionUs(var6, var1.mediaPeriodId, this.adPlaybackState);
            SampleStream[] var15 = this.sampleStreams;
            SampleStream[] var16;
            if (var15.length == 0) {
               var16 = new SampleStream[var2.length];
            } else {
               var16 = Arrays.copyOf(var15, var15.length);
            }

            var6 = this.actualMediaPeriod.selectTracks(var2, var3, var16, var5, var6);
            this.sampleStreams = Arrays.copyOf(var16, var16.length);

            for (this.lastDownstreamFormatChangeData = Arrays.copyOf(this.lastDownstreamFormatChangeData, var16.length); var8 < var16.length; var8++) {
               if (var16[var8] == null) {
                  var4[var8] = null;
                  this.lastDownstreamFormatChangeData[var8] = null;
               } else if (var4[var8] == null || var5[var8]) {
                  var4[var8] = new ServerSideAdInsertionMediaSource.SampleStreamImpl(var1, var8);
                  this.lastDownstreamFormatChangeData[var8] = null;
               }
            }

            return ServerSideAdInsertionUtil.getMediaPeriodPositionUs(var6, var1.mediaPeriodId, this.adPlaybackState);
         }
      }

      public int skipData(ServerSideAdInsertionMediaSource.MediaPeriodImpl var1, int var2, long var3) {
         var3 = ServerSideAdInsertionUtil.getStreamPositionUs(var3, var1.mediaPeriodId, this.adPlaybackState);
         return ((SampleStream)Util.castNonNull(this.sampleStreams[var2])).skipData(var3);
      }

      public void updateAdPlaybackState(AdPlaybackState var1) {
         this.adPlaybackState = var1;
      }
   }
}
