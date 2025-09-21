package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.TrackOutput;
import java.util.List;

// $VF: synthetic class
public final class MediaParserChunkExtractor$$ExternalSyntheticLambda0 implements ChunkExtractor.Factory {
   public static final MediaParserChunkExtractor$$ExternalSyntheticLambda0 INSTANCE = new MediaParserChunkExtractor$$ExternalSyntheticLambda0();

   @Override
   public final ChunkExtractor createProgressiveMediaExtractor(int var1, Format var2, boolean var3, List var4, TrackOutput var5, PlayerId var6) {
      return MediaParserChunkExtractor.lambda$static$0(var1, var2, var3, var4, var5, var6);
   }
}
