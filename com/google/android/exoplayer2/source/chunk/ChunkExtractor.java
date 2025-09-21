package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import java.io.IOException;
import java.util.List;

public interface ChunkExtractor {
   ChunkIndex getChunkIndex();

   Format[] getSampleFormats();

   void init(ChunkExtractor.TrackOutputProvider var1, long var2, long var4);

   boolean read(ExtractorInput var1) throws IOException;

   void release();

   public interface Factory {
      ChunkExtractor createProgressiveMediaExtractor(int var1, Format var2, boolean var3, List<Format> var4, TrackOutput var5, PlayerId var6);
   }

   public interface TrackOutputProvider {
      TrackOutput track(int var1, int var2);
   }
}
