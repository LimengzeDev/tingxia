package com.google.android.exoplayer2.extractor;

public final class SeekPoint {
   public static final SeekPoint START = new SeekPoint(0L, 0L);
   public final long position;
   public final long timeUs;

   public SeekPoint(long var1, long var3) {
      this.timeUs = var1;
      this.position = var3;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.timeUs != var1.timeUs || this.position != var1.position) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return (int)this.timeUs * 31 + (int)this.position;
   }

   @Override
   public String toString() {
      long var1 = this.timeUs;
      long var3 = this.position;
      StringBuilder var5 = new StringBuilder(60);
      var5.append("[timeUs=");
      var5.append(var1);
      var5.append(", position=");
      var5.append(var3);
      var5.append("]");
      return var5.toString();
   }
}
