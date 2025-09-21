package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import java.util.List;

public final class FixedTrackSelection extends BaseTrackSelection {
   private final Object data;
   private final int reason;

   public FixedTrackSelection(TrackGroup var1, int var2) {
      this(var1, var2, 0);
   }

   public FixedTrackSelection(TrackGroup var1, int var2, int var3) {
      this(var1, var2, var3, 0, null);
   }

   public FixedTrackSelection(TrackGroup var1, int var2, int var3, int var4, Object var5) {
      super(var1, new int[]{var2}, var3);
      this.reason = var4;
      this.data = var5;
   }

   public int getSelectedIndex() {
      return 0;
   }

   public Object getSelectionData() {
      return this.data;
   }

   public int getSelectionReason() {
      return this.reason;
   }

   public void updateSelectedTrack(long var1, long var3, long var5, List<? extends MediaChunk> var7, MediaChunkIterator[] var8) {
   }
}
