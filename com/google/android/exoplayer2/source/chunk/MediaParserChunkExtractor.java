package com.google.android.exoplayer2.source.chunk;

import android.media.MediaParser;
import android.media.MediaParser.SeekMap;
import android.media.MediaParser.SeekPoint;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.mediaparser.InputReaderAdapterV30;
import com.google.android.exoplayer2.source.mediaparser.MediaParserUtil;
import com.google.android.exoplayer2.source.mediaparser.OutputConsumerAdapterV30;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class MediaParserChunkExtractor implements ChunkExtractor {
   public static final ChunkExtractor.Factory FACTORY = MediaParserChunkExtractor$$ExternalSyntheticLambda0.INSTANCE;
   private static final String TAG = "MediaPrsrChunkExtractor";
   private final DummyTrackOutput dummyTrackOutput;
   private final InputReaderAdapterV30 inputReaderAdapter;
   private final MediaParser mediaParser;
   private final OutputConsumerAdapterV30 outputConsumerAdapter;
   private long pendingSeekUs;
   private Format[] sampleFormats;
   private ChunkExtractor.TrackOutputProvider trackOutputProvider;
   private final MediaParserChunkExtractor.TrackOutputProviderAdapter trackOutputProviderAdapter;

   public MediaParserChunkExtractor(int var1, Format var2, List<Format> var3, PlayerId var4) {
      Boolean var5 = true;
      OutputConsumerAdapterV30 var6 = new OutputConsumerAdapterV30(var2, var1, true);
      this.outputConsumerAdapter = var6;
      this.inputReaderAdapter = new InputReaderAdapterV30();
      String var8;
      if (MimeTypes.isMatroska((String)Assertions.checkNotNull(var2.containerMimeType))) {
         var8 = "android.media.mediaparser.MatroskaParser";
      } else {
         var8 = "android.media.mediaparser.FragmentedMp4Parser";
      }

      var6.setSelectedParserName(var8);
      MediaParser var9 = MediaParser.createByName(var8, var6);
      this.mediaParser = var9;
      var9.setParameter("android.media.mediaparser.matroska.disableCuesSeeking", var5);
      var9.setParameter("android.media.mediaparser.inBandCryptoInfo", var5);
      var9.setParameter("android.media.mediaparser.includeSupplementalData", var5);
      var9.setParameter("android.media.mediaparser.eagerlyExposeTrackType", var5);
      var9.setParameter("android.media.mediaparser.exposeDummySeekMap", var5);
      var9.setParameter("android.media.mediaParser.exposeChunkIndexAsMediaFormat", var5);
      var9.setParameter("android.media.mediaParser.overrideInBandCaptionDeclarations", var5);
      ArrayList var10 = new ArrayList();

      for (int var7 = 0; var7 < var3.size(); var7++) {
         var10.add(MediaParserUtil.toCaptionsMediaFormat((Format)var3.get(var7)));
      }

      this.mediaParser.setParameter("android.media.mediaParser.exposeCaptionFormats", var10);
      if (Util.SDK_INT >= 31) {
         MediaParserUtil.setLogSessionIdOnMediaParser(this.mediaParser, var4);
      }

      this.outputConsumerAdapter.setMuxedCaptionFormats(var3);
      this.trackOutputProviderAdapter = new MediaParserChunkExtractor.TrackOutputProviderAdapter(this);
      this.dummyTrackOutput = new DummyTrackOutput();
      this.pendingSeekUs = -9223372036854775807L;
   }

   private void maybeExecutePendingSeek() {
      SeekMap var3 = this.outputConsumerAdapter.getDummySeekMap();
      long var1 = this.pendingSeekUs;
      if (var1 != -9223372036854775807L && var3 != null) {
         this.mediaParser.seek((SeekPoint)var3.getSeekPoints(var1).first);
         this.pendingSeekUs = -9223372036854775807L;
      }
   }

   @Override
   public ChunkIndex getChunkIndex() {
      return this.outputConsumerAdapter.getChunkIndex();
   }

   @Override
   public Format[] getSampleFormats() {
      return this.sampleFormats;
   }

   @Override
   public void init(ChunkExtractor.TrackOutputProvider var1, long var2, long var4) {
      this.trackOutputProvider = var1;
      this.outputConsumerAdapter.setSampleTimestampUpperLimitFilterUs(var4);
      this.outputConsumerAdapter.setExtractorOutput(this.trackOutputProviderAdapter);
      this.pendingSeekUs = var2;
   }

   @Override
   public boolean read(ExtractorInput var1) throws IOException {
      this.maybeExecutePendingSeek();
      this.inputReaderAdapter.setDataReader(var1, var1.getLength());
      return this.mediaParser.advance(this.inputReaderAdapter);
   }

   @Override
   public void release() {
      this.mediaParser.release();
   }

   private class TrackOutputProviderAdapter implements ExtractorOutput {
      final MediaParserChunkExtractor this$0;

      private TrackOutputProviderAdapter(MediaParserChunkExtractor var1) {
         this.this$0 = var1;
      }

      @Override
      public void endTracks() {
         MediaParserChunkExtractor var1 = this.this$0;
         var1.sampleFormats = var1.outputConsumerAdapter.getSampleFormats();
      }

      @Override
      public void seekMap(com.google.android.exoplayer2.extractor.SeekMap var1) {
      }

      @Override
      public TrackOutput track(int var1, int var2) {
         Object var3;
         if (this.this$0.trackOutputProvider != null) {
            var3 = this.this$0.trackOutputProvider.track(var1, var2);
         } else {
            var3 = this.this$0.dummyTrackOutput;
         }

         return (TrackOutput)var3;
      }
   }
}
