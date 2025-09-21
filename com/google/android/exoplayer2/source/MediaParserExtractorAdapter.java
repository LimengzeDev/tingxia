package com.google.android.exoplayer2.source;

import android.media.MediaParser;
import android.media.MediaParser.SeekPoint;
import android.net.Uri;
import android.util.Pair;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.source.mediaparser.InputReaderAdapterV30;
import com.google.android.exoplayer2.source.mediaparser.MediaParserUtil;
import com.google.android.exoplayer2.source.mediaparser.OutputConsumerAdapterV30;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class MediaParserExtractorAdapter implements ProgressiveMediaExtractor {
   public static final ProgressiveMediaExtractor.Factory FACTORY = MediaParserExtractorAdapter$$ExternalSyntheticLambda0.INSTANCE;
   private final InputReaderAdapterV30 inputReaderAdapter;
   private final MediaParser mediaParser;
   private final OutputConsumerAdapterV30 outputConsumerAdapter;
   private String parserName;

   public MediaParserExtractorAdapter(PlayerId var1) {
      OutputConsumerAdapterV30 var2 = new OutputConsumerAdapterV30();
      this.outputConsumerAdapter = var2;
      this.inputReaderAdapter = new InputReaderAdapterV30();
      MediaParser var4 = MediaParser.create(var2, new String[0]);
      this.mediaParser = var4;
      Boolean var3 = true;
      var4.setParameter("android.media.mediaparser.eagerlyExposeTrackType", var3);
      var4.setParameter("android.media.mediaparser.inBandCryptoInfo", var3);
      var4.setParameter("android.media.mediaparser.includeSupplementalData", var3);
      this.parserName = "android.media.mediaparser.UNKNOWN";
      if (Util.SDK_INT >= 31) {
         MediaParserUtil.setLogSessionIdOnMediaParser(var4, var1);
      }
   }

   @Override
   public void disableSeekingOnMp3Streams() {
      if ("android.media.mediaparser.Mp3Parser".equals(this.parserName)) {
         this.outputConsumerAdapter.disableSeeking();
      }
   }

   @Override
   public long getCurrentInputPosition() {
      return this.inputReaderAdapter.getPosition();
   }

   @Override
   public void init(DataReader var1, Uri var2, Map<String, List<String>> var3, long var4, long var6, ExtractorOutput var8) throws IOException {
      this.outputConsumerAdapter.setExtractorOutput(var8);
      this.inputReaderAdapter.setDataReader(var1, var6);
      this.inputReaderAdapter.setCurrentPosition(var4);
      String var9 = this.mediaParser.getParserName();
      if ("android.media.mediaparser.UNKNOWN".equals(var9)) {
         this.mediaParser.advance(this.inputReaderAdapter);
         String var10 = this.mediaParser.getParserName();
         this.parserName = var10;
         this.outputConsumerAdapter.setSelectedParserName(var10);
      } else if (!var9.equals(this.parserName)) {
         String var11 = this.mediaParser.getParserName();
         this.parserName = var11;
         this.outputConsumerAdapter.setSelectedParserName(var11);
      }
   }

   @Override
   public int read(PositionHolder var1) throws IOException {
      boolean var3 = this.mediaParser.advance(this.inputReaderAdapter);
      var1.position = this.inputReaderAdapter.getAndResetSeekPosition();
      byte var2;
      if (!var3) {
         var2 = -1;
      } else if (var1.position != -1L) {
         var2 = 1;
      } else {
         var2 = 0;
      }

      return var2;
   }

   @Override
   public void release() {
      this.mediaParser.release();
   }

   @Override
   public void seek(long var1, long var3) {
      this.inputReaderAdapter.setCurrentPosition(var1);
      Pair var5 = this.outputConsumerAdapter.getSeekPoints(var3);
      MediaParser var6 = this.mediaParser;
      Object var7;
      if (((SeekPoint)var5.second).position == var1) {
         var7 = var5.second;
      } else {
         var7 = var5.first;
      }

      var6.seek((SeekPoint)var7);
   }
}
