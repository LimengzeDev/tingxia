package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.RendererConfiguration;
import com.google.android.exoplayer2.TracksInfo;
import com.google.android.exoplayer2.util.Util;

public final class TrackSelectorResult {
   public final Object info;
   public final int length;
   public final RendererConfiguration[] rendererConfigurations;
   public final ExoTrackSelection[] selections;
   public final TracksInfo tracksInfo;

   public TrackSelectorResult(RendererConfiguration[] var1, ExoTrackSelection[] var2, TracksInfo var3, Object var4) {
      this.rendererConfigurations = var1;
      this.selections = (ExoTrackSelection[])var2.clone();
      this.tracksInfo = var3;
      this.info = var4;
      this.length = var1.length;
   }

   @Deprecated
   public TrackSelectorResult(RendererConfiguration[] var1, ExoTrackSelection[] var2, Object var3) {
      this(var1, var2, TracksInfo.EMPTY, var3);
   }

   public boolean isEquivalent(TrackSelectorResult var1) {
      if (var1 != null && var1.selections.length == this.selections.length) {
         for (int var2 = 0; var2 < this.selections.length; var2++) {
            if (!this.isEquivalent(var1, var2)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public boolean isEquivalent(TrackSelectorResult var1, int var2) {
      boolean var4 = false;
      if (var1 == null) {
         return false;
      } else {
         boolean var3 = var4;
         if (Util.areEqual(this.rendererConfigurations[var2], var1.rendererConfigurations[var2])) {
            var3 = var4;
            if (Util.areEqual(this.selections[var2], var1.selections[var2])) {
               var3 = true;
            }
         }

         return var3;
      }
   }

   public boolean isRendererEnabled(int var1) {
      boolean var2;
      if (this.rendererConfigurations[var1] != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}
