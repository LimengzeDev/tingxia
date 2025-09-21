package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.MediaSource.MediaPeriodId;
import com.google.android.exoplayer2.trackselection.TrackSelector.InvalidationListener;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;

public abstract class TrackSelector {
   private BandwidthMeter bandwidthMeter;
   private InvalidationListener listener;

   protected final BandwidthMeter getBandwidthMeter() {
      return Assertions.checkNotNull(this.bandwidthMeter);
   }

   public TrackSelectionParameters getParameters() {
      return TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT;
   }

   public final void init(InvalidationListener var1, BandwidthMeter var2) {
      this.listener = var1;
      this.bandwidthMeter = var2;
   }

   protected final void invalidate() {
      InvalidationListener var1 = this.listener;
      if (var1 != null) {
         var1.onTrackSelectionsInvalidated();
      }
   }

   public boolean isSetParametersSupported() {
      return false;
   }

   public abstract void onSelectionActivated(Object var1);

   public abstract TrackSelectorResult selectTracks(RendererCapabilities[] var1, TrackGroupArray var2, MediaPeriodId var3, Timeline var4) throws ExoPlaybackException;

   public void setParameters(TrackSelectionParameters var1) {
   }
}
