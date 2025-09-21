package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface HlsExtractorFactory {
   HlsExtractorFactory DEFAULT = new DefaultHlsExtractorFactory();

   HlsMediaChunkExtractor createExtractor(
      Uri var1, Format var2, List<Format> var3, TimestampAdjuster var4, Map<String, List<String>> var5, ExtractorInput var6, PlayerId var7
   ) throws IOException;
}
