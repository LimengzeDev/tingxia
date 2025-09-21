package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import java.io.IOException;

public interface HlsMediaChunkExtractor {
   void init(ExtractorOutput var1);

   boolean isPackedAudioExtractor();

   boolean isReusable();

   void onTruncatedSegmentParsed();

   boolean read(ExtractorInput var1) throws IOException;

   HlsMediaChunkExtractor recreate();
}
