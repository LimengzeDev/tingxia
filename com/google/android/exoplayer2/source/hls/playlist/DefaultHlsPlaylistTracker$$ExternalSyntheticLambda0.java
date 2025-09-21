package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.source.hls.HlsDataSourceFactory;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;

// $VF: synthetic class
public final class DefaultHlsPlaylistTracker$$ExternalSyntheticLambda0 implements HlsPlaylistTracker.Factory {
   public static final DefaultHlsPlaylistTracker$$ExternalSyntheticLambda0 INSTANCE = new DefaultHlsPlaylistTracker$$ExternalSyntheticLambda0();

   @Override
   public final HlsPlaylistTracker createTracker(HlsDataSourceFactory var1, LoadErrorHandlingPolicy var2, HlsPlaylistParserFactory var3) {
      return new DefaultHlsPlaylistTracker(var1, var2, var3);
   }
}
