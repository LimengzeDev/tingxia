package com.google.android.exoplayer2.extractor;

import android.net.Uri;
import java.util.List;
import java.util.Map;

public interface ExtractorsFactory {
   ExtractorsFactory EMPTY = ExtractorsFactory$$ExternalSyntheticLambda0.INSTANCE;

   Extractor[] createExtractors();

   Extractor[] createExtractors(Uri var1, Map<String, List<String>> var2);
}
