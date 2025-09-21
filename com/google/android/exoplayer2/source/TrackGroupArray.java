package com.google.android.exoplayer2.source;

import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.common.collect.ImmutableList;

public final class TrackGroupArray implements Bundleable {
   public static final Bundleable.Creator<TrackGroupArray> CREATOR = TrackGroupArray$$ExternalSyntheticLambda0.INSTANCE;
   public static final TrackGroupArray EMPTY = new TrackGroupArray();
   private static final int FIELD_TRACK_GROUPS = 0;
   private static final String TAG = "TrackGroupArray";
   private int hashCode;
   public final int length;
   private final ImmutableList<TrackGroup> trackGroups;

   public TrackGroupArray(TrackGroup... var1) {
      this.trackGroups = ImmutableList.copyOf(var1);
      this.length = var1.length;
      this.verifyCorrectness();
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   private void verifyCorrectness() {
      int var1 = 0;

      while (var1 < this.trackGroups.size()) {
         int var2 = var1 + 1;

         for (int var3 = var2; var3 < this.trackGroups.size(); var3++) {
            if (((TrackGroup)this.trackGroups.get(var1)).equals(this.trackGroups.get(var3))) {
               Log.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
            }
         }

         var1 = var2;
      }
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.length != var1.length || !this.trackGroups.equals(var1.trackGroups)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public TrackGroup get(int var1) {
      return (TrackGroup)this.trackGroups.get(var1);
   }

   @Override
   public int hashCode() {
      if (this.hashCode == 0) {
         this.hashCode = this.trackGroups.hashCode();
      }

      return this.hashCode;
   }

   public int indexOf(TrackGroup var1) {
      int var2 = this.trackGroups.indexOf(var1);
      if (var2 < 0) {
         var2 = -1;
      }

      return var2;
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.length == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public Bundle toBundle() {
      Bundle var1 = new Bundle();
      var1.putParcelableArrayList(keyForField(0), BundleableUtil.toBundleArrayList(this.trackGroups));
      return var1;
   }
}
