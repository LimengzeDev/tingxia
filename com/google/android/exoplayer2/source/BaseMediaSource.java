package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public abstract class BaseMediaSource implements MediaSource {
   private final DrmSessionEventListener.EventDispatcher drmEventDispatcher;
   private final HashSet<MediaSource.MediaSourceCaller> enabledMediaSourceCallers;
   private final MediaSourceEventListener.EventDispatcher eventDispatcher;
   private Looper looper;
   private final ArrayList<MediaSource.MediaSourceCaller> mediaSourceCallers = new ArrayList<>(1);
   private PlayerId playerId;
   private Timeline timeline;

   public BaseMediaSource() {
      this.enabledMediaSourceCallers = new HashSet<>(1);
      this.eventDispatcher = new MediaSourceEventListener.EventDispatcher();
      this.drmEventDispatcher = new DrmSessionEventListener.EventDispatcher();
   }

   @Override
   public final void addDrmEventListener(Handler var1, DrmSessionEventListener var2) {
      Assertions.checkNotNull(var1);
      Assertions.checkNotNull(var2);
      this.drmEventDispatcher.addEventListener(var1, var2);
   }

   @Override
   public final void addEventListener(Handler var1, MediaSourceEventListener var2) {
      Assertions.checkNotNull(var1);
      Assertions.checkNotNull(var2);
      this.eventDispatcher.addEventListener(var1, var2);
   }

   protected final DrmSessionEventListener.EventDispatcher createDrmEventDispatcher(int var1, MediaSource.MediaPeriodId var2) {
      return this.drmEventDispatcher.withParameters(var1, var2);
   }

   protected final DrmSessionEventListener.EventDispatcher createDrmEventDispatcher(MediaSource.MediaPeriodId var1) {
      return this.drmEventDispatcher.withParameters(0, var1);
   }

   protected final MediaSourceEventListener.EventDispatcher createEventDispatcher(int var1, MediaSource.MediaPeriodId var2, long var3) {
      return this.eventDispatcher.withParameters(var1, var2, var3);
   }

   protected final MediaSourceEventListener.EventDispatcher createEventDispatcher(MediaSource.MediaPeriodId var1) {
      return this.eventDispatcher.withParameters(0, var1, 0L);
   }

   protected final MediaSourceEventListener.EventDispatcher createEventDispatcher(MediaSource.MediaPeriodId var1, long var2) {
      Assertions.checkNotNull(var1);
      return this.eventDispatcher.withParameters(0, var1, var2);
   }

   @Override
   public final void disable(MediaSource.MediaSourceCaller var1) {
      boolean var2 = this.enabledMediaSourceCallers.isEmpty();
      this.enabledMediaSourceCallers.remove(var1);
      if (var2 ^ true && this.enabledMediaSourceCallers.isEmpty()) {
         this.disableInternal();
      }
   }

   protected void disableInternal() {
   }

   @Override
   public final void enable(MediaSource.MediaSourceCaller var1) {
      Assertions.checkNotNull(this.looper);
      boolean var2 = this.enabledMediaSourceCallers.isEmpty();
      this.enabledMediaSourceCallers.add(var1);
      if (var2) {
         this.enableInternal();
      }
   }

   protected void enableInternal() {
   }

   protected final PlayerId getPlayerId() {
      return (PlayerId)Assertions.checkStateNotNull(this.playerId);
   }

   protected final boolean isEnabled() {
      return this.enabledMediaSourceCallers.isEmpty() ^ true;
   }

   @Override
   public final void prepareSource(MediaSource.MediaSourceCaller var1, TransferListener var2, PlayerId var3) {
      Looper var5 = Looper.myLooper();
      Looper var6 = this.looper;
      boolean var4;
      if (var6 != null && var6 != var5) {
         var4 = false;
      } else {
         var4 = true;
      }

      Assertions.checkArgument(var4);
      this.playerId = var3;
      Timeline var7 = this.timeline;
      this.mediaSourceCallers.add(var1);
      if (this.looper == null) {
         this.looper = var5;
         this.enabledMediaSourceCallers.add(var1);
         this.prepareSourceInternal(var2);
      } else if (var7 != null) {
         this.enable(var1);
         var1.onSourceInfoRefreshed(this, var7);
      }
   }

   protected abstract void prepareSourceInternal(TransferListener var1);

   protected final void refreshSourceInfo(Timeline var1) {
      this.timeline = var1;
      Iterator var2 = this.mediaSourceCallers.iterator();

      while (var2.hasNext()) {
         ((MediaSource.MediaSourceCaller)var2.next()).onSourceInfoRefreshed(this, var1);
      }
   }

   @Override
   public final void releaseSource(MediaSource.MediaSourceCaller var1) {
      this.mediaSourceCallers.remove(var1);
      if (this.mediaSourceCallers.isEmpty()) {
         this.looper = null;
         this.timeline = null;
         this.playerId = null;
         this.enabledMediaSourceCallers.clear();
         this.releaseSourceInternal();
      } else {
         this.disable(var1);
      }
   }

   protected abstract void releaseSourceInternal();

   @Override
   public final void removeDrmEventListener(DrmSessionEventListener var1) {
      this.drmEventDispatcher.removeEventListener(var1);
   }

   @Override
   public final void removeEventListener(MediaSourceEventListener var1) {
      this.eventDispatcher.removeEventListener(var1);
   }
}
