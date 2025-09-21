package com.google.android.exoplayer2;

import android.os.Handler;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MaskingMediaPeriod;
import com.google.android.exoplayer2.source.MaskingMediaSource;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class MediaSourceList {
   private static final String TAG = "MediaSourceList";
   private final HashMap<MediaSourceList.MediaSourceHolder, MediaSourceList.MediaSourceAndListener> childSources;
   private final DrmSessionEventListener.EventDispatcher drmEventDispatcher;
   private final Set<MediaSourceList.MediaSourceHolder> enabledMediaSourceHolders;
   private boolean isPrepared;
   private final IdentityHashMap<MediaPeriod, MediaSourceList.MediaSourceHolder> mediaSourceByMediaPeriod;
   private final Map<Object, MediaSourceList.MediaSourceHolder> mediaSourceByUid;
   private final MediaSourceEventListener.EventDispatcher mediaSourceEventDispatcher;
   private final List<MediaSourceList.MediaSourceHolder> mediaSourceHolders;
   private final MediaSourceList.MediaSourceListInfoRefreshListener mediaSourceListInfoListener;
   private TransferListener mediaTransferListener;
   private final PlayerId playerId;
   private ShuffleOrder shuffleOrder;

   public MediaSourceList(MediaSourceList.MediaSourceListInfoRefreshListener var1, AnalyticsCollector var2, Handler var3, PlayerId var4) {
      this.playerId = var4;
      this.mediaSourceListInfoListener = var1;
      this.shuffleOrder = new ShuffleOrder.DefaultShuffleOrder(0);
      this.mediaSourceByMediaPeriod = new IdentityHashMap<>();
      this.mediaSourceByUid = new HashMap<>();
      this.mediaSourceHolders = new ArrayList<>();
      MediaSourceEventListener.EventDispatcher var5 = new MediaSourceEventListener.EventDispatcher();
      this.mediaSourceEventDispatcher = var5;
      DrmSessionEventListener.EventDispatcher var6 = new DrmSessionEventListener.EventDispatcher();
      this.drmEventDispatcher = var6;
      this.childSources = new HashMap<>();
      this.enabledMediaSourceHolders = new HashSet<>();
      var5.addEventListener(var3, var2);
      var6.addEventListener(var3, var2);
   }

   private void correctOffsets(int var1, int var2) {
      while (var1 < this.mediaSourceHolders.size()) {
         MediaSourceList.MediaSourceHolder var3 = this.mediaSourceHolders.get(var1);
         var3.firstWindowIndexInChild += var2;
         var1++;
      }
   }

   private void disableChildSource(MediaSourceList.MediaSourceHolder var1) {
      MediaSourceList.MediaSourceAndListener var2 = this.childSources.get(var1);
      if (var2 != null) {
         var2.mediaSource.disable(var2.caller);
      }
   }

   private void disableUnusedMediaSources() {
      Iterator var1 = this.enabledMediaSourceHolders.iterator();

      while (var1.hasNext()) {
         MediaSourceList.MediaSourceHolder var2 = (MediaSourceList.MediaSourceHolder)var1.next();
         if (var2.activeMediaPeriodIds.isEmpty()) {
            this.disableChildSource(var2);
            var1.remove();
         }
      }
   }

   private void enableMediaSource(MediaSourceList.MediaSourceHolder var1) {
      this.enabledMediaSourceHolders.add(var1);
      MediaSourceList.MediaSourceAndListener var2 = this.childSources.get(var1);
      if (var2 != null) {
         var2.mediaSource.enable(var2.caller);
      }
   }

   private static Object getChildPeriodUid(Object var0) {
      return PlaylistTimeline.getChildPeriodUidFromConcatenatedUid(var0);
   }

   private static MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(MediaSourceList.MediaSourceHolder var0, MediaSource.MediaPeriodId var1) {
      for (int var2 = 0; var2 < var0.activeMediaPeriodIds.size(); var2++) {
         if (var0.activeMediaPeriodIds.get(var2).windowSequenceNumber == var1.windowSequenceNumber) {
            return var1.copyWithPeriodUid(getPeriodUid(var0, var1.periodUid));
         }
      }

      return null;
   }

   private static Object getMediaSourceHolderUid(Object var0) {
      return PlaylistTimeline.getChildTimelineUidFromConcatenatedUid(var0);
   }

   private static Object getPeriodUid(MediaSourceList.MediaSourceHolder var0, Object var1) {
      return PlaylistTimeline.getConcatenatedUid(var0.uid, var1);
   }

   private static int getWindowIndexForChildWindowIndex(MediaSourceList.MediaSourceHolder var0, int var1) {
      return var1 + var0.firstWindowIndexInChild;
   }

   private void maybeReleaseChildSource(MediaSourceList.MediaSourceHolder var1) {
      if (var1.isRemoved && var1.activeMediaPeriodIds.isEmpty()) {
         MediaSourceList.MediaSourceAndListener var2 = (MediaSourceList.MediaSourceAndListener)Assertions.checkNotNull(this.childSources.remove(var1));
         var2.mediaSource.releaseSource(var2.caller);
         var2.mediaSource.removeEventListener(var2.eventListener);
         var2.mediaSource.removeDrmEventListener(var2.eventListener);
         this.enabledMediaSourceHolders.remove(var1);
      }
   }

   private void prepareChildSource(MediaSourceList.MediaSourceHolder var1) {
      MaskingMediaSource var4 = var1.mediaSource;
      MediaSourceList$$ExternalSyntheticLambda0 var2 = new MediaSourceList$$ExternalSyntheticLambda0(this);
      MediaSourceList.ForwardingEventListener var3 = new MediaSourceList.ForwardingEventListener(this, var1);
      this.childSources.put(var1, new MediaSourceList.MediaSourceAndListener(var4, var2, var3));
      var4.addEventListener(Util.createHandlerForCurrentOrMainLooper(), var3);
      var4.addDrmEventListener(Util.createHandlerForCurrentOrMainLooper(), var3);
      var4.prepareSource(var2, this.mediaTransferListener, this.playerId);
   }

   private void removeMediaSourcesInternal(int var1, int var2) {
      var2--;

      for (; var2 >= var1; var2--) {
         MediaSourceList.MediaSourceHolder var3 = this.mediaSourceHolders.remove(var2);
         this.mediaSourceByUid.remove(var3.uid);
         this.correctOffsets(var2, -var3.mediaSource.getTimeline().getWindowCount());
         var3.isRemoved = true;
         if (this.isPrepared) {
            this.maybeReleaseChildSource(var3);
         }
      }
   }

   public Timeline addMediaSources(int var1, List<MediaSourceList.MediaSourceHolder> var2, ShuffleOrder var3) {
      if (!var2.isEmpty()) {
         this.shuffleOrder = var3;

         for (int var4 = var1; var4 < var2.size() + var1; var4++) {
            MediaSourceList.MediaSourceHolder var7 = (MediaSourceList.MediaSourceHolder)var2.get(var4 - var1);
            if (var4 > 0) {
               MediaSourceList.MediaSourceHolder var6 = this.mediaSourceHolders.get(var4 - 1);
               Timeline var5 = var6.mediaSource.getTimeline();
               var7.reset(var6.firstWindowIndexInChild + var5.getWindowCount());
            } else {
               var7.reset(0);
            }

            this.correctOffsets(var4, var7.mediaSource.getTimeline().getWindowCount());
            this.mediaSourceHolders.add(var4, var7);
            this.mediaSourceByUid.put(var7.uid, var7);
            if (this.isPrepared) {
               this.prepareChildSource(var7);
               if (this.mediaSourceByMediaPeriod.isEmpty()) {
                  this.enabledMediaSourceHolders.add(var7);
               } else {
                  this.disableChildSource(var7);
               }
            }
         }
      }

      return this.createTimeline();
   }

   public Timeline clear(ShuffleOrder var1) {
      if (var1 == null) {
         var1 = this.shuffleOrder.cloneAndClear();
      }

      this.shuffleOrder = var1;
      this.removeMediaSourcesInternal(0, this.getSize());
      return this.createTimeline();
   }

   public MediaPeriod createPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3) {
      Object var5 = getMediaSourceHolderUid(var1.periodUid);
      var1 = var1.copyWithPeriodUid(getChildPeriodUid(var1.periodUid));
      var5 = (MediaSourceList.MediaSourceHolder)Assertions.checkNotNull(this.mediaSourceByUid.get(var5));
      this.enableMediaSource((MediaSourceList.MediaSourceHolder)var5);
      ((MediaSourceList.MediaSourceHolder)var5).activeMediaPeriodIds.add(var1);
      MaskingMediaPeriod var7 = ((MediaSourceList.MediaSourceHolder)var5).mediaSource.createPeriod(var1, var2, var3);
      this.mediaSourceByMediaPeriod.put(var7, (MediaSourceList.MediaSourceHolder)var5);
      this.disableUnusedMediaSources();
      return var7;
   }

   public Timeline createTimeline() {
      if (this.mediaSourceHolders.isEmpty()) {
         return Timeline.EMPTY;
      } else {
         int var2 = 0;

         for (int var1 = 0; var2 < this.mediaSourceHolders.size(); var2++) {
            MediaSourceList.MediaSourceHolder var3 = this.mediaSourceHolders.get(var2);
            var3.firstWindowIndexInChild = var1;
            var1 += var3.mediaSource.getTimeline().getWindowCount();
         }

         return new PlaylistTimeline(this.mediaSourceHolders, this.shuffleOrder);
      }
   }

   public int getSize() {
      return this.mediaSourceHolders.size();
   }

   public boolean isPrepared() {
      return this.isPrepared;
   }

   public Timeline moveMediaSource(int var1, int var2, ShuffleOrder var3) {
      return this.moveMediaSourceRange(var1, var1 + 1, var2, var3);
   }

   public Timeline moveMediaSourceRange(int var1, int var2, int var3, ShuffleOrder var4) {
      boolean var8;
      if (var1 >= 0 && var1 <= var2 && var2 <= this.getSize() && var3 >= 0) {
         var8 = true;
      } else {
         var8 = false;
      }

      Assertions.checkArgument(var8);
      this.shuffleOrder = var4;
      if (var1 != var2 && var1 != var3) {
         int var6 = Math.min(var1, var3);
         int var7 = Math.max(var2 - var1 + var3 - 1, var2 - 1);
         int var5 = this.mediaSourceHolders.get(var6).firstWindowIndexInChild;
         Util.moveItems(this.mediaSourceHolders, var1, var2, var3);
         var1 = var6;

         for (int var10 = var5; var1 <= var7; var1++) {
            MediaSourceList.MediaSourceHolder var11 = this.mediaSourceHolders.get(var1);
            var11.firstWindowIndexInChild = var10;
            var10 += var11.mediaSource.getTimeline().getWindowCount();
         }

         return this.createTimeline();
      } else {
         return this.createTimeline();
      }
   }

   public void prepare(TransferListener var1) {
      Assertions.checkState(this.isPrepared ^ true);
      this.mediaTransferListener = var1;

      for (int var2 = 0; var2 < this.mediaSourceHolders.size(); var2++) {
         MediaSourceList.MediaSourceHolder var3 = this.mediaSourceHolders.get(var2);
         this.prepareChildSource(var3);
         this.enabledMediaSourceHolders.add(var3);
      }

      this.isPrepared = true;
   }

   public void release() {
      for (MediaSourceList.MediaSourceAndListener var3 : this.childSources.values()) {
         try {
            var3.mediaSource.releaseSource(var3.caller);
         } catch (RuntimeException var4) {
            Log.e("MediaSourceList", "Failed to release child source.", var4);
         }

         var3.mediaSource.removeEventListener(var3.eventListener);
         var3.mediaSource.removeDrmEventListener(var3.eventListener);
      }

      this.childSources.clear();
      this.enabledMediaSourceHolders.clear();
      this.isPrepared = false;
   }

   public void releasePeriod(MediaPeriod var1) {
      MediaSourceList.MediaSourceHolder var2 = (MediaSourceList.MediaSourceHolder)Assertions.checkNotNull(this.mediaSourceByMediaPeriod.remove(var1));
      var2.mediaSource.releasePeriod(var1);
      var2.activeMediaPeriodIds.remove(((MaskingMediaPeriod)var1).id);
      if (!this.mediaSourceByMediaPeriod.isEmpty()) {
         this.disableUnusedMediaSources();
      }

      this.maybeReleaseChildSource(var2);
   }

   public Timeline removeMediaSourceRange(int var1, int var2, ShuffleOrder var3) {
      boolean var4;
      if (var1 >= 0 && var1 <= var2 && var2 <= this.getSize()) {
         var4 = true;
      } else {
         var4 = false;
      }

      Assertions.checkArgument(var4);
      this.shuffleOrder = var3;
      this.removeMediaSourcesInternal(var1, var2);
      return this.createTimeline();
   }

   public Timeline setMediaSources(List<MediaSourceList.MediaSourceHolder> var1, ShuffleOrder var2) {
      this.removeMediaSourcesInternal(0, this.mediaSourceHolders.size());
      return this.addMediaSources(this.mediaSourceHolders.size(), var1, var2);
   }

   public Timeline setShuffleOrder(ShuffleOrder var1) {
      int var2 = this.getSize();
      ShuffleOrder var3 = var1;
      if (var1.getLength() != var2) {
         var3 = var1.cloneAndClear().cloneAndInsert(0, var2);
      }

      this.shuffleOrder = var3;
      return this.createTimeline();
   }

   private final class ForwardingEventListener implements MediaSourceEventListener, DrmSessionEventListener {
      private DrmSessionEventListener.EventDispatcher drmEventDispatcher;
      private final MediaSourceList.MediaSourceHolder id;
      private MediaSourceEventListener.EventDispatcher mediaSourceEventDispatcher;
      final MediaSourceList this$0;

      public ForwardingEventListener(MediaSourceList var1, MediaSourceList.MediaSourceHolder var2) {
         this.this$0 = var1;
         this.mediaSourceEventDispatcher = var1.mediaSourceEventDispatcher;
         this.drmEventDispatcher = var1.drmEventDispatcher;
         this.id = var2;
      }

      private boolean maybeUpdateEventDispatcher(int var1, MediaSource.MediaPeriodId var2) {
         if (var2 != null) {
            MediaSource.MediaPeriodId var3 = MediaSourceList.getMediaPeriodIdForChildMediaPeriodId(this.id, var2);
            var2 = var3;
            if (var3 == null) {
               return false;
            }
         } else {
            var2 = null;
         }

         var1 = MediaSourceList.getWindowIndexForChildWindowIndex(this.id, var1);
         if (this.mediaSourceEventDispatcher.windowIndex != var1 || !Util.areEqual(this.mediaSourceEventDispatcher.mediaPeriodId, var2)) {
            this.mediaSourceEventDispatcher = this.this$0.mediaSourceEventDispatcher.withParameters(var1, var2, 0L);
         }

         if (this.drmEventDispatcher.windowIndex != var1 || !Util.areEqual(this.drmEventDispatcher.mediaPeriodId, var2)) {
            this.drmEventDispatcher = this.this$0.drmEventDispatcher.withParameters(var1, var2);
         }

         return true;
      }

      @Override
      public void onDownstreamFormatChanged(int var1, MediaSource.MediaPeriodId var2, MediaLoadData var3) {
         if (this.maybeUpdateEventDispatcher(var1, var2)) {
            this.mediaSourceEventDispatcher.downstreamFormatChanged(var3);
         }
      }

      @Override
      public void onDrmKeysLoaded(int var1, MediaSource.MediaPeriodId var2) {
         if (this.maybeUpdateEventDispatcher(var1, var2)) {
            this.drmEventDispatcher.drmKeysLoaded();
         }
      }

      @Override
      public void onDrmKeysRemoved(int var1, MediaSource.MediaPeriodId var2) {
         if (this.maybeUpdateEventDispatcher(var1, var2)) {
            this.drmEventDispatcher.drmKeysRemoved();
         }
      }

      @Override
      public void onDrmKeysRestored(int var1, MediaSource.MediaPeriodId var2) {
         if (this.maybeUpdateEventDispatcher(var1, var2)) {
            this.drmEventDispatcher.drmKeysRestored();
         }
      }

      @Override
      public void onDrmSessionAcquired(int var1, MediaSource.MediaPeriodId var2, int var3) {
         if (this.maybeUpdateEventDispatcher(var1, var2)) {
            this.drmEventDispatcher.drmSessionAcquired(var3);
         }
      }

      @Override
      public void onDrmSessionManagerError(int var1, MediaSource.MediaPeriodId var2, Exception var3) {
         if (this.maybeUpdateEventDispatcher(var1, var2)) {
            this.drmEventDispatcher.drmSessionManagerError(var3);
         }
      }

      @Override
      public void onDrmSessionReleased(int var1, MediaSource.MediaPeriodId var2) {
         if (this.maybeUpdateEventDispatcher(var1, var2)) {
            this.drmEventDispatcher.drmSessionReleased();
         }
      }

      @Override
      public void onLoadCanceled(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4) {
         if (this.maybeUpdateEventDispatcher(var1, var2)) {
            this.mediaSourceEventDispatcher.loadCanceled(var3, var4);
         }
      }

      @Override
      public void onLoadCompleted(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4) {
         if (this.maybeUpdateEventDispatcher(var1, var2)) {
            this.mediaSourceEventDispatcher.loadCompleted(var3, var4);
         }
      }

      @Override
      public void onLoadError(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4, IOException var5, boolean var6) {
         if (this.maybeUpdateEventDispatcher(var1, var2)) {
            this.mediaSourceEventDispatcher.loadError(var3, var4, var5, var6);
         }
      }

      @Override
      public void onLoadStarted(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4) {
         if (this.maybeUpdateEventDispatcher(var1, var2)) {
            this.mediaSourceEventDispatcher.loadStarted(var3, var4);
         }
      }

      @Override
      public void onUpstreamDiscarded(int var1, MediaSource.MediaPeriodId var2, MediaLoadData var3) {
         if (this.maybeUpdateEventDispatcher(var1, var2)) {
            this.mediaSourceEventDispatcher.upstreamDiscarded(var3);
         }
      }
   }

   private static final class MediaSourceAndListener {
      public final MediaSource.MediaSourceCaller caller;
      public final MediaSourceList.ForwardingEventListener eventListener;
      public final MediaSource mediaSource;

      public MediaSourceAndListener(MediaSource var1, MediaSource.MediaSourceCaller var2, MediaSourceList.ForwardingEventListener var3) {
         this.mediaSource = var1;
         this.caller = var2;
         this.eventListener = var3;
      }
   }

   static final class MediaSourceHolder implements MediaSourceInfoHolder {
      public final List<MediaSource.MediaPeriodId> activeMediaPeriodIds;
      public int firstWindowIndexInChild;
      public boolean isRemoved;
      public final MaskingMediaSource mediaSource;
      public final Object uid;

      public MediaSourceHolder(MediaSource var1, boolean var2) {
         this.mediaSource = new MaskingMediaSource(var1, var2);
         this.activeMediaPeriodIds = new ArrayList<>();
         this.uid = new Object();
      }

      @Override
      public Timeline getTimeline() {
         return this.mediaSource.getTimeline();
      }

      @Override
      public Object getUid() {
         return this.uid;
      }

      public void reset(int var1) {
         this.firstWindowIndexInChild = var1;
         this.isRemoved = false;
         this.activeMediaPeriodIds.clear();
      }
   }

   public interface MediaSourceListInfoRefreshListener {
      void onPlaylistUpdateRequested();
   }
}
