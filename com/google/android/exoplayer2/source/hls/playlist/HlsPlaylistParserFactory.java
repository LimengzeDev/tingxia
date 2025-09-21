package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;

public interface HlsPlaylistParserFactory {
   ParsingLoadable$Parser<HlsPlaylist> createPlaylistParser();

   ParsingLoadable$Parser<HlsPlaylist> createPlaylistParser(HlsMultivariantPlaylist var1, HlsMediaPlaylist var2);
}
