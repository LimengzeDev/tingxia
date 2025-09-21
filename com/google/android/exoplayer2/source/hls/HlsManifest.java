package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMultivariantPlaylist;

public final class HlsManifest {
   @Deprecated
   public final HlsMasterPlaylist masterPlaylist;
   public final HlsMediaPlaylist mediaPlaylist;
   public final HlsMultivariantPlaylist multivariantPlaylist;

   HlsManifest(HlsMultivariantPlaylist var1, HlsMediaPlaylist var2) {
      this.multivariantPlaylist = var1;
      this.mediaPlaylist = var2;
      this.masterPlaylist = new HlsMasterPlaylist(
         var1.baseUri,
         var1.tags,
         var1.variants,
         var1.videos,
         var1.audios,
         var1.subtitles,
         var1.closedCaptions,
         var1.muxedAudioFormat,
         var1.muxedCaptionFormats,
         var1.hasIndependentSegments,
         var1.variableDefinitions,
         var1.sessionKeyDrmInitData
      );
   }
}
