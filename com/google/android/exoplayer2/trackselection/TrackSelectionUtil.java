package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;

public final class TrackSelectionUtil {
   private TrackSelectionUtil() {
   }

   public static LoadErrorHandlingPolicy.FallbackOptions createFallbackOptions(ExoTrackSelection var0) {
      long var5 = SystemClock.elapsedRealtime();
      int var4 = var0.length();
      int var2 = 0;
      int var3 = 0;

      while (var2 < var4) {
         int var1 = var3;
         if (var0.isBlacklisted(var2, var5)) {
            var1 = var3 + 1;
         }

         var2++;
         var3 = var1;
      }

      return new LoadErrorHandlingPolicy.FallbackOptions(1, 0, var4, var3);
   }

   public static ExoTrackSelection[] createTrackSelectionsForDefinitions(
      ExoTrackSelection$Definition[] var0, TrackSelectionUtil.AdaptiveTrackSelectionFactory var1
   ) {
      ExoTrackSelection[] var5 = new ExoTrackSelection[var0.length];
      int var2 = 0;

      for (boolean var3 = false; var2 < var0.length; var2++) {
         ExoTrackSelection$Definition var4 = var0[var2];
         if (var4 != null) {
            if (var4.tracks.length > 1 && !var3) {
               var5[var2] = var1.createAdaptiveTrackSelection(var4);
               var3 = true;
            } else {
               var5[var2] = new FixedTrackSelection(var4.group, var4.tracks[0], var4.type);
            }
         }
      }

      return var5;
   }

   public static DefaultTrackSelector.Parameters updateParametersWithOverride(
      DefaultTrackSelector.Parameters var0, int var1, TrackGroupArray var2, boolean var3, DefaultTrackSelector.SelectionOverride var4
   ) {
      DefaultTrackSelector.ParametersBuilder var5 = var0.buildUpon().clearSelectionOverrides(var1).setRendererDisabled(var1, var3);
      if (var4 != null) {
         var5.setSelectionOverride(var1, var2, var4);
      }

      return var5.build();
   }

   public interface AdaptiveTrackSelectionFactory {
      ExoTrackSelection createAdaptiveTrackSelection(ExoTrackSelection$Definition var1);
   }
}
