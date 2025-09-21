package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.upstream.DataReader;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface ProgressiveMediaExtractor {
   void disableSeekingOnMp3Streams();

   long getCurrentInputPosition();

   void init(DataReader var1, Uri var2, Map<String, List<String>> var3, long var4, long var6, ExtractorOutput var8) throws IOException;

   int read(PositionHolder var1) throws IOException;

   void release();

   void seek(long var1, long var3);

   public interface Factory {
      ProgressiveMediaExtractor createProgressiveMediaExtractor(PlayerId var1);
   }
}
