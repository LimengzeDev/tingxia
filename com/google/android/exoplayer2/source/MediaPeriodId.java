package com.google.android.exoplayer2.source;

public class MediaPeriodId {
   public final int adGroupIndex;
   public final int adIndexInAdGroup;
   public final int nextAdGroupIndex;
   public final Object periodUid;
   public final long windowSequenceNumber;

   protected MediaPeriodId(MediaPeriodId var1) {
      this.periodUid = var1.periodUid;
      this.adGroupIndex = var1.adGroupIndex;
      this.adIndexInAdGroup = var1.adIndexInAdGroup;
      this.windowSequenceNumber = var1.windowSequenceNumber;
      this.nextAdGroupIndex = var1.nextAdGroupIndex;
   }

   public MediaPeriodId(Object var1) {
      this(var1, -1L);
   }

   public MediaPeriodId(Object var1, int var2, int var3, long var4) {
      this(var1, var2, var3, var4, -1);
   }

   private MediaPeriodId(Object var1, int var2, int var3, long var4, int var6) {
      this.periodUid = var1;
      this.adGroupIndex = var2;
      this.adIndexInAdGroup = var3;
      this.windowSequenceNumber = var4;
      this.nextAdGroupIndex = var6;
   }

   public MediaPeriodId(Object var1, long var2) {
      this(var1, -1, -1, var2, -1);
   }

   public MediaPeriodId(Object var1, long var2, int var4) {
      this(var1, -1, -1, var2, var4);
   }

   public MediaPeriodId copyWithPeriodUid(Object var1) {
      if (this.periodUid.equals(var1)) {
         var1 = this;
      } else {
         var1 = new MediaPeriodId(var1, this.adGroupIndex, this.adIndexInAdGroup, this.windowSequenceNumber, this.nextAdGroupIndex);
      }

      return var1;
   }

   public MediaPeriodId copyWithWindowSequenceNumber(long var1) {
      MediaPeriodId var3;
      if (this.windowSequenceNumber == var1) {
         var3 = this;
      } else {
         var3 = new MediaPeriodId(this.periodUid, this.adGroupIndex, this.adIndexInAdGroup, var1, this.nextAdGroupIndex);
      }

      return var3;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof MediaPeriodId)) {
         return false;
      } else {
         var1 = var1;
         if (!this.periodUid.equals(var1.periodUid)
            || this.adGroupIndex != var1.adGroupIndex
            || this.adIndexInAdGroup != var1.adIndexInAdGroup
            || this.windowSequenceNumber != var1.windowSequenceNumber
            || this.nextAdGroupIndex != var1.nextAdGroupIndex) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public int hashCode() {
      return ((((527 + this.periodUid.hashCode()) * 31 + this.adGroupIndex) * 31 + this.adIndexInAdGroup) * 31 + (int)this.windowSequenceNumber) * 31
         + this.nextAdGroupIndex;
   }

   public boolean isAd() {
      boolean var1;
      if (this.adGroupIndex != -1) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
