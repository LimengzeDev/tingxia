package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.upstream.Allocator;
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

public final class ClippingMediaSource extends CompositeMediaSource<Void> {
   private final boolean allowDynamicClippingUpdates;
   private ClippingMediaSource.IllegalClippingException clippingError;
   private ClippingMediaSource.ClippingTimeline clippingTimeline;
   private final boolean enableInitialDiscontinuity;
   private final long endUs;
   private final ArrayList<ClippingMediaPeriod> mediaPeriods;
   private final MediaSource mediaSource;
   private long periodEndUs;
   private long periodStartUs;
   private final boolean relativeToDefaultPosition;
   private final long startUs;
   private final Timeline.Window window;

   public ClippingMediaSource(MediaSource var1, long var2) {
      this(var1, 0L, var2, true, false, true);
   }

   public ClippingMediaSource(MediaSource var1, long var2, long var4) {
      this(var1, var2, var4, true, false, false);
   }

   public ClippingMediaSource(MediaSource var1, long var2, long var4, boolean var6, boolean var7, boolean var8) {
      boolean var9;
      if (var2 >= 0L) {
         var9 = true;
      } else {
         var9 = false;
      }

      Assertions.checkArgument(var9);
      this.mediaSource = (MediaSource)Assertions.checkNotNull(var1);
      this.startUs = var2;
      this.endUs = var4;
      this.enableInitialDiscontinuity = var6;
      this.allowDynamicClippingUpdates = var7;
      this.relativeToDefaultPosition = var8;
      this.mediaPeriods = new ArrayList<>();
      this.window = new Timeline.Window();
   }

   private void refreshClippedTimeline(Timeline var1) {
      Timeline.Window var17 = this.window;
      byte var3 = 0;
      var1.getWindow(0, var17);
      long var15 = this.window.getPositionInFirstPeriodUs();
      ClippingMediaSource.ClippingTimeline var22 = this.clippingTimeline;
      long var9 = Long.MIN_VALUE;
      long var5;
      long var7;
      if (var22 != null && !this.mediaPeriods.isEmpty() && !this.allowDynamicClippingUpdates) {
         var7 = this.periodStartUs;
         if (this.endUs == Long.MIN_VALUE) {
            var5 = var9;
         } else {
            var5 = this.periodEndUs - var15;
         }

         var7 -= var15;
      } else {
         long var13 = this.startUs;
         long var11 = this.endUs;
         var7 = var13;
         var5 = var11;
         if (this.relativeToDefaultPosition) {
            var5 = this.window.getDefaultPositionUs();
            var7 = var13 + var5;
            var5 = var11 + var5;
         }

         this.periodStartUs = var15 + var7;
         if (this.endUs != Long.MIN_VALUE) {
            var9 = var15 + var5;
         }

         this.periodEndUs = var9;
         int var4 = this.mediaPeriods.size();

         for (int var2 = 0; var2 < var4; var2++) {
            this.mediaPeriods.get(var2).updateClipping(this.periodStartUs, this.periodEndUs);
         }
      }

      try {
         var23 = new ClippingMediaSource.ClippingTimeline(var1, var7, var5);
         this.clippingTimeline = var23;
      } catch (ClippingMediaSource.IllegalClippingException var18) {
         this.clippingError = var18;

         for (int var19 = var3; var19 < this.mediaPeriods.size(); var19++) {
            this.mediaPeriods.get(var19).setClippingError(this.clippingError);
         }

         return;
      }

      this.refreshSourceInfo(var23);
   }

