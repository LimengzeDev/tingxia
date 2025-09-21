package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.util.List;
import java.util.Map;

@Deprecated
public final class HlsMasterPlaylist extends HlsMultivariantPlaylist {
   @Deprecated
   public HlsMasterPlaylist(
      String var1,
      List<String> var2,
      List<HlsMultivariantPlaylist.Variant> var3,
      List<HlsMultivariantPlaylist.Rendition> var4,
      List<HlsMultivariantPlaylist.Rendition> var5,
      List<HlsMultivariantPlaylist.Rendition> var6,
      List<HlsMultivariantPlaylist.Rendition> var7,
      Format var8,
      List<Format> var9,
      boolean var10,
      Map<String, String> var11,
      List<DrmInitData> var12
   ) {
      super(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }
}
