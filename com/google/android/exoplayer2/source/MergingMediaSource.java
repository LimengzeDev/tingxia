package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.Multimap;
import com.google.common.collect.MultimapBuilder;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public final class MergingMediaSource extends CompositeMediaSource<Integer> {
   private static final MediaItem EMPTY_MEDIA_ITEM = new MediaItem.Builder().setMediaId("MergingMediaSource").build();
   private static final int PERIOD_COUNT_UNSET = -1;
   private final boolean adjustPeriodTimeOffsets;
   private final boolean clipDurations;
   private final Map<Object, Long> clippedDurationsUs;
   private final Multimap<Object, ClippingMediaPeriod> clippedMediaPeriods;
   private final CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
   private final MediaSource[] mediaSources;
   private MergingMediaSource.IllegalMergeException mergeError;
   private final ArrayList<MediaSource> pendingTimelineSources;
   private int periodCount;
   private long[][] periodTimeOffsetsUs;
   private final Timeline[] timelines;

   public MergingMediaSource(boolean var1, boolean var2, CompositeSequenceableLoaderFactory var3, MediaSource... var4) {
      this.adjustPeriodTimeOffsets = var1;
      this.clipDurations = var2;
      this.mediaSources = var4;
      this.compositeSequenceableLoaderFactory = var3;
      this.pendingTimelineSources = new ArrayList<>(Arrays.asList(var4));
      this.periodCount = -1;
      this.timelines = new Timeline[var4.length];
      this.periodTimeOffsetsUs = new long[0][];
      this.clippedDurationsUs = new HashMap<>();
      this.clippedMediaPeriods = MultimapBuilder.hashKeys().arrayListValues().build();
   }

   public MergingMediaSource(boolean var1, boolean var2, MediaSource... var3) {
      this(var1, var2, new DefaultCompositeSequenceableLoaderFactory(), var3);
   }

   public MergingMediaSource(boolean var1, MediaSource... var2) {
      this(var1, false, var2);
   }

   public MergingMediaSource(MediaSource... var1) {
      this(false, var1);
   }

   private void computePeriodTimeOffsets() {
      Timeline.Period var7 = new Timeline.Period();

      for (int var1 = 0; var1 < this.periodCount; var1++) {
         long var5 = -this.timelines[0].getPeriod(var1, var7).getPositionInWindowUs();
         int var2 = 1;

         while (true) {
            Timeline[] var8 = this.timelines;
            if (var2 >= var8.length) {
               break;
            }

            long var3 = -var8[var2].getPeriod(var1, var7).getPositionInWindowUs();
            this.periodTimeOffsetsUs[var1][var2] = var5 - var3;
            var2++;
         }
      }
   }

   private void updateClippedDuration() {
      Timeline.Period var9 = new Timeline.Period();

      for (int var1 = 0; var1 < this.periodCount; var1++) {
         long var3 = Long.MIN_VALUE;
         int var2 = 0;

         while (true) {
            Timeline[] var10 = this.timelines;
            if (var2 >= var10.length) {
               var10 = (Timeline[])var10[0].getUidOfPeriod(var1);
               this.clippedDurationsUs.put(var10, var3);
               Iterator var13 = this.clippedMediaPeriods.get(var10).iterator();

               while (var13.hasNext()) {
                  ((ClippingMediaPeriod)var13.next()).updateClipping(0L, var3);
               }
               break;
            }

            long var5 = var10[var2].getPeriod(var1, var9).getDurationUs();
            if (var5 == -9223372036854775807L) {
               var5 = var3;
            } else {
               label27: {
                  long var7 = var5 + this.periodTimeOffsetsUs[var1][var2];
                  if (var3 != Long.MIN_VALUE) {
                     var5 = var3;
                     if (var7 >= var3) {
                        break label27;
                     }
                  }

                  var5 = var7;
               }
            }

            var2++;
            var3 = var5;
         }
      }
   }

   @Override
   public MediaPeriod createPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3) {
      int var6 = this.mediaSources.length;
      MediaPeriod[] var8 = new MediaPeriod[var6];
      Timeline[] var9 = this.timelines;
      int var5 = 0;

      int var7;
      for (var7 = var9[0].getIndexOfPeriod(var1.periodUid); var5 < var6; var5++) {
         MediaSource.MediaPeriodId var12 = var1.copyWithPeriodUid(this.timelines[var5].getUidOfPeriod(var7));
         var8[var5] = this.mediaSources[var5].createPeriod(var12, var2, var3 - this.periodTimeOffsetsUs[var7][var5]);
      }

      MergingMediaPeriod var11 = new MergingMediaPeriod(this.compositeSequenceableLoaderFactory, this.periodTimeOffsetsUs[var7], var8);
      Object var10 = var11;
      if (this.clipDurations) {
         var10 = new ClippingMediaPeriod(var11, true, 0L, (Long)Assertions.checkNotNull(this.clippedDurationsUs.get(var1.periodUid)));
         this.clippedMediaPeriods.put(var1.periodUid, (ClippingMediaPeriod)var10);
      }

      return (MediaPeriod)var10;
   }

   @Override
   public MediaItem getMediaItem() {
      MediaSource[] var1 = this.mediaSources;
      MediaItem var2;
      if (var1.length > 0) {
         var2 = var1[0].getMediaItem();
      } else {
         var2 = EMPTY_MEDIA_ITEM;
      }

      return var2;
   }

   protected MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(Integer var1, MediaSource.MediaPeriodId var2) {
      if (var1 != 0) {
         var2 = null;
      }

      return var2;
   }

   @Override
   public void maybeThrowSourceInfoRefreshError() throws IOException {
      MergingMediaSource.IllegalMergeException var1 = this.mergeError;
      if (var1 == null) {
         super.maybeThrowSourceInfoRefreshError();
      } else {
         throw var1;
      }
   }

   protected void onChildSourceInfoRefreshed(Integer var1, MediaSource var2, Timeline var3) {
      if (this.mergeError == null) {
         if (this.periodCount == -1) {
            this.periodCount = var3.getPeriodCount();
         } else if (var3.getPeriodCount() != this.periodCount) {
            this.mergeError = new MergingMediaSource.IllegalMergeException(0);
            return;
         }

         if (this.periodTimeOffsetsUs.length == 0) {
            this.periodTimeOffsetsUs = new long[this.periodCount][this.timelines.length];
         }

         this.pendingTimelineSources.remove(var2);
         this.timelines[var1] = var3;
         if (this.pendingTimelineSources.isEmpty()) {
            if (this.adjustPeriodTimeOffsets) {
               this.computePeriodTimeOffsets();
            }

            Timeline var5 = this.timelines[0];
            Object var4 = var5;
            if (this.clipDurations) {
               this.updateClippedDuration();
               var4 = new MergingMediaSource.ClippedTimeline(var5, this.clippedDurationsUs);
            }

            this.refreshSourceInfo((Timeline)var4);
         }
      }
   }

   @Override
   protected void prepareSourceInternal(TransferListener var1) {
      super.prepareSourceInternal(var1);

      for (int var2 = 0; var2 < this.mediaSources.length; var2++) {
         this.prepareChildSource(Integer.valueOf(var2), this.mediaSources[var2]);
      }
   }

   @Override
   public void releasePeriod(MediaPeriod var1) {
      MediaPeriod var3 = var1;
      if (this.clipDurations) {
         ClippingMediaPeriod var7 = (ClippingMediaPeriod)var1;

         for (Entry var5 : this.clippedMediaPeriods.entries()) {
            if (((ClippingMediaPeriod)var5.getValue()).equals(var7)) {
               this.clippedMediaPeriods.remove(var5.getKey(), var5.getValue());
               break;
            }
         }

         var3 = var7.mediaPeriod;
      }

      MergingMediaPeriod var8 = (MergingMediaPeriod)var3;
      int var2 = 0;

      while (true) {
         MediaSource[] var6 = this.mediaSources;
         if (var2 >= var6.length) {
            return;
         }

         var6[var2].releasePeriod(var8.getChildPeriod(var2));
         var2++;
      }
   }

   @Override
   protected void releaseSourceInternal() {
      super.releaseSourceInternal();
      Arrays.fill(this.timelines, null);
      this.periodCount = -1;
      this.mergeError = null;
      this.pendingTimelineSources.clear();
      Collections.addAll(this.pendingTimelineSources, this.mediaSources);
   }

   private static final class ClippedTimeline extends ForwardingTimeline {
      private final long[] periodDurationsUs;
      private final long[] windowDurationsUs;

      public ClippedTimeline(Timeline var1, Map<Object, Long> var2) {
         super(var1);
         int var5 = var1.getWindowCount();
         this.windowDurationsUs = new long[var1.getWindowCount()];
         Timeline.Window var8 = new Timeline.Window();
         int var4 = 0;

         for (int var3 = 0; var3 < var5; var3++) {
            this.windowDurationsUs[var3] = var1.getWindow(var3, var8).durationUs;
         }

         var5 = var1.getPeriodCount();
         this.periodDurationsUs = new long[var5];
         Timeline.Period var13 = new Timeline.Period();

         for (int var10 = var4; var10 < var5; var10++) {
            var1.getPeriod(var10, var13, true);
            long var6 = (Long)Assertions.checkNotNull((Long)var2.get(var13.uid));
            long[] var9 = this.periodDurationsUs;
            if (var6 == Long.MIN_VALUE) {
               var6 = var13.durationUs;
            }

            var9[var10] = var6;
            if (var13.durationUs != -9223372036854775807L) {
               var9 = this.windowDurationsUs;
               var4 = var13.windowIndex;
               var9[var4] -= var13.durationUs - this.periodDurationsUs[var10];
            }
         }
      }

      @Override
      public Timeline.Period getPeriod(int var1, Timeline.Period var2, boolean var3) {
         super.getPeriod(var1, var2, var3);
         var2.durationUs = this.periodDurationsUs[var1];
         return var2;
      }

      @Override
      public Timeline.Window getWindow(int var1, Timeline.Window var2, long var3) {
         super.getWindow(var1, var2, var3);
         var2.durationUs = this.windowDurationsUs[var1];
         if (var2.durationUs != -9223372036854775807L && var2.defaultPositionUs != -9223372036854775807L) {
            var3 = Math.min(var2.defaultPositionUs, var2.durationUs);
         } else {
            var3 = var2.defaultPositionUs;
         }

         var2.defaultPositionUs = var3;
         return var2;
      }
   }

   public static final class IllegalMergeException extends IOException {
      public static final int REASON_PERIOD_COUNT_MISMATCH = 0;
      public final int reason;

      public IllegalMergeException(int var1) {
         this.reason = var1;
      }

      @Documented
      @Retention(RetentionPolicy.SOURCE)
      @Target({ElementType.TYPE_USE})
      public @interface Reason {
      }
   }
}
