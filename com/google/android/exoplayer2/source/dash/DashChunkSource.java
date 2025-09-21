package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.source.chunk.ChunkSource;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.util.List;

public interface DashChunkSource extends ChunkSource {
   void updateManifest(DashManifest var1, int var2);

   void updateTrackSelection(ExoTrackSelection var1);

   public interface Factory {
      DashChunkSource createDashChunkSource(
         LoaderErrorThrower var1,
         DashManifest var2,
         BaseUrlExclusionList var3,
         int var4,
         int[] var5,
         ExoTrackSelection var6,
         int var7,
         long var8,
         boolean var10,
         List<Format> var11,
         PlayerEmsgHandler.PlayerTrackEmsgHandler var12,
         TransferListener var13,
         PlayerId var14
      );
   }
}
