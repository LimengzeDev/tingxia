package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection.Definition;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import java.util.List;

public interface ExoTrackSelection extends TrackSelection {
   boolean blacklist(int var1, long var2);

   void disable();

   void enable();

   int evaluateQueueSize(long var1, List<? extends MediaChunk> var3);

   Format getSelectedFormat();

   int getSelectedIndex();

   int getSelectedIndexInTrackGroup();

   Object getSelectionData();

   int getSelectionReason();

   boolean isBlacklisted(int var1, long var2);

   void onDiscontinuity();

   void onPlayWhenReadyChanged(boolean var1);

   void onPlaybackSpeed(float var1);

   void onRebuffer();

   boolean shouldCancelChunkLoad(long var1, Chunk var3, List<? extends MediaChunk> var4);

   void updateSelectedTrack(long var1, long var3, long var5, List<? extends MediaChunk> var7, MediaChunkIterator[] var8);

   public interface Factory {
      ExoTrackSelection[] createTrackSelections(Definition[] var1, BandwidthMeter var2, MediaSource.MediaPeriodId var3, Timeline var4);
   }
}
