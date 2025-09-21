package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.AbstractConcatenatedTimeline;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import java.util.HashMap;
import java.util.Map;

@Deprecated
public final class LoopingMediaSource extends CompositeMediaSource<Void> {
   private final Map<MediaSource.MediaPeriodId, MediaSource.MediaPeriodId> childMediaPeriodIdToMediaPeriodId;
   private final int loopCount;
   private final MaskingMediaSource maskingMediaSource;
   private final Map<MediaPeriod, MediaSource.MediaPeriodId> mediaPeriodToChildMediaPeriodId;

   public LoopingMediaSource(MediaSource var1) {
      this(var1, Integer.MAX_VALUE);
   }

   public LoopingMediaSource(MediaSource var1, int var2) {
      boolean var3;
      if (var2 > 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Assertions.checkArgument(var3);
      this.maskingMediaSource = new MaskingMediaSource(var1, false);
      this.loopCount = var2;
      this.childMediaPeriodIdToMediaPeriodId = new HashMap<>();
      this.mediaPeriodToChildMediaPeriodId = new HashMap<>();
   }

   @Override
   public MediaPeriod createPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3) {
      if (this.loopCount == Integer.MAX_VALUE) {
         return this.maskingMediaSource.createPeriod(var1, var2, var3);
      } else {
         MediaSource.MediaPeriodId var5 = var1.copyWithPeriodUid(LoopingMediaSource.LoopingTimeline.getChildPeriodUidFromConcatenatedUid(var1.periodUid));
         this.childMediaPeriodIdToMediaPeriodId.put(var5, var1);
         MaskingMediaPeriod var6 = this.maskingMediaSource.createPeriod(var5, var2, var3);
         this.mediaPeriodToChildMediaPeriodId.put(var6, var5);
         return var6;
      }
   }

   @Override
   public Timeline getInitialTimeline() {
      Object var1;
      if (this.loopCount != Integer.MAX_VALUE) {
         var1 = new LoopingMediaSource.LoopingTimeline(this.maskingMediaSource.getTimeline(), this.loopCount);
      } else {
         var1 = new LoopingMediaSource.InfinitelyLoopingTimeline(this.maskingMediaSource.getTimeline());
      }

      return (Timeline)var1;
   }

   @Override
   public MediaItem getMediaItem() {
      return this.maskingMediaSource.getMediaItem();
   }

   protected MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(Void var1, MediaSource.MediaPeriodId var2) {
      MediaSource.MediaPeriodId var3 = var2;
      if (this.loopCount != Integer.MAX_VALUE) {
         var3 = this.childMediaPeriodIdToMediaPeriodId.get(var2);
      }

      return var3;
   }

   @Override
   public boolean isSingleWindow() {
      return false;
   }

   protected void onChildSourceInfoRefreshed(Void var1, MediaSource var2, Timeline var3) {
      Object var4;
      if (this.loopCount != Integer.MAX_VALUE) {
         var4 = new LoopingMediaSource.LoopingTimeline(var3, this.loopCount);
      } else {
         var4 = new LoopingMediaSource.InfinitelyLoopingTimeline(var3);
      }

      this.refreshSourceInfo((Timeline)var4);
   }

   @Override
   protected void prepareSourceInternal(TransferListener var1) {
      super.prepareSourceInternal(var1);
      this.prepareChildSource(null, this.maskingMediaSource);
   }

   @Override
   public void releasePeriod(MediaPeriod var1) {
      this.maskingMediaSource.releasePeriod(var1);
      MediaSource.MediaPeriodId var2 = this.mediaPeriodToChildMediaPeriodId.remove(var1);
      if (var2 != null) {
         this.childMediaPeriodIdToMediaPeriodId.remove(var2);
      }
   }

   private static final class InfinitelyLoopingTimeline extends ForwardingTimeline {
      public InfinitelyLoopingTimeline(Timeline var1) {
         super(var1);
      }

      @Override
      public int getNextWindowIndex(int var1, int var2, boolean var3) {
         var2 = this.timeline.getNextWindowIndex(var1, var2, var3);
         var1 = var2;
         if (var2 == -1) {
            var1 = this.getFirstWindowIndex(var3);
         }

         return var1;
      }

      @Override
      public int getPreviousWindowIndex(int var1, int var2, boolean var3) {
         var2 = this.timeline.getPreviousWindowIndex(var1, var2, var3);
         var1 = var2;
         if (var2 == -1) {
            var1 = this.getLastWindowIndex(var3);
         }

         return var1;
      }
   }

   private static final class LoopingTimeline extends AbstractConcatenatedTimeline {
      private final int childPeriodCount;
      private final Timeline childTimeline;
      private final int childWindowCount;
      private final int loopCount;

      public LoopingTimeline(Timeline var1, int var2) {
         ShuffleOrder.UnshuffledShuffleOrder var5 = new ShuffleOrder.UnshuffledShuffleOrder(var2);
         boolean var4 = false;
         super(false, var5);
         this.childTimeline = var1;
         int var3 = var1.getPeriodCount();
         this.childPeriodCount = var3;
         this.childWindowCount = var1.getWindowCount();
         this.loopCount = var2;
         if (var3 > 0) {
            if (var2 <= Integer.MAX_VALUE / var3) {
               var4 = true;
            }

            Assertions.checkState(var4, "LoopingMediaSource contains too many periods");
         }
      }

      @Override
      protected int getChildIndexByChildUid(Object var1) {
         return !(var1 instanceof Integer) ? -1 : (Integer)var1;
      }

      @Override
      protected int getChildIndexByPeriodIndex(int var1) {
         return var1 / this.childPeriodCount;
      }

      @Override
      protected int getChildIndexByWindowIndex(int var1) {
         return var1 / this.childWindowCount;
      }

      @Override
      protected Object getChildUidByChildIndex(int var1) {
         return var1;
      }

      @Override
      protected int getFirstPeriodIndexByChildIndex(int var1) {
         return var1 * this.childPeriodCount;
      }

      @Override
      protected int getFirstWindowIndexByChildIndex(int var1) {
         return var1 * this.childWindowCount;
      }

      @Override
      public int getPeriodCount() {
         return this.childPeriodCount * this.loopCount;
      }

      @Override
      protected Timeline getTimelineByChildIndex(int var1) {
         return this.childTimeline;
      }

      @Override
      public int getWindowCount() {
         return this.childWindowCount * this.loopCount;
      }
   }
}
