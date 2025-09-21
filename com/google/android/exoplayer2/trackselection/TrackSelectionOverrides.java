package com.google.android.exoplayer2.trackselection;

import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Bundleable.Creator;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.primitives.Ints;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class TrackSelectionOverrides implements Bundleable {
   public static final Creator<TrackSelectionOverrides> CREATOR = TrackSelectionOverrides$$ExternalSyntheticLambda0.INSTANCE;
   public static final TrackSelectionOverrides EMPTY = new TrackSelectionOverrides(ImmutableMap.of());
   private static final int FIELD_OVERRIDES = 0;
   private final ImmutableMap<TrackGroup, TrackSelectionOverrides.TrackSelectionOverride> overrides;

   private TrackSelectionOverrides(Map<TrackGroup, TrackSelectionOverrides.TrackSelectionOverride> var1) {
      this.overrides = ImmutableMap.copyOf(var1);
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   public ImmutableList<TrackSelectionOverrides.TrackSelectionOverride> asList() {
      return ImmutableList.copyOf(this.overrides.values());
   }

   public TrackSelectionOverrides.Builder buildUpon() {
      return new TrackSelectionOverrides.Builder(this.overrides);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         return this.overrides.equals(var1.overrides);
      } else {
         return false;
      }
   }

   public TrackSelectionOverrides.TrackSelectionOverride getOverride(TrackGroup var1) {
      return this.overrides.get(var1);
   }

   @Override
   public int hashCode() {
      return this.overrides.hashCode();
   }

   public Bundle toBundle() {
      Bundle var1 = new Bundle();
      var1.putParcelableArrayList(keyForField(0), BundleableUtil.toBundleArrayList(this.overrides.values()));
      return var1;
   }

   public static final class Builder {
      private final HashMap<TrackGroup, TrackSelectionOverrides.TrackSelectionOverride> overrides;

      public Builder() {
         this.overrides = new HashMap<>();
      }

      private Builder(Map<TrackGroup, TrackSelectionOverrides.TrackSelectionOverride> var1) {
         this.overrides = new HashMap<>(var1);
      }

      public TrackSelectionOverrides.Builder addOverride(TrackSelectionOverrides.TrackSelectionOverride var1) {
         this.overrides.put(var1.trackGroup, var1);
         return this;
      }

      public TrackSelectionOverrides build() {
         return new TrackSelectionOverrides(this.overrides);
      }

      public TrackSelectionOverrides.Builder clearOverride(TrackGroup var1) {
         this.overrides.remove(var1);
         return this;
      }

      public TrackSelectionOverrides.Builder clearOverridesOfType(int var1) {
         Iterator var2 = this.overrides.values().iterator();

         while (var2.hasNext()) {
            if (((TrackSelectionOverrides.TrackSelectionOverride)var2.next()).getTrackType() == var1) {
               var2.remove();
            }
         }

         return this;
      }

      public TrackSelectionOverrides.Builder setOverrideForType(TrackSelectionOverrides.TrackSelectionOverride var1) {
         this.clearOverridesOfType(var1.getTrackType());
         this.overrides.put(var1.trackGroup, var1);
         return this;
      }
   }

   public static final class TrackSelectionOverride implements Bundleable {
      public static final Creator<TrackSelectionOverrides.TrackSelectionOverride> CREATOR = TrackSelectionOverrides$TrackSelectionOverride$$ExternalSyntheticLambda0.INSTANCE;
      private static final int FIELD_TRACKS = 1;
      private static final int FIELD_TRACK_GROUP = 0;
      public final TrackGroup trackGroup;
      public final ImmutableList<Integer> trackIndices;

      public TrackSelectionOverride(TrackGroup var1) {
         this.trackGroup = var1;
         ImmutableList.Builder var3 = new ImmutableList.Builder();

         for (int var2 = 0; var2 < var1.length; var2++) {
            var3.add(var2);
         }

         this.trackIndices = var3.build();
      }

      public TrackSelectionOverride(TrackGroup var1, List<Integer> var2) {
         if (var2.isEmpty() || Collections.min(var2) >= 0 && Collections.max(var2) < var1.length) {
            this.trackGroup = var1;
            this.trackIndices = ImmutableList.copyOf(var2);
         } else {
            throw new IndexOutOfBoundsException();
         }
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
            if (!this.trackGroup.equals(var1.trackGroup) || !this.trackIndices.equals(var1.trackIndices)) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      public int getTrackType() {
         return MimeTypes.getTrackType(this.trackGroup.getFormat(0).sampleMimeType);
      }

      @Override
      public int hashCode() {
         return this.trackGroup.hashCode() + this.trackIndices.hashCode() * 31;
      }

      public Bundle toBundle() {
         Bundle var1 = new Bundle();
         var1.putBundle(keyForField(0), this.trackGroup.toBundle());
         var1.putIntArray(keyForField(1), Ints.toArray(this.trackIndices));
         return var1;
      }
   }
}
