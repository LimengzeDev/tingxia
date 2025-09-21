package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.AbstractConcatenatedTimeline;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class ConcatenatingMediaSource extends CompositeMediaSource<ConcatenatingMediaSource.MediaSourceHolder> {
   private static final MediaItem EMPTY_MEDIA_ITEM = new MediaItem.Builder().setUri(Uri.EMPTY).build();
   private static final int MSG_ADD = 0;
   private static final int MSG_MOVE = 2;
   private static final int MSG_ON_COMPLETION = 5;
   private static final int MSG_REMOVE = 1;
   private static final int MSG_SET_SHUFFLE_ORDER = 3;
   private static final int MSG_UPDATE_TIMELINE = 4;
   private final Set<ConcatenatingMediaSource.MediaSourceHolder> enabledMediaSourceHolders;
   private final boolean isAtomic;
   private final IdentityHashMap<MediaPeriod, ConcatenatingMediaSource.MediaSourceHolder> mediaSourceByMediaPeriod;
   private final Map<Object, ConcatenatingMediaSource.MediaSourceHolder> mediaSourceByUid;
   private final List<ConcatenatingMediaSource.MediaSourceHolder> mediaSourceHolders;
   private final List<ConcatenatingMediaSource.MediaSourceHolder> mediaSourcesPublic;
   private Set<ConcatenatingMediaSource.HandlerAndRunnable> nextTimelineUpdateOnCompletionActions;
   private final Set<ConcatenatingMediaSource.HandlerAndRunnable> pendingOnCompletionActions;
   private Handler playbackThreadHandler;
   private ShuffleOrder shuffleOrder;
   private boolean timelineUpdateScheduled;
   private final boolean useLazyPreparation;

   public ConcatenatingMediaSource(boolean var1, ShuffleOrder var2, MediaSource... var3) {
      this(var1, false, var2, var3);
   }

   public ConcatenatingMediaSource(boolean var1, boolean var2, ShuffleOrder var3, MediaSource... var4) {
      int var6 = var4.length;

      for (int var5 = 0; var5 < var6; var5++) {
         Assertions.checkNotNull(var4[var5]);
      }

      ShuffleOrder var7 = var3;
      if (var3.getLength() > 0) {
         var7 = var3.cloneAndClear();
      }

      this.shuffleOrder = var7;
      this.mediaSourceByMediaPeriod = new IdentityHashMap<>();
      this.mediaSourceByUid = new HashMap<>();
      this.mediaSourcesPublic = new ArrayList<>();
      this.mediaSourceHolders = new ArrayList<>();
      this.nextTimelineUpdateOnCompletionActions = new HashSet<>();
      this.pendingOnCompletionActions = new HashSet<>();
      this.enabledMediaSourceHolders = new HashSet<>();
      this.isAtomic = var1;
      this.useLazyPreparation = var2;
      this.addMediaSources(Arrays.asList(var4));
   }

   public ConcatenatingMediaSource(boolean var1, MediaSource... var2) {
      this(var1, new ShuffleOrder.DefaultShuffleOrder(0), var2);
   }

   public ConcatenatingMediaSource(MediaSource... var1) {
      this(false, var1);
   }

   private void addMediaSourceInternal(int var1, ConcatenatingMediaSource.MediaSourceHolder var2) {
      if (var1 > 0) {
         ConcatenatingMediaSource.MediaSourceHolder var4 = this.mediaSourceHolders.get(var1 - 1);
         Timeline var3 = var4.mediaSource.getTimeline();
         var2.reset(var1, var4.firstWindowIndexInChild + var3.getWindowCount());
      } else {
         var2.reset(var1, 0);
      }

      this.correctOffsets(var1, 1, var2.mediaSource.getTimeline().getWindowCount());
      this.mediaSourceHolders.add(var1, var2);
      this.mediaSourceByUid.put(var2.uid, var2);
      this.prepareChildSource(var2, var2.mediaSource);
      if (this.isEnabled() && this.mediaSourceByMediaPeriod.isEmpty()) {
         this.enabledMediaSourceHolders.add(var2);
      } else {
         this.disableChildSource(var2);
      }
   }

   private void addMediaSourcesInternal(int var1, Collection<ConcatenatingMediaSource.MediaSourceHolder> var2) {
      Iterator var3 = var2.iterator();

      while (var3.hasNext()) {
         this.addMediaSourceInternal(var1, (ConcatenatingMediaSource.MediaSourceHolder)var3.next());
         var1++;
      }
   }

   private void addPublicMediaSources(int var1, Collection<MediaSource> var2, Handler var3, Runnable var4) {
      boolean var7 = true;
      boolean var5;
      if (var3 == null) {
         var5 = true;
      } else {
         var5 = false;
      }

      boolean var6;
      if (var4 == null) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var5 != var6) {
         var7 = false;
      }

      Assertions.checkArgument(var7);
      Handler var8 = this.playbackThreadHandler;
      Iterator var9 = var2.iterator();

      while (var9.hasNext()) {
         Assertions.checkNotNull((MediaSource)var9.next());
      }

      ArrayList var11 = new ArrayList(var2.size());
      Iterator var10 = var2.iterator();

      while (var10.hasNext()) {
         var11.add(new ConcatenatingMediaSource.MediaSourceHolder((MediaSource)var10.next(), this.useLazyPreparation));
      }

      this.mediaSourcesPublic.addAll(var1, var11);
      if (var8 != null && !var2.isEmpty()) {
         var8.obtainMessage(0, new ConcatenatingMediaSource.MessageData<>(var1, var11, this.createOnCompletionAction(var3, var4))).sendToTarget();
      } else if (var4 != null && var3 != null) {
         var3.post(var4);
      }
   }

   private void correctOffsets(int var1, int var2, int var3) {
      while (var1 < this.mediaSourceHolders.size()) {
         ConcatenatingMediaSource.MediaSourceHolder var4 = this.mediaSourceHolders.get(var1);
         var4.childIndex += var2;
         var4.firstWindowIndexInChild += var3;
         var1++;
      }
   }

   private ConcatenatingMediaSource.HandlerAndRunnable createOnCompletionAction(Handler var1, Runnable var2) {
      if (var1 != null && var2 != null) {
         ConcatenatingMediaSource.HandlerAndRunnable var3 = new ConcatenatingMediaSource.HandlerAndRunnable(var1, var2);
         this.pendingOnCompletionActions.add(var3);
         return var3;
      } else {
         return null;
      }
   }

   private void disableUnusedMediaSources() {
      Iterator var1 = this.enabledMediaSourceHolders.iterator();

      while (var1.hasNext()) {
         ConcatenatingMediaSource.MediaSourceHolder var2 = (ConcatenatingMediaSource.MediaSourceHolder)var1.next();
         if (var2.activeMediaPeriodIds.isEmpty()) {
            this.disableChildSource(var2);
            var1.remove();
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void dispatchOnCompletionActions(Set<ConcatenatingMediaSource.HandlerAndRunnable> var1) {
      synchronized (this){} // $VF: monitorenter 

      label100: {
         Throwable var10000;
         label99: {
            Iterator var2;
            try {
               var2 = var1.iterator();
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label99;
            }

            while (true) {
               try {
                  if (var2.hasNext()) {
                     ((ConcatenatingMediaSource.HandlerAndRunnable)var2.next()).dispatch();
                     continue;
                  }
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var16 = false;
                  break;
               }

               try {
                  this.pendingOnCompletionActions.removeAll(var1);
                  break label100;
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var17 = false;
                  break;
               }
            }
         }

         Throwable var15 = var10000;
         // $VF: monitorexit
         throw var15;
      }

      // $VF: monitorexit
   }

   private void enableMediaSource(ConcatenatingMediaSource.MediaSourceHolder var1) {
      this.enabledMediaSourceHolders.add(var1);
      this.enableChildSource(var1);
   }

   private static Object getChildPeriodUid(Object var0) {
      return ConcatenatingMediaSource.ConcatenatedTimeline.getChildPeriodUidFromConcatenatedUid(var0);
   }

   private static Object getMediaSourceHolderUid(Object var0) {
      return ConcatenatingMediaSource.ConcatenatedTimeline.getChildTimelineUidFromConcatenatedUid(var0);
   }

   private static Object getPeriodUid(ConcatenatingMediaSource.MediaSourceHolder var0, Object var1) {
      return ConcatenatingMediaSource.ConcatenatedTimeline.getConcatenatedUid(var0.uid, var1);
   }

   private Handler getPlaybackThreadHandlerOnPlaybackThread() {
      return (Handler)Assertions.checkNotNull(this.playbackThreadHandler);
   }

   private boolean handleMessage(Message var1) {
      int var2 = var1.what;
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 != 3) {
                  if (var2 != 4) {
                     if (var2 != 5) {
                        throw new IllegalStateException();
                     }

                     this.dispatchOnCompletionActions((Set<ConcatenatingMediaSource.HandlerAndRunnable>)Util.castNonNull(var1.obj));
                  } else {
                     this.updateTimelineAndScheduleOnCompletionActions();
                  }
               } else {
                  ConcatenatingMediaSource.MessageData var5 = (ConcatenatingMediaSource.MessageData)Util.castNonNull(var1.obj);
                  this.shuffleOrder = (ShuffleOrder)var5.customData;
                  this.scheduleTimelineUpdate(var5.onCompletionAction);
               }
            } else {
               ConcatenatingMediaSource.MessageData var4 = (ConcatenatingMediaSource.MessageData)Util.castNonNull(var1.obj);
               ShuffleOrder var6 = this.shuffleOrder.cloneAndRemove(var4.index, var4.index + 1);
               this.shuffleOrder = var6;
               this.shuffleOrder = var6.cloneAndInsert((Integer)var4.customData, 1);
               this.moveMediaSourceInternal(var4.index, (Integer)var4.customData);
               this.scheduleTimelineUpdate(var4.onCompletionAction);
            }
         } else {
            ConcatenatingMediaSource.MessageData var7 = (ConcatenatingMediaSource.MessageData)Util.castNonNull(var1.obj);
            int var3 = var7.index;
            var2 = (Integer)var7.customData;
            if (var3 == 0 && var2 == this.shuffleOrder.getLength()) {
               this.shuffleOrder = this.shuffleOrder.cloneAndClear();
            } else {
               this.shuffleOrder = this.shuffleOrder.cloneAndRemove(var3, var2);
            }

            var2--;

            while (var2 >= var3) {
               this.removeMediaSourceInternal(var2);
               var2--;
            }

            this.scheduleTimelineUpdate(var7.onCompletionAction);
         }
      } else {
         ConcatenatingMediaSource.MessageData var8 = (ConcatenatingMediaSource.MessageData)Util.castNonNull(var1.obj);
         this.shuffleOrder = this.shuffleOrder.cloneAndInsert(var8.index, ((Collection)var8.customData).size());
         this.addMediaSourcesInternal(var8.index, (Collection<ConcatenatingMediaSource.MediaSourceHolder>)var8.customData);
         this.scheduleTimelineUpdate(var8.onCompletionAction);
      }

      return true;
   }

   private void maybeReleaseChildSource(ConcatenatingMediaSource.MediaSourceHolder var1) {
      if (var1.isRemoved && var1.activeMediaPeriodIds.isEmpty()) {
         this.enabledMediaSourceHolders.remove(var1);
         this.releaseChildSource(var1);
      }
   }

   private void moveMediaSourceInternal(int var1, int var2) {
      int var3 = Math.min(var1, var2);
      int var5 = Math.max(var1, var2);
      int var4 = this.mediaSourceHolders.get(var3).firstWindowIndexInChild;
      List var6 = this.mediaSourceHolders;
      var6.add(var2, (ConcatenatingMediaSource.MediaSourceHolder)var6.remove(var1));
      var1 = var4;

      for (int var8 = var3; var8 <= var5; var8++) {
         ConcatenatingMediaSource.MediaSourceHolder var9 = this.mediaSourceHolders.get(var8);
         var9.childIndex = var8;
         var9.firstWindowIndexInChild = var1;
         var1 += var9.mediaSource.getTimeline().getWindowCount();
      }
   }

   private void movePublicMediaSource(int var1, int var2, Handler var3, Runnable var4) {
      boolean var7 = true;
      boolean var5;
      if (var3 == null) {
         var5 = true;
      } else {
         var5 = false;
      }

      boolean var6;
      if (var4 == null) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var5 != var6) {
         var7 = false;
      }

      Assertions.checkArgument(var7);
      Handler var8 = this.playbackThreadHandler;
      List var9 = this.mediaSourcesPublic;
      var9.add(var2, (ConcatenatingMediaSource.MediaSourceHolder)var9.remove(var1));
      if (var8 != null) {
         var8.obtainMessage(2, new ConcatenatingMediaSource.MessageData<>(var1, var2, this.createOnCompletionAction(var3, var4))).sendToTarget();
      } else if (var4 != null && var3 != null) {
         var3.post(var4);
      }
   }

   private void removeMediaSourceInternal(int var1) {
      ConcatenatingMediaSource.MediaSourceHolder var2 = this.mediaSourceHolders.remove(var1);
      this.mediaSourceByUid.remove(var2.uid);
      this.correctOffsets(var1, -1, -var2.mediaSource.getTimeline().getWindowCount());
      var2.isRemoved = true;
      this.maybeReleaseChildSource(var2);
   }

   private void removePublicMediaSources(int var1, int var2, Handler var3, Runnable var4) {
      boolean var7 = false;
      boolean var5;
      if (var3 == null) {
         var5 = true;
      } else {
         var5 = false;
      }

      boolean var6;
      if (var4 == null) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var5 == var6) {
         var7 = true;
      }

      Assertions.checkArgument(var7);
      Handler var8 = this.playbackThreadHandler;
      Util.removeRange(this.mediaSourcesPublic, var1, var2);
      if (var8 != null) {
         var8.obtainMessage(1, new ConcatenatingMediaSource.MessageData<>(var1, var2, this.createOnCompletionAction(var3, var4))).sendToTarget();
      } else if (var4 != null && var3 != null) {
         var3.post(var4);
      }
   }

   private void scheduleTimelineUpdate() {
      this.scheduleTimelineUpdate(null);
   }

   private void scheduleTimelineUpdate(ConcatenatingMediaSource.HandlerAndRunnable var1) {
      if (!this.timelineUpdateScheduled) {
         this.getPlaybackThreadHandlerOnPlaybackThread().obtainMessage(4).sendToTarget();
         this.timelineUpdateScheduled = true;
      }

      if (var1 != null) {
         this.nextTimelineUpdateOnCompletionActions.add(var1);
      }
   }

   private void setPublicShuffleOrder(ShuffleOrder var1, Handler var2, Runnable var3) {
      boolean var6 = true;
      boolean var4;
      if (var2 == null) {
         var4 = 1;
      } else {
         var4 = 0;
      }

      boolean var5;
      if (var3 == null) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var4 != var5) {
         var6 = false;
      }

      Assertions.checkArgument(var6);
      Handler var8 = this.playbackThreadHandler;
      if (var8 != null) {
         var4 = this.getSize();
         ShuffleOrder var7 = var1;
         if (var1.getLength() != var4) {
            var7 = var1.cloneAndClear().cloneAndInsert(0, var4);
         }

         var8.obtainMessage(3, new ConcatenatingMediaSource.MessageData<>(0, var7, this.createOnCompletionAction(var2, var3))).sendToTarget();
      } else {
         ShuffleOrder var10 = var1;
         if (var1.getLength() > 0) {
            var10 = var1.cloneAndClear();
         }

         this.shuffleOrder = var10;
         if (var3 != null && var2 != null) {
            var2.post(var3);
         }
      }
   }

   private void updateMediaSourceInternal(ConcatenatingMediaSource.MediaSourceHolder var1, Timeline var2) {
      if (var1.childIndex + 1 < this.mediaSourceHolders.size()) {
         ConcatenatingMediaSource.MediaSourceHolder var4 = this.mediaSourceHolders.get(var1.childIndex + 1);
         int var3 = var2.getWindowCount() - (var4.firstWindowIndexInChild - var1.firstWindowIndexInChild);
         if (var3 != 0) {
            this.correctOffsets(var1.childIndex + 1, 0, var3);
         }
      }

      this.scheduleTimelineUpdate();
   }

   private void updateTimelineAndScheduleOnCompletionActions() {
      this.timelineUpdateScheduled = false;
      Set var1 = this.nextTimelineUpdateOnCompletionActions;
      this.nextTimelineUpdateOnCompletionActions = new HashSet<>();
      this.refreshSourceInfo(new ConcatenatingMediaSource.ConcatenatedTimeline(this.mediaSourceHolders, this.shuffleOrder, this.isAtomic));
      this.getPlaybackThreadHandlerOnPlaybackThread().obtainMessage(5, var1).sendToTarget();
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void addMediaSource(int var1, MediaSource var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.addPublicMediaSources(var1, Collections.singletonList(var2), null, null);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void addMediaSource(int var1, MediaSource var2, Handler var3, Runnable var4) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.addPublicMediaSources(var1, Collections.singletonList(var2), var3, var4);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void addMediaSource(MediaSource var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.addMediaSource(this.mediaSourcesPublic.size(), var1);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void addMediaSource(MediaSource var1, Handler var2, Runnable var3) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.addMediaSource(this.mediaSourcesPublic.size(), var1, var2, var3);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void addMediaSources(int var1, Collection<MediaSource> var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.addPublicMediaSources(var1, var2, null, null);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void addMediaSources(int var1, Collection<MediaSource> var2, Handler var3, Runnable var4) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.addPublicMediaSources(var1, var2, var3, var4);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void addMediaSources(Collection<MediaSource> var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.addPublicMediaSources(this.mediaSourcesPublic.size(), var1, null, null);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void addMediaSources(Collection<MediaSource> var1, Handler var2, Runnable var3) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.addPublicMediaSources(this.mediaSourcesPublic.size(), var1, var2, var3);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void clear() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.removeMediaSourceRange(0, this.getSize());
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void clear(Handler var1, Runnable var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.removeMediaSourceRange(0, this.getSize(), var1, var2);
      } finally {
         // $VF: monitorexit
      }
   }

   @Override
   public MediaPeriod createPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3) {
      Object var5 = getMediaSourceHolderUid(var1.periodUid);
      MediaSource.MediaPeriodId var6 = var1.copyWithPeriodUid(getChildPeriodUid(var1.periodUid));
      var5 = this.mediaSourceByUid.get(var5);
      ConcatenatingMediaSource.MediaSourceHolder var7 = (ConcatenatingMediaSource.MediaSourceHolder)var5;
      if (var5 == null) {
         var7 = new ConcatenatingMediaSource.MediaSourceHolder(new ConcatenatingMediaSource.FakeMediaSource(), this.useLazyPreparation);
         var7.isRemoved = true;
         this.prepareChildSource(var7, var7.mediaSource);
      }

      this.enableMediaSource(var7);
      var7.activeMediaPeriodIds.add(var6);
      MaskingMediaPeriod var8 = var7.mediaSource.createPeriod(var6, var2, var3);
      this.mediaSourceByMediaPeriod.put(var8, var7);
      this.disableUnusedMediaSources();
      return var8;
   }

   @Override
   protected void disableInternal() {
      super.disableInternal();
      this.enabledMediaSourceHolders.clear();
   }

   @Override
   protected void enableInternal() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Timeline getInitialTimeline() {
      synchronized (this){} // $VF: monitorenter 

      ConcatenatingMediaSource.ConcatenatedTimeline var15;
      label96: {
         Throwable var10000;
         label100: {
            label93: {
               try {
                  if (this.shuffleOrder.getLength() != this.mediaSourcesPublic.size()) {
                     var1 = this.shuffleOrder.cloneAndClear().cloneAndInsert(0, this.mediaSourcesPublic.size());
                     break label93;
                  }
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var10001 = false;
                  break label100;
               }

               try {
                  var1 = this.shuffleOrder;
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var16 = false;
                  break label100;
               }
            }

            label84:
            try {
               var15 = new ConcatenatingMediaSource.ConcatenatedTimeline(this.mediaSourcesPublic, var1, this.isAtomic);
               break label96;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var17 = false;
               break label84;
            }
         }

         Throwable var14 = var10000;
         // $VF: monitorexit
         throw var14;
      }

      // $VF: monitorexit
      return var15;
   }

   @Override
   public MediaItem getMediaItem() {
      return EMPTY_MEDIA_ITEM;
   }

   protected MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(ConcatenatingMediaSource.MediaSourceHolder var1, MediaSource.MediaPeriodId var2) {
      for (int var3 = 0; var3 < var1.activeMediaPeriodIds.size(); var3++) {
         if (var1.activeMediaPeriodIds.get(var3).windowSequenceNumber == var2.windowSequenceNumber) {
            return var2.copyWithPeriodUid(getPeriodUid(var1, var2.periodUid));
         }
      }

      return null;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public MediaSource getMediaSource(int var1) {
      synchronized (this){} // $VF: monitorenter 

      MaskingMediaSource var2;
      try {
         var2 = this.mediaSourcesPublic.get(var1).mediaSource;
      } finally {
         // $VF: monitorexit
      }

      return var2;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int getSize() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         var1 = this.mediaSourcesPublic.size();
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   protected int getWindowIndexForChildWindowIndex(ConcatenatingMediaSource.MediaSourceHolder var1, int var2) {
      return var2 + var1.firstWindowIndexInChild;
   }

   @Override
   public boolean isSingleWindow() {
      return false;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void moveMediaSource(int var1, int var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.movePublicMediaSource(var1, var2, null, null);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void moveMediaSource(int var1, int var2, Handler var3, Runnable var4) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.movePublicMediaSource(var1, var2, var3, var4);
      } finally {
         // $VF: monitorexit
      }
   }

   protected void onChildSourceInfoRefreshed(ConcatenatingMediaSource.MediaSourceHolder var1, MediaSource var2, Timeline var3) {
      this.updateMediaSourceInternal(var1, var3);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   protected void prepareSourceInternal(TransferListener var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         super.prepareSourceInternal(var1);
         ConcatenatingMediaSource$$ExternalSyntheticLambda0 var2 = new ConcatenatingMediaSource$$ExternalSyntheticLambda0(this);
         Handler var5 = new Handler(var2);
         this.playbackThreadHandler = var5;
         if (this.mediaSourcesPublic.isEmpty()) {
            this.updateTimelineAndScheduleOnCompletionActions();
         } else {
            this.shuffleOrder = this.shuffleOrder.cloneAndInsert(0, this.mediaSourcesPublic.size());
            this.addMediaSourcesInternal(0, this.mediaSourcesPublic);
            this.scheduleTimelineUpdate();
         }
      } finally {
         // $VF: monitorexit
      }
   }

   @Override
   public void releasePeriod(MediaPeriod var1) {
      ConcatenatingMediaSource.MediaSourceHolder var2 = (ConcatenatingMediaSource.MediaSourceHolder)Assertions.checkNotNull(
         this.mediaSourceByMediaPeriod.remove(var1)
      );
      var2.mediaSource.releasePeriod(var1);
      var2.activeMediaPeriodIds.remove(((MaskingMediaPeriod)var1).id);
      if (!this.mediaSourceByMediaPeriod.isEmpty()) {
         this.disableUnusedMediaSources();
      }

      this.maybeReleaseChildSource(var2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   protected void releaseSourceInternal() {
      synchronized (this){} // $VF: monitorenter 

      label82: {
         Throwable var10000;
         label86: {
            Handler var1;
            try {
               super.releaseSourceInternal();
               this.mediaSourceHolders.clear();
               this.enabledMediaSourceHolders.clear();
               this.mediaSourceByUid.clear();
               this.shuffleOrder = this.shuffleOrder.cloneAndClear();
               var1 = this.playbackThreadHandler;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label86;
            }

            if (var1 != null) {
               try {
                  var1.removeCallbacksAndMessages(null);
                  this.playbackThreadHandler = null;
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var15 = false;
                  break label86;
               }
            }

            label74:
            try {
               this.timelineUpdateScheduled = false;
               this.nextTimelineUpdateOnCompletionActions.clear();
               this.dispatchOnCompletionActions(this.pendingOnCompletionActions);
               break label82;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var16 = false;
               break label74;
            }
         }

         Throwable var14 = var10000;
         // $VF: monitorexit
         throw var14;
      }

      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public MediaSource removeMediaSource(int var1) {
      synchronized (this){} // $VF: monitorenter 

      MediaSource var2;
      try {
         var2 = this.getMediaSource(var1);
         this.removePublicMediaSources(var1, var1 + 1, null, null);
      } finally {
         // $VF: monitorexit
      }

      return var2;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public MediaSource removeMediaSource(int var1, Handler var2, Runnable var3) {
      synchronized (this){} // $VF: monitorenter 

      MediaSource var4;
      try {
         var4 = this.getMediaSource(var1);
         this.removePublicMediaSources(var1, var1 + 1, var2, var3);
      } finally {
         // $VF: monitorexit
      }

      return var4;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void removeMediaSourceRange(int var1, int var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.removePublicMediaSources(var1, var2, null, null);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void removeMediaSourceRange(int var1, int var2, Handler var3, Runnable var4) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.removePublicMediaSources(var1, var2, var3, var4);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setShuffleOrder(ShuffleOrder var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.setPublicShuffleOrder(var1, null, null);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setShuffleOrder(ShuffleOrder var1, Handler var2, Runnable var3) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.setPublicShuffleOrder(var1, var2, var3);
      } finally {
         // $VF: monitorexit
      }
   }

   private static final class ConcatenatedTimeline extends AbstractConcatenatedTimeline {
      private final HashMap<Object, Integer> childIndexByUid;
      private final int[] firstPeriodInChildIndices;
      private final int[] firstWindowInChildIndices;
      private final int periodCount;
      private final Timeline[] timelines;
      private final Object[] uids;
      private final int windowCount;

      public ConcatenatedTimeline(Collection<ConcatenatingMediaSource.MediaSourceHolder> var1, ShuffleOrder var2, boolean var3) {
         super(var3, var2);
         int var4 = var1.size();
         this.firstPeriodInChildIndices = new int[var4];
         this.firstWindowInChildIndices = new int[var4];
         this.timelines = new Timeline[var4];
         this.uids = new Object[var4];
         this.childIndexByUid = new HashMap<>();
         Iterator var8 = var1.iterator();
         int var5 = 0;
         var4 = 0;

         for (int var6 = 0; var8.hasNext(); var6++) {
            ConcatenatingMediaSource.MediaSourceHolder var7 = (ConcatenatingMediaSource.MediaSourceHolder)var8.next();
            this.timelines[var6] = var7.mediaSource.getTimeline();
            this.firstWindowInChildIndices[var6] = var5;
            this.firstPeriodInChildIndices[var6] = var4;
            var5 += this.timelines[var6].getWindowCount();
            var4 += this.timelines[var6].getPeriodCount();
            this.uids[var6] = var7.uid;
            this.childIndexByUid.put(this.uids[var6], var6);
         }

         this.windowCount = var5;
         this.periodCount = var4;
      }

      @Override
      protected int getChildIndexByChildUid(Object var1) {
         var1 = this.childIndexByUid.get(var1);
         int var2;
         if (var1 == null) {
            var2 = -1;
         } else {
            var2 = var1;
         }

         return var2;
      }

      @Override
      protected int getChildIndexByPeriodIndex(int var1) {
         return Util.binarySearchFloor(this.firstPeriodInChildIndices, var1 + 1, false, false);
      }

      @Override
      protected int getChildIndexByWindowIndex(int var1) {
         return Util.binarySearchFloor(this.firstWindowInChildIndices, var1 + 1, false, false);
      }

      @Override
      protected Object getChildUidByChildIndex(int var1) {
         return this.uids[var1];
      }

      @Override
      protected int getFirstPeriodIndexByChildIndex(int var1) {
         return this.firstPeriodInChildIndices[var1];
      }

      @Override
      protected int getFirstWindowIndexByChildIndex(int var1) {
         return this.firstWindowInChildIndices[var1];
      }

      @Override
      public int getPeriodCount() {
         return this.periodCount;
      }

      @Override
      protected Timeline getTimelineByChildIndex(int var1) {
         return this.timelines[var1];
      }

      @Override
      public int getWindowCount() {
         return this.windowCount;
      }
   }

   private static final class FakeMediaSource extends BaseMediaSource {
      private FakeMediaSource() {
      }

      @Override
      public MediaPeriod createPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3) {
         throw new UnsupportedOperationException();
      }

      @Override
      public MediaItem getMediaItem() {
         return ConcatenatingMediaSource.EMPTY_MEDIA_ITEM;
      }

      @Override
      public void maybeThrowSourceInfoRefreshError() {
      }

      @Override
      protected void prepareSourceInternal(TransferListener var1) {
      }

      @Override
      public void releasePeriod(MediaPeriod var1) {
      }

      @Override
      protected void releaseSourceInternal() {
      }
   }

   private static final class HandlerAndRunnable {
      private final Handler handler;
      private final Runnable runnable;

      public HandlerAndRunnable(Handler var1, Runnable var2) {
         this.handler = var1;
         this.runnable = var2;
      }

      public void dispatch() {
         this.handler.post(this.runnable);
      }
   }

   static final class MediaSourceHolder {
      public final List<MediaSource.MediaPeriodId> activeMediaPeriodIds;
      public int childIndex;
      public int firstWindowIndexInChild;
      public boolean isRemoved;
      public final MaskingMediaSource mediaSource;
      public final Object uid;

      public MediaSourceHolder(MediaSource var1, boolean var2) {
         this.mediaSource = new MaskingMediaSource(var1, var2);
         this.activeMediaPeriodIds = new ArrayList<>();
         this.uid = new Object();
      }

      public void reset(int var1, int var2) {
         this.childIndex = var1;
         this.firstWindowIndexInChild = var2;
         this.isRemoved = false;
         this.activeMediaPeriodIds.clear();
      }
   }

   private static final class MessageData<T> {
      public final T customData;
      public final int index;
      public final ConcatenatingMediaSource.HandlerAndRunnable onCompletionAction;

      public MessageData(int var1, T var2, ConcatenatingMediaSource.HandlerAndRunnable var3) {
         this.index = var1;
         this.customData = (T)var2;
         this.onCompletionAction = var3;
      }
   }
}
