package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.util.Util;
import com.google.common.math.BigIntegerMath;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;

public abstract class SegmentBase {
   final RangedUri initialization;
   final long presentationTimeOffset;
   final long timescale;

   public SegmentBase(RangedUri var1, long var2, long var4) {
      this.initialization = var1;
      this.timescale = var2;
      this.presentationTimeOffset = var4;
   }

   public RangedUri getInitialization(Representation var1) {
      return this.initialization;
   }

   public long getPresentationTimeOffsetUs() {
      return Util.scaleLargeTimestamp(this.presentationTimeOffset, 1000000L, this.timescale);
   }

   public abstract static class MultiSegmentBase extends SegmentBase {
      final long availabilityTimeOffsetUs;
      final long duration;
      private final long periodStartUnixTimeUs;
      final List<SegmentBase.SegmentTimelineElement> segmentTimeline;
      final long startNumber;
      private final long timeShiftBufferDepthUs;

      public MultiSegmentBase(
         RangedUri var1, long var2, long var4, long var6, long var8, List<SegmentBase.SegmentTimelineElement> var10, long var11, long var13, long var15
      ) {
         super(var1, var2, var4);
         this.startNumber = var6;
         this.duration = var8;
         this.segmentTimeline = var10;
         this.availabilityTimeOffsetUs = var11;
         this.timeShiftBufferDepthUs = var13;
         this.periodStartUnixTimeUs = var15;
      }

      public long getAvailableSegmentCount(long var1, long var3) {
         long var5 = this.getSegmentCount(var1);
         return var5 != -1L
            ? var5
            : (long)(
               (int)(this.getSegmentNum(var3 - this.periodStartUnixTimeUs + this.availabilityTimeOffsetUs, var1) - this.getFirstAvailableSegmentNum(var1, var3))
            );
      }

      public long getFirstAvailableSegmentNum(long var1, long var3) {
         if (this.getSegmentCount(var1) == -1L) {
            long var5 = this.timeShiftBufferDepthUs;
            if (var5 != -9223372036854775807L) {
               var1 = this.getSegmentNum(var3 - this.periodStartUnixTimeUs - var5, var1);
               return Math.max(this.getFirstSegmentNum(), var1);
            }
         }

         return this.getFirstSegmentNum();
      }

      public long getFirstSegmentNum() {
         return this.startNumber;
      }

      public long getNextSegmentAvailableTimeUs(long var1, long var3) {
         if (this.segmentTimeline != null) {
            return -9223372036854775807L;
         } else {
            var3 = this.getFirstAvailableSegmentNum(var1, var3) + this.getAvailableSegmentCount(var1, var3);
            return this.getSegmentTimeUs(var3) + this.getSegmentDurationUs(var3, var1) - this.availabilityTimeOffsetUs;
         }
      }

      public abstract long getSegmentCount(long var1);

      public final long getSegmentDurationUs(long var1, long var3) {
         List var7 = this.segmentTimeline;
         if (var7 != null) {
            return ((SegmentBase.SegmentTimelineElement)var7.get((int)(var1 - this.startNumber))).duration * 1000000L / this.timescale;
         } else {
            long var5 = this.getSegmentCount(var3);
            if (var5 != -1L && var1 == this.getFirstSegmentNum() + var5 - 1L) {
               var1 = var3 - this.getSegmentTimeUs(var1);
            } else {
               var1 = this.duration * 1000000L / this.timescale;
            }

            return var1;
         }
      }

      public long getSegmentNum(long var1, long var3) {
         long var8 = this.getFirstSegmentNum();
         var3 = this.getSegmentCount(var3);
         if (var3 == 0L) {
            return var8;
         } else if (this.segmentTimeline == null) {
            long var15 = this.duration * 1000000L / this.timescale;
            var1 = this.startNumber + var1 / var15;
            if (var1 < var8) {
               var1 = var8;
            } else if (var3 != -1L) {
               var1 = Math.min(var1, var8 + var3 - 1L);
            }

            return var1;
         } else {
            var3 = var3 + var8 - 1L;
            long var6 = var8;

            while (var6 <= var3) {
               long var10 = (var3 - var6) / 2L + var6;
               long var16;
               int var5 = (var16 = this.getSegmentTimeUs(var10) - var1) == 0L ? 0 : (var16 < 0L ? -1 : 1);
               if (var5 < 0) {
                  var6 = var10 + 1L;
               } else {
                  if (var5 <= 0) {
                     return var10;
                  }

                  var3 = var10 - 1L;
               }
            }

            if (var6 == var8) {
               var3 = var6;
            }

            return var3;
         }
      }

