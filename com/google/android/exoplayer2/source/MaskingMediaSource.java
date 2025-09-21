package com.google.android.exoplayer2.source;

import android.util.Pair;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class MaskingMediaSource extends CompositeMediaSource<Void> {
   private boolean hasRealTimeline;
   private boolean hasStartedPreparing;
   private boolean isPrepared;
   private final MediaSource mediaSource;
   private final Timeline.Period period;
   private MaskingMediaSource.MaskingTimeline timeline;
   private MaskingMediaPeriod unpreparedMaskingMediaPeriod;
   private final boolean useLazyPreparation;
   private final Timeline.Window window;

   public MaskingMediaSource(MediaSource var1, boolean var2) {
      this.mediaSource = var1;
      if (var2 && var1.isSingleWindow()) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.useLazyPreparation = var2;
      this.window = new Timeline.Window();
      this.period = new Timeline.Period();
      Timeline var3 = var1.getInitialTimeline();
      if (var3 != null) {
         this.timeline = MaskingMediaSource.MaskingTimeline.createWithRealTimeline(var3, null, null);
         this.hasRealTimeline = true;
      } else {
         this.timeline = MaskingMediaSource.MaskingTimeline.createWithPlaceholderTimeline(var1.getMediaItem());
      }
   }

   private Object getExternalPeriodUid(Object var1) {
      Object var2 = var1;
      if (this.timeline.replacedInternalPeriodUid != null) {
         var2 = var1;
         if (this.timeline.replacedInternalPeriodUid.equals(var1)) {
            var2 = MaskingMediaSource.MaskingTimeline.MASKING_EXTERNAL_PERIOD_UID;
         }
      }

      return var2;
   }

   private Object getInternalPeriodUid(Object var1) {
      Object var2 = var1;
      if (this.timeline.replacedInternalPeriodUid != null) {
         var2 = var1;
         if (var1.equals(MaskingMediaSource.MaskingTimeline.MASKING_EXTERNAL_PERIOD_UID)) {
            var2 = this.timeline.replacedInternalPeriodUid;
         }
      }

      return var2;
   }

   @RequiresNonNull({"unpreparedMaskingMediaPeriod"})
   private void setPreparePositionOverrideToUnpreparedMaskingPeriod(long var1) {
      MaskingMediaPeriod var8 = this.unpreparedMaskingMediaPeriod;
      int var3 = this.timeline.getIndexOfPeriod(var8.id.periodUid);
      if (var3 != -1) {
         long var6 = this.timeline.getPeriod(var3, this.period).durationUs;
         long var4 = var1;
         if (var6 != -9223372036854775807L) {
            var4 = var1;
            if (var1 >= var6) {
               var4 = Math.max(0L, var6 - 1L);
            }
         }

         var8.overridePreparePositionUs(var4);
      }
   }

   public MaskingMediaPeriod createPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3) {
      MaskingMediaPeriod var5 = new MaskingMediaPeriod(var1, var2, var3);
      var5.setMediaSource(this.mediaSource);
      if (this.isPrepared) {
         var5.createPeriod(var1.copyWithPeriodUid(this.getInternalPeriodUid(var1.periodUid)));
      } else {
         this.unpreparedMaskingMediaPeriod = var5;
         if (!this.hasStartedPreparing) {
            this.hasStartedPreparing = true;
            this.prepareChildSource(null, this.mediaSource);
         }
      }

      return var5;
   }

   @Override
   public MediaItem getMediaItem() {
      return this.mediaSource.getMediaItem();
   }

   protected MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(Void var1, MediaSource.MediaPeriodId var2) {
      return var2.copyWithPeriodUid(this.getExternalPeriodUid(var2.periodUid));
   }

   public Timeline getTimeline() {
      return this.timeline;
   }

   @Override
   public void maybeThrowSourceInfoRefreshError() {
   }

   protected void onChildSourceInfoRefreshed(Void var1, MediaSource var2, Timeline var3) {
      label38: {
         if (this.isPrepared) {
            this.timeline = this.timeline.cloneWithUpdatedTimeline(var3);
            MaskingMediaPeriod var9 = this.unpreparedMaskingMediaPeriod;
            if (var9 != null) {
               this.setPreparePositionOverrideToUnpreparedMaskingPeriod(var9.getPreparePositionOverrideUs());
            }
         } else if (var3.isEmpty()) {
            MaskingMediaSource.MaskingTimeline var10;
            if (this.hasRealTimeline) {
               var10 = this.timeline.cloneWithUpdatedTimeline(var3);
            } else {
               var10 = MaskingMediaSource.MaskingTimeline.createWithRealTimeline(
                  var3, Timeline.Window.SINGLE_WINDOW_UID, MaskingMediaSource.MaskingTimeline.MASKING_EXTERNAL_PERIOD_UID
               );
            }

            this.timeline = var10;
         } else {
            var3.getWindow(0, this.window);
            long var4 = this.window.getDefaultPositionUs();
            Object var11 = this.window.uid;
            MaskingMediaPeriod var15 = this.unpreparedMaskingMediaPeriod;
            if (var15 != null) {
               long var6 = var15.getPreparePositionUs();
               this.timeline.getPeriodByUid(this.unpreparedMaskingMediaPeriod.id.periodUid, this.period);
               var6 = this.period.getPositionInWindowUs() + var6;
               if (var6 != this.timeline.getWindow(0, this.window).getDefaultPositionUs()) {
                  var4 = var6;
               }
            }

            Pair var16 = var3.getPeriodPositionUs(this.window, this.period, 0, var4);
            Object var8 = var16.first;
            var4 = (Long)var16.second;
            if (this.hasRealTimeline) {
               var11 = this.timeline.cloneWithUpdatedTimeline(var3);
            } else {
               var11 = MaskingMediaSource.MaskingTimeline.createWithRealTimeline(var3, var11, var8);
            }

            this.timeline = (MaskingMediaSource.MaskingTimeline)var11;
            var11 = this.unpreparedMaskingMediaPeriod;
            if (var11 != null) {
               this.setPreparePositionOverrideToUnpreparedMaskingPeriod(var4);
               var14 = ((MaskingMediaPeriod)var11).id.copyWithPeriodUid(this.getInternalPeriodUid(((MaskingMediaPeriod)var11).id.periodUid));
               break label38;
            }
         }

         var14 = null;
      }

      this.hasRealTimeline = true;
      this.isPrepared = true;
      this.refreshSourceInfo(this.timeline);
      if (var14 != null) {
         ((MaskingMediaPeriod)Assertions.checkNotNull(this.unpreparedMaskingMediaPeriod)).createPeriod(var14);
      }
   }

   @Override
   public void prepareSourceInternal(TransferListener var1) {
      super.prepareSourceInternal(var1);
      if (!this.useLazyPreparation) {
         this.hasStartedPreparing = true;
         this.prepareChildSource(null, this.mediaSource);
      }
   }

   @Override
   public void releasePeriod(MediaPeriod var1) {
      ((MaskingMediaPeriod)var1).releasePeriod();
      if (var1 == this.unpreparedMaskingMediaPeriod) {
         this.unpreparedMaskingMediaPeriod = null;
      }
   }

   @Override
   public void releaseSourceInternal() {
      this.isPrepared = false;
      this.hasStartedPreparing = false;
      super.releaseSourceInternal();
   }

   private static final class MaskingTimeline extends ForwardingTimeline {
      public static final Object MASKING_EXTERNAL_PERIOD_UID = new Object();
      private final Object replacedInternalPeriodUid;
      private final Object replacedInternalWindowUid;

      private MaskingTimeline(Timeline var1, Object var2, Object var3) {
         super(var1);
         this.replacedInternalWindowUid = var2;
         this.replacedInternalPeriodUid = var3;
      }

      public static MaskingMediaSource.MaskingTimeline createWithPlaceholderTimeline(MediaItem var0) {
         return new MaskingMediaSource.MaskingTimeline(
            new MaskingMediaSource.PlaceholderTimeline(var0), Timeline.Window.SINGLE_WINDOW_UID, MASKING_EXTERNAL_PERIOD_UID
         );
      }

      public static MaskingMediaSource.MaskingTimeline createWithRealTimeline(Timeline var0, Object var1, Object var2) {
         return new MaskingMediaSource.MaskingTimeline(var0, var1, var2);
      }

      public MaskingMediaSource.MaskingTimeline cloneWithUpdatedTimeline(Timeline var1) {
         return new MaskingMediaSource.MaskingTimeline(var1, this.replacedInternalWindowUid, this.replacedInternalPeriodUid);
      }

      @Override
      public int getIndexOfPeriod(Object var1) {
         Timeline var4 = this.timeline;
         Object var2 = var1;
         if (MASKING_EXTERNAL_PERIOD_UID.equals(var1)) {
            Object var3 = this.replacedInternalPeriodUid;
            var2 = var1;
            if (var3 != null) {
               var2 = var3;
            }
         }

         return var4.getIndexOfPeriod(var2);
      }

      @Override
      public Timeline.Period getPeriod(int var1, Timeline.Period var2, boolean var3) {
         this.timeline.getPeriod(var1, var2, var3);
         if (Util.areEqual(var2.uid, this.replacedInternalPeriodUid) && var3) {
            var2.uid = MASKING_EXTERNAL_PERIOD_UID;
         }

         return var2;
      }

      public Timeline getTimeline() {
         return this.timeline;
      }

      @Override
      public Object getUidOfPeriod(int var1) {
         Object var3 = this.timeline.getUidOfPeriod(var1);
         Object var2 = var3;
         if (Util.areEqual(var3, this.replacedInternalPeriodUid)) {
            var2 = MASKING_EXTERNAL_PERIOD_UID;
         }

         return var2;
      }

      @Override
      public Timeline.Window getWindow(int var1, Timeline.Window var2, long var3) {
         this.timeline.getWindow(var1, var2, var3);
         if (Util.areEqual(var2.uid, this.replacedInternalWindowUid)) {
            var2.uid = Timeline.Window.SINGLE_WINDOW_UID;
         }

         return var2;
      }
   }

   public static final class PlaceholderTimeline extends Timeline {
      private final MediaItem mediaItem;

      public PlaceholderTimeline(MediaItem var1) {
         this.mediaItem = var1;
      }

      @Override
      public int getIndexOfPeriod(Object var1) {
         byte var2;
         if (var1 == MaskingMediaSource.MaskingTimeline.MASKING_EXTERNAL_PERIOD_UID) {
            var2 = 0;
         } else {
            var2 = -1;
         }

         return var2;
      }

      @Override
      public Timeline.Period getPeriod(int var1, Timeline.Period var2, boolean var3) {
         Object var5 = null;
         Integer var4;
         if (var3) {
            var4 = 0;
         } else {
            var4 = null;
         }

         if (var3) {
            var5 = MaskingMediaSource.MaskingTimeline.MASKING_EXTERNAL_PERIOD_UID;
         }

         var2.set(var4, var5, 0, -9223372036854775807L, 0L, AdPlaybackState.NONE, true);
         return var2;
      }

      @Override
      public int getPeriodCount() {
         return 1;
      }

      @Override
      public Object getUidOfPeriod(int var1) {
         return MaskingMediaSource.MaskingTimeline.MASKING_EXTERNAL_PERIOD_UID;
      }

      @Override
      public Timeline.Window getWindow(int var1, Timeline.Window var2, long var3) {
         var2.set(
            Timeline.Window.SINGLE_WINDOW_UID,
            this.mediaItem,
            null,
            -9223372036854775807L,
            -9223372036854775807L,
            -9223372036854775807L,
            false,
            true,
            null,
            0L,
            -9223372036854775807L,
            0,
            0,
            0L
         );
         var2.isPlaceholder = true;
         return var2;
      }

      @Override
      public int getWindowCount() {
         return 1;
      }
   }
}
