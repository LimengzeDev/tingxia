package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.util.Assertions;

public final class SinglePeriodTimeline extends Timeline {
   private static final MediaItem MEDIA_ITEM = new MediaItem.Builder().setMediaId("SinglePeriodTimeline").setUri(Uri.EMPTY).build();
   private static final Object UID = new Object();
   private final long elapsedRealtimeEpochOffsetMs;
   private final boolean isDynamic;
   private final boolean isSeekable;
   private final MediaItem.LiveConfiguration liveConfiguration;
   private final Object manifest;
   private final MediaItem mediaItem;
   private final long periodDurationUs;
   private final long presentationStartTimeMs;
   private final boolean suppressPositionProjection;
   private final long windowDefaultStartPositionUs;
   private final long windowDurationUs;
   private final long windowPositionInPeriodUs;
   private final long windowStartTimeMs;

   @Deprecated
   public SinglePeriodTimeline(
      long var1,
      long var3,
      long var5,
      long var7,
      long var9,
      long var11,
      long var13,
      boolean var15,
      boolean var16,
      Object var17,
      MediaItem var18,
      MediaItem.LiveConfiguration var19
   ) {
      this(var1, var3, var5, var7, var9, var11, var13, var15, var16, false, var17, var18, var19);
   }

   public SinglePeriodTimeline(
      long var1,
      long var3,
      long var5,
      long var7,
      long var9,
      long var11,
      long var13,
      boolean var15,
      boolean var16,
      boolean var17,
      Object var18,
      MediaItem var19,
      MediaItem.LiveConfiguration var20
   ) {
      this.presentationStartTimeMs = var1;
      this.windowStartTimeMs = var3;
      this.elapsedRealtimeEpochOffsetMs = var5;
      this.periodDurationUs = var7;
      this.windowDurationUs = var9;
      this.windowPositionInPeriodUs = var11;
      this.windowDefaultStartPositionUs = var13;
      this.isSeekable = var15;
      this.isDynamic = var16;
      this.suppressPositionProjection = var17;
      this.manifest = var18;
      this.mediaItem = (MediaItem)Assertions.checkNotNull(var19);
      this.liveConfiguration = var20;
   }

   @Deprecated
   public SinglePeriodTimeline(
      long var1, long var3, long var5, long var7, long var9, long var11, long var13, boolean var15, boolean var16, boolean var17, Object var18, Object var19
   ) {
      MediaItem var21 = MEDIA_ITEM;
      MediaItem var20 = var21.buildUpon().setTag(var19).build();
      if (var17) {
         var19 = var21.liveConfiguration;
      } else {
         var19 = null;
      }

      this(var1, var3, var5, var7, var9, var11, var13, var15, var16, false, var18, var20, var19);
   }

   public SinglePeriodTimeline(long var1, long var3, long var5, long var7, boolean var9, boolean var10, boolean var11, Object var12, MediaItem var13) {
      MediaItem.LiveConfiguration var14;
      if (var11) {
         var14 = var13.liveConfiguration;
      } else {
         var14 = null;
      }

      this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, var1, var3, var5, var7, var9, var10, false, var12, var13, var14);
   }

   @Deprecated
   public SinglePeriodTimeline(long var1, long var3, long var5, long var7, boolean var9, boolean var10, boolean var11, Object var12, Object var13) {
      this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, var1, var3, var5, var7, var9, var10, var11, var12, var13);
   }

   public SinglePeriodTimeline(long var1, boolean var3, boolean var4, boolean var5, Object var6, MediaItem var7) {
      this(var1, var1, 0L, 0L, var3, var4, var5, var6, var7);
   }

   @Deprecated
   public SinglePeriodTimeline(long var1, boolean var3, boolean var4, boolean var5, Object var6, Object var7) {
      this(var1, var1, 0L, 0L, var3, var4, var5, var6, var7);
   }

   @Override
   public int getIndexOfPeriod(Object var1) {
      byte var2;
      if (UID.equals(var1)) {
         var2 = 0;
      } else {
         var2 = -1;
      }

      return var2;
   }

   @Override
   public Timeline.Period getPeriod(int var1, Timeline.Period var2, boolean var3) {
      Assertions.checkIndex(var1, 0, 1);
      Object var4;
      if (var3) {
         var4 = UID;
      } else {
         var4 = null;
      }

      return var2.set(null, var4, 0, this.periodDurationUs, -this.windowPositionInPeriodUs);
   }

   @Override
   public int getPeriodCount() {
      return 1;
   }

   @Override
   public Object getUidOfPeriod(int var1) {
      Assertions.checkIndex(var1, 0, 1);
      return UID;
   }

   @Override
   public Timeline.Window getWindow(int var1, Timeline.Window var2, long var3) {
      label27: {
         Assertions.checkIndex(var1, 0, 1);
         long var7 = this.windowDefaultStartPositionUs;
         long var5 = var7;
         if (this.isDynamic) {
            var5 = var7;
            if (!this.suppressPositionProjection) {
               var5 = var7;
               if (var3 != 0L) {
                  long var9 = this.windowDurationUs;
                  if (var9 == -9223372036854775807L) {
                     break label27;
                  }

                  var3 = var7 + var3;
                  var5 = var3;
                  if (var3 > var9) {
                     break label27;
                  }
               }
            }
         }

         return var2.set(
            Timeline.Window.SINGLE_WINDOW_UID,
            this.mediaItem,
            this.manifest,
            this.presentationStartTimeMs,
            this.windowStartTimeMs,
            this.elapsedRealtimeEpochOffsetMs,
            this.isSeekable,
            this.isDynamic,
            this.liveConfiguration,
            var5,
            this.windowDurationUs,
            0,
            0,
            this.windowPositionInPeriodUs
         );
      }

      var3 = -9223372036854775807L;
      return var2.set(
         Timeline.Window.SINGLE_WINDOW_UID,
         this.mediaItem,
         this.manifest,
         this.presentationStartTimeMs,
         this.windowStartTimeMs,
         this.elapsedRealtimeEpochOffsetMs,
         this.isSeekable,
         this.isDynamic,
         this.liveConfiguration,
         var3,
         this.windowDurationUs,
         0,
         0,
         this.windowPositionInPeriodUs
      );
   }

   @Override
   public int getWindowCount() {
      return 1;
   }
}
