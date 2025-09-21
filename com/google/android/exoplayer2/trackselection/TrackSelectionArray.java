package com.google.android.exoplayer2.trackselection;

import java.util.Arrays;

public final class TrackSelectionArray {
   private int hashCode;
   public final int length;
   private final TrackSelection[] trackSelections;

   public TrackSelectionArray(TrackSelection... var1) {
      this.trackSelections = var1;
      this.length = var1.length;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         return Arrays.equals((Object[])this.trackSelections, (Object[])var1.trackSelections);
      } else {
         return false;
      }
   }

   public TrackSelection get(int var1) {
      return this.trackSelections[var1];
   }

   public TrackSelection[] getAll() {
      return (TrackSelection[])this.trackSelections.clone();
   }

   @Override
   public int hashCode() {
      if (this.hashCode == 0) {
         this.hashCode = 527 + Arrays.hashCode((Object[])this.trackSelections);
      }

      return this.hashCode;
   }
}
