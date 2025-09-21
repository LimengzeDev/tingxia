package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Objects;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class SlowMotionData implements Metadata.Entry {
   public static final Creator<SlowMotionData> CREATOR = new Creator<SlowMotionData>() {
      public SlowMotionData createFromParcel(Parcel var1) {
         ArrayList var2 = new ArrayList();
         var1.readList(var2, SlowMotionData.Segment.class.getClassLoader());
         return new SlowMotionData(var2);
      }

      public SlowMotionData[] newArray(int var1) {
         return new SlowMotionData[var1];
      }
   };
   public final List<SlowMotionData.Segment> segments;

   public SlowMotionData(List<SlowMotionData.Segment> var1) {
      this.segments = var1;
      Assertions.checkArgument(doSegmentsOverlap(var1) ^ true);
   }

   private static boolean doSegmentsOverlap(List<SlowMotionData.Segment> var0) {
      if (var0.isEmpty()) {
         return false;
      } else {
         long var2 = ((SlowMotionData.Segment)var0.get(0)).endTimeMs;

         for (int var1 = 1; var1 < var0.size(); var1++) {
            if (((SlowMotionData.Segment)var0.get(var1)).startTimeMs < var2) {
               return true;
            }

            var2 = ((SlowMotionData.Segment)var0.get(var1)).endTimeMs;
         }

         return false;
      }
   }

   public int describeContents() {
      return 0;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         return this.segments.equals(var1.segments);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.segments.hashCode();
   }

   @Override
   public String toString() {
      String var1 = String.valueOf(this.segments);
      StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 21);
      var2.append("SlowMotion: segments=");
      var2.append(var1);
      return var2.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeList(this.segments);
   }

   public static final class Segment implements Parcelable {
      public static final Comparator<SlowMotionData.Segment> BY_START_THEN_END_THEN_DIVISOR = SlowMotionData$Segment$$ExternalSyntheticLambda0.INSTANCE;
      public static final Creator<SlowMotionData.Segment> CREATOR = new Creator<SlowMotionData.Segment>() {
         public SlowMotionData.Segment createFromParcel(Parcel var1) {
            return new SlowMotionData.Segment(var1.readLong(), var1.readLong(), var1.readInt());
         }

         public SlowMotionData.Segment[] newArray(int var1) {
            return new SlowMotionData.Segment[var1];
         }
      };
      public final long endTimeMs;
      public final int speedDivisor;
      public final long startTimeMs;

      public Segment(long var1, long var3, int var5) {
         boolean var6;
         if (var1 < var3) {
            var6 = true;
         } else {
            var6 = false;
         }

         Assertions.checkArgument(var6);
         this.startTimeMs = var1;
         this.endTimeMs = var3;
         this.speedDivisor = var5;
      }

      public int describeContents() {
         return 0;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            var1 = var1;
            if (this.startTimeMs != var1.startTimeMs || this.endTimeMs != var1.endTimeMs || this.speedDivisor != var1.speedDivisor) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return Objects.hashCode(new Object[]{this.startTimeMs, this.endTimeMs, this.speedDivisor});
      }

      @Override
      public String toString() {
         return Util.formatInvariant(
            "Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", new Object[]{this.startTimeMs, this.endTimeMs, this.speedDivisor}
         );
      }

      public void writeToParcel(Parcel var1, int var2) {
         var1.writeLong(this.startTimeMs);
         var1.writeLong(this.endTimeMs);
         var1.writeInt(this.speedDivisor);
      }
   }
}