   @Override
   public MediaPeriod createPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3) {
      ClippingMediaPeriod var5 = new ClippingMediaPeriod(
         this.mediaSource.createPeriod(var1, var2, var3), this.enableInitialDiscontinuity, this.periodStartUs, this.periodEndUs
      );
      this.mediaPeriods.add(var5);
      return var5;
   }

   @Override
   public MediaItem getMediaItem() {
      return this.mediaSource.getMediaItem();
   }

   @Override
   public void maybeThrowSourceInfoRefreshError() throws IOException {
      ClippingMediaSource.IllegalClippingException var1 = this.clippingError;
      if (var1 == null) {
         super.maybeThrowSourceInfoRefreshError();
      } else {
         throw var1;
      }
   }

   protected void onChildSourceInfoRefreshed(Void var1, MediaSource var2, Timeline var3) {
      if (this.clippingError == null) {
         this.refreshClippedTimeline(var3);
      }
   }

   @Override
   protected void prepareSourceInternal(TransferListener var1) {
      super.prepareSourceInternal(var1);
      this.prepareChildSource(null, this.mediaSource);
   }

   @Override
   public void releasePeriod(MediaPeriod var1) {
      Assertions.checkState(this.mediaPeriods.remove(var1));
      this.mediaSource.releasePeriod(((ClippingMediaPeriod)var1).mediaPeriod);
      if (this.mediaPeriods.isEmpty() && !this.allowDynamicClippingUpdates) {
         this.refreshClippedTimeline(((ClippingMediaSource.ClippingTimeline)Assertions.checkNotNull(this.clippingTimeline)).timeline);
      }
   }

   @Override
   protected void releaseSourceInternal() {
      super.releaseSourceInternal();
      this.clippingError = null;
      this.clippingTimeline = null;
   }

   private static final class ClippingTimeline extends ForwardingTimeline {
      private final long durationUs;
      private final long endUs;
      private final boolean isDynamic;
      private final long startUs;

      public ClippingTimeline(Timeline var1, long var2, long var4) throws ClippingMediaSource.IllegalClippingException {
         super(var1);
         int var6 = var1.getPeriodCount();
         boolean var10 = false;
         if (var6 != 1) {
            throw new ClippingMediaSource.IllegalClippingException(0);
         } else {
            Timeline.Window var11 = var1.getWindow(0, new Timeline.Window());
            long var7 = Math.max(0L, var2);
            if (!var11.isPlaceholder && var7 != 0L && !var11.isSeekable) {
               throw new ClippingMediaSource.IllegalClippingException(1);
            } else {
               if (var4 == Long.MIN_VALUE) {
                  var2 = var11.durationUs;
               } else {
                  var2 = Math.max(0L, var4);
               }

               var4 = var2;
               if (var11.durationUs != -9223372036854775807L) {
                  var4 = var2;
                  if (var2 > var11.durationUs) {
                     var4 = var11.durationUs;
                  }

                  if (var7 > var4) {
                     throw new ClippingMediaSource.IllegalClippingException(2);
                  }
               }

               this.startUs = var7;
               this.endUs = var4;
               long var16;
               var6 = (var16 = var4 - -9223372036854775807L) == 0L ? 0 : (var16 < 0L ? -1 : 1);
               if (!var6) {
                  var2 = -9223372036854775807L;
               } else {
                  var2 = var4 - var7;
               }

               boolean var9;
               this.durationUs = var2;
               var9 = var10;
               label43:
               if (var11.isDynamic) {
                  if (var6) {
                     var9 = var10;
                     if (var11.durationUs == -9223372036854775807L) {
                        break label43;
                     }

                     var9 = var10;
                     if (var4 != var11.durationUs) {
                        break label43;
                     }
                  }

                  var9 = true;
               }

               this.isDynamic = var9;
            }
         }
      }

      @Override
      public Timeline.Period getPeriod(int var1, Timeline.Period var2, boolean var3) {
         this.timeline.getPeriod(0, var2, var3);
         long var6 = var2.getPositionInWindowUs() - this.startUs;
         long var4 = this.durationUs;
         if (var4 == -9223372036854775807L) {
            var4 = -9223372036854775807L;
         } else {
            var4 -= var6;
         }

         return var2.set(var2.id, var2.uid, 0, var4, var6);
      }

      @Override
      public Timeline.Window getWindow(int var1, Timeline.Window var2, long var3) {
         this.timeline.getWindow(0, var2, 0L);
         var2.positionInFirstPeriodUs = var2.positionInFirstPeriodUs + this.startUs;
         var2.durationUs = this.durationUs;
         var2.isDynamic = this.isDynamic;
         if (var2.defaultPositionUs != -9223372036854775807L) {
            var2.defaultPositionUs = Math.max(var2.defaultPositionUs, this.startUs);
            long var5 = this.endUs;
            var3 = var2.defaultPositionUs;
            if (var5 != -9223372036854775807L) {
               var3 = Math.min(var3, this.endUs);
            }

            var2.defaultPositionUs = var3;
            var2.defaultPositionUs = var2.defaultPositionUs - this.startUs;
         }

         var3 = Util.usToMs(this.startUs);
         if (var2.presentationStartTimeMs != -9223372036854775807L) {
            var2.presentationStartTimeMs += var3;
         }

         if (var2.windowStartTimeMs != -9223372036854775807L) {
            var2.windowStartTimeMs += var3;
         }

         return var2;
      }
   }

   public static final class IllegalClippingException extends IOException {
      public static final int REASON_INVALID_PERIOD_COUNT = 0;
      public static final int REASON_NOT_SEEKABLE_TO_START = 1;
      public static final int REASON_START_EXCEEDS_END = 2;
      public final int reason;

      public IllegalClippingException(int var1) {
         String var2 = String.valueOf(getReasonDescription(var1));
         if (var2.length() != 0) {
            var2 = "Illegal clipping: ".concat(var2);
         } else {
            var2 = new String("Illegal clipping: ");
         }

         super(var2);
         this.reason = var1;
      }

      private static String getReasonDescription(int var0) {
         if (var0 != 0) {
            if (var0 != 1) {
               return var0 != 2 ? "unknown" : "start exceeds end";
            } else {
               return "not seekable to start";
            }
         } else {
            return "invalid period count";
         }
      }

      @Documented
      @Retention(RetentionPolicy.SOURCE)
      @Target({ElementType.TYPE_USE})
      public @interface Reason {
      }
   }
}
