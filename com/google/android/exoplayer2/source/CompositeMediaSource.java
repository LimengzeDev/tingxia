package com.google.android.exoplayer2.source;

import android.os.Handler;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

public abstract class CompositeMediaSource<T> extends BaseMediaSource {
   private final HashMap<T, CompositeMediaSource.MediaSourceAndListener<T>> childSources = new HashMap<>();
   private Handler eventHandler;
   private TransferListener mediaTransferListener;

   protected CompositeMediaSource() {
   }

   protected final void disableChildSource(T var1) {
      var1 = (CompositeMediaSource.MediaSourceAndListener)Assertions.checkNotNull(this.childSources.get(var1));
      var1.mediaSource.disable(var1.caller);
   }

   @Override
   protected void disableInternal() {
      for (CompositeMediaSource.MediaSourceAndListener var2 : this.childSources.values()) {
         var2.mediaSource.disable(var2.caller);
      }
   }

   protected final void enableChildSource(T var1) {
      var1 = (CompositeMediaSource.MediaSourceAndListener)Assertions.checkNotNull(this.childSources.get(var1));
      var1.mediaSource.enable(var1.caller);
   }

   @Override
   protected void enableInternal() {
      for (CompositeMediaSource.MediaSourceAndListener var1 : this.childSources.values()) {
         var1.mediaSource.enable(var1.caller);
      }
   }

   protected MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(T var1, MediaSource.MediaPeriodId var2) {
      return var2;
   }

   protected long getMediaTimeForChildMediaTime(T var1, long var2) {
      return var2;
   }

   protected int getWindowIndexForChildWindowIndex(T var1, int var2) {
      return var2;
   }

   @Override
   public void maybeThrowSourceInfoRefreshError() throws IOException {
      Iterator var1 = this.childSources.values().iterator();

      while (var1.hasNext()) {
         ((CompositeMediaSource.MediaSourceAndListener)var1.next()).mediaSource.maybeThrowSourceInfoRefreshError();
      }
   }

   protected abstract void onChildSourceInfoRefreshed(T var1, MediaSource var2, Timeline var3);

   protected final void prepareChildSource(T var1, MediaSource var2) {
      Assertions.checkArgument(this.childSources.containsKey(var1) ^ true);
      CompositeMediaSource$$ExternalSyntheticLambda0 var3 = new CompositeMediaSource$$ExternalSyntheticLambda0(this, var1);
      CompositeMediaSource.ForwardingEventListener var4 = new CompositeMediaSource.ForwardingEventListener(this, var1);
      this.childSources.put((T)var1, new CompositeMediaSource.MediaSourceAndListener<>(var2, var3, var4));
      var2.addEventListener((Handler)Assertions.checkNotNull(this.eventHandler), var4);
      var2.addDrmEventListener((Handler)Assertions.checkNotNull(this.eventHandler), var4);
      var2.prepareSource(var3, this.mediaTransferListener, this.getPlayerId());
      if (!this.isEnabled()) {
         var2.disable(var3);
      }
   }

   @Override
   protected void prepareSourceInternal(TransferListener var1) {
      this.mediaTransferListener = var1;
      this.eventHandler = Util.createHandlerForCurrentLooper();
   }

   protected final void releaseChildSource(T var1) {
      var1 = (CompositeMediaSource.MediaSourceAndListener)Assertions.checkNotNull(this.childSources.remove(var1));
      var1.mediaSource.releaseSource(var1.caller);
      var1.mediaSource.removeEventListener(var1.eventListener);
      var1.mediaSource.removeDrmEventListener(var1.eventListener);
   }

   @Override
   protected void releaseSourceInternal() {
      for (CompositeMediaSource.MediaSourceAndListener var1 : this.childSources.values()) {
         var1.mediaSource.releaseSource(var1.caller);
         var1.mediaSource.removeEventListener(var1.eventListener);
         var1.mediaSource.removeDrmEventListener(var1.eventListener);
      }

      this.childSources.clear();
   }

   private final class ForwardingEventListener implements MediaSourceEventListener, DrmSessionEventListener {
      private DrmSessionEventListener.EventDispatcher drmEventDispatcher;
      private final T id;
      private MediaSourceEventListener.EventDispatcher mediaSourceEventDispatcher;
      final CompositeMediaSource this$0;

