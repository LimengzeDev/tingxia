package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.util.List;
import java.util.Map;

// $VF: synthetic class
public final class MediaParserHlsMediaChunkExtractor$$ExternalSyntheticLambda0 implements HlsExtractorFactory {
   public static final MediaParserHlsMediaChunkExtractor$$ExternalSyntheticLambda0 INSTANCE = new MediaParserHlsMediaChunkExtractor$$ExternalSyntheticLambda0();

   @Override
   public final HlsMediaChunkExtractor createExtractor(Uri var1, Format var2, List var3, TimestampAdjuster var4, Map var5, ExtractorInput var6, PlayerId var7) {
      return MediaParserHlsMediaChunkExtractor.lambda$static$0(var1, var2, var3, var4, var5, var6, var7);
   }
}
