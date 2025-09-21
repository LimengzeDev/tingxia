package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;

public final class DefaultHlsPlaylistParserFactory implements HlsPlaylistParserFactory {
   @Override
   public ParsingLoadable$Parser<HlsPlaylist> createPlaylistParser() {
      return new HlsPlaylistParser();
   }

   @Override
   public ParsingLoadable$Parser<HlsPlaylist> createPlaylistParser(HlsMultivariantPlaylist var1, HlsMediaPlaylist var2) {
      return new HlsPlaylistParser(var1, var2);
   }
}