      public ForwardingEventListener(T var1, Object var2) {
         this.this$0 = var1;
         this.mediaSourceEventDispatcher = var1.createEventDispatcher(null);
         this.drmEventDispatcher = var1.createDrmEventDispatcher(null);
         this.id = (T)var2;
      }

      private boolean maybeUpdateEventDispatcher(int var1, MediaSource.MediaPeriodId var2) {
         if (var2 != null) {
            MediaSource.MediaPeriodId var3 = this.this$0.getMediaPeriodIdForChildMediaPeriodId(this.id, var2);
            var2 = var3;
            if (var3 == null) {
               return false;
            }
         } else {
            var2 = null;
         }

         var1 = this.this$0.getWindowIndexForChildWindowIndex(this.id, var1);
         if (this.mediaSourceEventDispatcher.windowIndex != var1 || !Util.areEqual(this.mediaSourceEventDispatcher.mediaPeriodId, var2)) {
            this.mediaSourceEventDispatcher = this.this$0.createEventDispatcher(var1, var2, 0L);
         }

         if (this.drmEventDispatcher.windowIndex != var1 || !Util.areEqual(this.drmEventDispatcher.mediaPeriodId, var2)) {
            this.drmEventDispatcher = this.this$0.createDrmEventDispatcher(var1, var2);
         }

         return true;
      }

      private MediaLoadData maybeUpdateMediaLoadData(MediaLoadData var1) {
         long var4 = this.this$0.getMediaTimeForChildMediaTime(this.id, var1.mediaStartTimeMs);
         long var2 = this.this$0.getMediaTimeForChildMediaTime(this.id, var1.mediaEndTimeMs);
         return var4 == var1.mediaStartTimeMs && var2 == var1.mediaEndTimeMs
            ? var1
            : new MediaLoadData(var1.dataType, var1.trackType, var1.trackFormat, var1.trackSelectionReason, var1.trackSelectionData, var4, var2);
      }

      @Override
      public void onDownstreamFormatChanged(int var1, MediaSource.MediaPeriodId var2, MediaLoadData var3) {
         if (this.maybeUpdateEventDispatcher(var1, var2)) {
            this.mediaSourceEventDispatcher.downstreamFormatChanged(this.maybeUpdateMediaLoadData(var3));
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
            this.mediaSourceEventDispatcher.loadCanceled(var3, this.maybeUpdateMediaLoadData(var4));
         }
      }

      @Override
      public void onLoadCompleted(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4) {
         if (this.maybeUpdateEventDispatcher(var1, var2)) {
            this.mediaSourceEventDispatcher.loadCompleted(var3, this.maybeUpdateMediaLoadData(var4));
         }
      }

      @Override
      public void onLoadError(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4, IOException var5, boolean var6) {
         if (this.maybeUpdateEventDispatcher(var1, var2)) {
            this.mediaSourceEventDispatcher.loadError(var3, this.maybeUpdateMediaLoadData(var4), var5, var6);
         }
      }

      @Override
      public void onLoadStarted(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4) {
         if (this.maybeUpdateEventDispatcher(var1, var2)) {
            this.mediaSourceEventDispatcher.loadStarted(var3, this.maybeUpdateMediaLoadData(var4));
         }
      }

      @Override
      public void onUpstreamDiscarded(int var1, MediaSource.MediaPeriodId var2, MediaLoadData var3) {
         if (this.maybeUpdateEventDispatcher(var1, var2)) {
            this.mediaSourceEventDispatcher.upstreamDiscarded(this.maybeUpdateMediaLoadData(var3));
         }
      }
   }

   private static final class MediaSourceAndListener<T> {
      public final MediaSource.MediaSourceCaller caller;
      public final CompositeMediaSource<T>.ForwardingEventListener eventListener;
      public final MediaSource mediaSource;

      public MediaSourceAndListener(MediaSource var1, MediaSource.MediaSourceCaller var2, CompositeMediaSource<T>.ForwardingEventListener var3) {
         this.mediaSource = var1;
         this.caller = var2;
         this.eventListener = var3;
      }
   }
}