      public final long getSegmentTimeUs(long var1) {
         List var3 = this.segmentTimeline;
         if (var3 != null) {
            var1 = ((SegmentBase.SegmentTimelineElement)var3.get((int)(var1 - this.startNumber))).startTime - this.presentationTimeOffset;
         } else {
            var1 = (var1 - this.startNumber) * this.duration;
         }

         return Util.scaleLargeTimestamp(var1, 1000000L, this.timescale);
      }

      public abstract RangedUri getSegmentUrl(Representation var1, long var2);

      public boolean isExplicit() {
         boolean var1;
         if (this.segmentTimeline != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   public static final class SegmentList extends SegmentBase.MultiSegmentBase {
      final List<RangedUri> mediaSegments;

      public SegmentList(
         RangedUri var1,
         long var2,
         long var4,
         long var6,
         long var8,
         List<SegmentBase.SegmentTimelineElement> var10,
         long var11,
         List<RangedUri> var13,
         long var14,
         long var16
      ) {
         super(var1, var2, var4, var6, var8, var10, var11, var14, var16);
         this.mediaSegments = var13;
      }

      @Override
      public long getSegmentCount(long var1) {
         return (long)this.mediaSegments.size();
      }

      @Override
      public RangedUri getSegmentUrl(Representation var1, long var2) {
         return this.mediaSegments.get((int)(var2 - this.startNumber));
      }

      @Override
      public boolean isExplicit() {
         return true;
      }
   }

   public static final class SegmentTemplate extends SegmentBase.MultiSegmentBase {
      final long endNumber;
      final UrlTemplate initializationTemplate;
      final UrlTemplate mediaTemplate;

      public SegmentTemplate(
         RangedUri var1,
         long var2,
         long var4,
         long var6,
         long var8,
         long var10,
         List<SegmentBase.SegmentTimelineElement> var12,
         long var13,
         UrlTemplate var15,
         UrlTemplate var16,
         long var17,
         long var19
      ) {
         super(var1, var2, var4, var6, var10, var12, var13, var17, var19);
         this.initializationTemplate = var15;
         this.mediaTemplate = var16;
         this.endNumber = var8;
      }

      @Override
      public RangedUri getInitialization(Representation var1) {
         UrlTemplate var2 = this.initializationTemplate;
         return var2 != null ? new RangedUri(var2.buildUri(var1.format.id, 0L, var1.format.bitrate, 0L), 0L, -1L) : super.getInitialization(var1);
      }

      @Override
      public long getSegmentCount(long var1) {
         if (this.segmentTimeline != null) {
            return (long)this.segmentTimeline.size();
         } else {
            long var3 = this.endNumber;
            if (var3 != -1L) {
               return var3 - this.startNumber + 1L;
            } else {
               return var1 != -9223372036854775807L
                  ? BigIntegerMath.divide(
                        BigInteger.valueOf(var1).multiply(BigInteger.valueOf(this.timescale)),
                        BigInteger.valueOf(this.duration).multiply(BigInteger.valueOf(1000000L)),
                        RoundingMode.CEILING
                     )
                     .longValue()
                  : -1L;
            }
         }
      }

      @Override
      public RangedUri getSegmentUrl(Representation var1, long var2) {
         long var4;
         if (this.segmentTimeline != null) {
            var4 = this.segmentTimeline.get((int)(var2 - this.startNumber)).startTime;
         } else {
            var4 = (var2 - this.startNumber) * this.duration;
         }

         return new RangedUri(this.mediaTemplate.buildUri(var1.format.id, var2, var1.format.bitrate, var4), 0L, -1L);
      }
   }

   public static final class SegmentTimelineElement {
      final long duration;
      final long startTime;

      public SegmentTimelineElement(long var1, long var3) {
         this.startTime = var1;
         this.duration = var3;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            var1 = var1;
            if (this.startTime != var1.startTime || this.duration != var1.duration) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return (int)this.startTime * 31 + (int)this.duration;
      }
   }

   public static class SingleSegmentBase extends SegmentBase {
      final long indexLength;
      final long indexStart;

      public SingleSegmentBase() {
         this(null, 1L, 0L, 0L, 0L);
      }

      public SingleSegmentBase(RangedUri var1, long var2, long var4, long var6, long var8) {
         super(var1, var2, var4);
         this.indexStart = var6;
         this.indexLength = var8;
      }

      public RangedUri getIndex() {
         long var1 = this.indexLength;
         RangedUri var3;
         if (var1 <= 0L) {
            var3 = null;
         } else {
            var3 = new RangedUri(null, this.indexStart, var1);
         }

         return var3;
      }
   }
}
