package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.util.Assertions;

public interface SeekMap {
   long getDurationUs();

   SeekMap.SeekPoints getSeekPoints(long var1);

   boolean isSeekable();

   public static final class SeekPoints {
      public final SeekPoint first;
      public final SeekPoint second;

      public SeekPoints(SeekPoint var1) {
         this(var1, var1);
      }

      public SeekPoints(SeekPoint var1, SeekPoint var2) {
         this.first = (SeekPoint)Assertions.checkNotNull(var1);
         this.second = (SeekPoint)Assertions.checkNotNull(var2);
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            var1 = var1;
            if (!this.first.equals(var1.first) || !this.second.equals(var1.second)) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.first.hashCode() * 31 + this.second.hashCode();
      }

      @Override
      public String toString() {
         String var2 = String.valueOf(this.first);
         String var1;
         if (this.first.equals(this.second)) {
            var1 = "";
         } else {
            String var3 = String.valueOf(this.second);
            StringBuilder var4 = new StringBuilder(String.valueOf(var3).length() + 2);
            var4.append(", ");
            var4.append(var3);
            var1 = var4.toString();
         }

         StringBuilder var5 = new StringBuilder(String.valueOf(var2).length() + 2 + String.valueOf(var1).length());
         var5.append("[");
         var5.append(var2);
         var5.append(var1);
         var5.append("]");
         return var5.toString();
      }
   }

   public static class Unseekable implements SeekMap {
      private final long durationUs;
      private final SeekMap.SeekPoints startSeekPoints;

      public Unseekable(long var1) {
         this(var1, 0L);
      }

      public Unseekable(long var1, long var3) {
         this.durationUs = var1;
         SeekPoint var5;
         if (var3 == 0L) {
            var5 = SeekPoint.START;
         } else {
            var5 = new SeekPoint(0L, var3);
         }

         this.startSeekPoints = new SeekMap.SeekPoints(var5);
      }

      @Override
      public long getDurationUs() {
         return this.durationUs;
      }

      @Override
      public SeekMap.SeekPoints getSeekPoints(long var1) {
         return this.startSeekPoints;
      }

      @Override
      public boolean isSeekable() {
         return false;
      }
   }
}
