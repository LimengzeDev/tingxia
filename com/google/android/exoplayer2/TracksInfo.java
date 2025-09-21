package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Booleans;
import java.util.Arrays;
import java.util.List;

public final class TracksInfo implements Bundleable {
   public static final Bundleable.Creator<TracksInfo> CREATOR = TracksInfo$$ExternalSyntheticLambda0.INSTANCE;
   public static final TracksInfo EMPTY = new TracksInfo(ImmutableList.of());
   private static final int FIELD_TRACK_GROUP_INFOS = 0;
   private final ImmutableList<TracksInfo.TrackGroupInfo> trackGroupInfos;

   public TracksInfo(List<TracksInfo.TrackGroupInfo> var1) {
      this.trackGroupInfos = ImmutableList.copyOf(var1);
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         return this.trackGroupInfos.equals(var1.trackGroupInfos);
      } else {
         return false;
      }
   }

   public ImmutableList<TracksInfo.TrackGroupInfo> getTrackGroupInfos() {
      return this.trackGroupInfos;
   }

   @Override
   public int hashCode() {
      return this.trackGroupInfos.hashCode();
   }

   public boolean isTypeSelected(int var1) {
      for (int var2 = 0; var2 < this.trackGroupInfos.size(); var2++) {
         TracksInfo.TrackGroupInfo var3 = (TracksInfo.TrackGroupInfo)this.trackGroupInfos.get(var2);
         if (var3.isSelected() && var3.getTrackType() == var1) {
            return true;
         }
      }

      return false;
   }

   public boolean isTypeSupportedOrEmpty(int var1) {
      return this.isTypeSupportedOrEmpty(var1, false);
   }

   public boolean isTypeSupportedOrEmpty(int var1, boolean var2) {
      int var3 = 0;

      boolean var4;
      for (var4 = true; var3 < this.trackGroupInfos.size(); var3++) {
         if (((TracksInfo.TrackGroupInfo)this.trackGroupInfos.get(var3)).trackType == var1) {
            if (((TracksInfo.TrackGroupInfo)this.trackGroupInfos.get(var3)).isSupported(var2)) {
               return true;
            }

            var4 = false;
         }
      }

      return var4;
   }

   @Override
   public Bundle toBundle() {
      Bundle var1 = new Bundle();
      var1.putParcelableArrayList(keyForField(0), BundleableUtil.toBundleArrayList(this.trackGroupInfos));
      return var1;
   }

   public static final class TrackGroupInfo implements Bundleable {
      public static final Bundleable.Creator<TracksInfo.TrackGroupInfo> CREATOR = TracksInfo$TrackGroupInfo$$ExternalSyntheticLambda0.INSTANCE;
      private static final int FIELD_TRACK_GROUP = 0;
      private static final int FIELD_TRACK_SELECTED = 3;
      private static final int FIELD_TRACK_SUPPORT = 1;
      private static final int FIELD_TRACK_TYPE = 2;
      private final TrackGroup trackGroup;
      private final boolean[] trackSelected;
      private final int[] trackSupport;
      private final int trackType;

      public TrackGroupInfo(TrackGroup var1, int[] var2, int var3, boolean[] var4) {
         int var5 = var1.length;
         boolean var6;
         if (var5 == var2.length && var5 == var4.length) {
            var6 = true;
         } else {
            var6 = false;
         }

         Assertions.checkArgument(var6);
         this.trackGroup = var1;
         this.trackSupport = (int[])var2.clone();
         this.trackType = var3;
         this.trackSelected = (boolean[])var4.clone();
      }

      private static String keyForField(int var0) {
         return Integer.toString(var0, 36);
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            var1 = var1;
            if (this.trackType != var1.trackType
               || !this.trackGroup.equals(var1.trackGroup)
               || !Arrays.equals(this.trackSupport, var1.trackSupport)
               || !Arrays.equals(this.trackSelected, var1.trackSelected)) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      public TrackGroup getTrackGroup() {
         return this.trackGroup;
      }

      public int getTrackSupport(int var1) {
         return this.trackSupport[var1];
      }

      public int getTrackType() {
         return this.trackType;
      }

      @Override
      public int hashCode() {
         return ((this.trackGroup.hashCode() * 31 + Arrays.hashCode(this.trackSupport)) * 31 + this.trackType) * 31 + Arrays.hashCode(this.trackSelected);
      }

      public boolean isSelected() {
         return Booleans.contains(this.trackSelected, true);
      }

      public boolean isSupported() {
         return this.isSupported(false);
      }

      public boolean isSupported(boolean var1) {
         for (int var2 = 0; var2 < this.trackSupport.length; var2++) {
            if (this.isTrackSupported(var2, var1)) {
               return true;
            }
         }

         return false;
      }

      public boolean isTrackSelected(int var1) {
         return this.trackSelected[var1];
      }

      public boolean isTrackSupported(int var1) {
         return this.isTrackSupported(var1, false);
      }

      public boolean isTrackSupported(int var1, boolean var2) {
         int[] var3 = this.trackSupport;
         if (var3[var1] == 4 || var2 && var3[var1] == 3) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public Bundle toBundle() {
         Bundle var1 = new Bundle();
         var1.putBundle(keyForField(0), this.trackGroup.toBundle());
         var1.putIntArray(keyForField(1), this.trackSupport);
         var1.putInt(keyForField(2), this.trackType);
         var1.putBooleanArray(keyForField(3), this.trackSelected);
         return var1;
      }
   }
}
