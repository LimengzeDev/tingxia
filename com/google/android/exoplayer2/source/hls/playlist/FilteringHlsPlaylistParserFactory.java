package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.offline.FilteringManifestParser;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;
import java.util.List;

public final class FilteringHlsPlaylistParserFactory implements HlsPlaylistParserFactory {
   private final HlsPlaylistParserFactory hlsPlaylistParserFactory;
   private final List<StreamKey> streamKeys;

   public FilteringHlsPlaylistParserFactory(HlsPlaylistParserFactory var1, List<StreamKey> var2) {
      this.hlsPlaylistParserFactory = var1;
      this.streamKeys = var2;
   }

   @Override
   public ParsingLoadable$Parser<HlsPlaylist> createPlaylistParser() {
      return new FilteringManifestParser<>(this.hlsPlaylistParserFactory.createPlaylistParser(), this.streamKeys);
   }

   @Override
   public ParsingLoadable$Parser<HlsPlaylist> createPlaylistParser(HlsMultivariantPlaylist var1, HlsMediaPlaylist var2) {
      return new FilteringManifestParser<>(this.hlsPlaylistParserFactory.createPlaylistParser(var1, var2), this.streamKeys);
   }
}
