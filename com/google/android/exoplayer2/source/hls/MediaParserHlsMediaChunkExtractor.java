package com.google.android.exoplayer2.source.hls;

import android.media.MediaFormat;
import android.media.MediaParser;
import android.media.MediaParser.OutputConsumer;
import android.media.MediaParser.SeekPoint;
import android.media.MediaParser.SeekableInputReader;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.source.mediaparser.InputReaderAdapterV30;
import com.google.android.exoplayer2.source.mediaparser.MediaParserUtil;
import com.google.android.exoplayer2.source.mediaparser.OutputConsumerAdapterV30;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.io.IOException;

public final class MediaParserHlsMediaChunkExtractor implements HlsMediaChunkExtractor {
   public static final HlsExtractorFactory FACTORY = MediaParserHlsMediaChunkExtractor$$ExternalSyntheticLambda0.INSTANCE;
   private final Format format;
   private final InputReaderAdapterV30 inputReaderAdapter;
   private final MediaParser mediaParser;
   private final ImmutableList<MediaFormat> muxedCaptionMediaFormats;
   private final OutputConsumerAdapterV30 outputConsumerAdapter;
   private final boolean overrideInBandCaptionDeclarations;
   private int pendingSkipBytes;
   private final PlayerId playerId;

   public MediaParserHlsMediaChunkExtractor(
      MediaParser var1, OutputConsumerAdapterV30 var2, Format var3, boolean var4, ImmutableList<MediaFormat> var5, int var6, PlayerId var7
   ) {
      this.mediaParser = var1;
      this.outputConsumerAdapter = var2;
      this.overrideInBandCaptionDeclarations = var4;
      this.muxedCaptionMediaFormats = var5;
      this.format = var3;
      this.playerId = var7;
      this.pendingSkipBytes = var6;
      this.inputReaderAdapter = new InputReaderAdapterV30();
   }

   private static MediaParser createMediaParserInstance(
      OutputConsumer var0, Format var1, boolean var2, ImmutableList<MediaFormat> var3, PlayerId var4, String... var5
   ) {
      int var6 = var5.length;
      Boolean var7 = true;
      MediaParser var8;
      if (var6 == 1) {
         var8 = MediaParser.createByName(var5[0], var0);
      } else {
         var8 = MediaParser.create(var0, var5);
      }

      var8.setParameter("android.media.mediaParser.exposeCaptionFormats", var3);
      var8.setParameter("android.media.mediaParser.overrideInBandCaptionDeclarations", var2);
      var8.setParameter("android.media.mediaparser.inBandCryptoInfo", var7);
      var8.setParameter("android.media.mediaparser.eagerlyExposeTrackType", var7);
      var8.setParameter("android.media.mediaparser.ignoreTimestampOffset", var7);
      var8.setParameter("android.media.mediaparser.ts.ignoreSpliceInfoStream", var7);
      var8.setParameter("android.media.mediaparser.ts.mode", "hls");
      String var9 = var1.codecs;
      if (!TextUtils.isEmpty(var9)) {
         if (!"audio/mp4a-latm".equals(MimeTypes.getAudioMediaMimeType(var9))) {
            var8.setParameter("android.media.mediaparser.ts.ignoreAacStream", var7);
         }

         if (!"video/avc".equals(MimeTypes.getVideoMediaMimeType(var9))) {
            var8.setParameter("android.media.mediaparser.ts.ignoreAvcStream", var7);
         }
      }

      if (Util.SDK_INT >= 31) {
         MediaParserUtil.setLogSessionIdOnMediaParser(var8, var4);
      }

      return var8;
   }

   @Override
   public void init(ExtractorOutput var1) {
      this.outputConsumerAdapter.setExtractorOutput(var1);
   }

   @Override
   public boolean isPackedAudioExtractor() {
      String var2 = this.mediaParser.getParserName();
      boolean var1;
      if (!"android.media.mediaparser.Ac3Parser".equals(var2)
         && !"android.media.mediaparser.Ac4Parser".equals(var2)
         && !"android.media.mediaparser.AdtsParser".equals(var2)
         && !"android.media.mediaparser.Mp3Parser".equals(var2)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public boolean isReusable() {
      String var2 = this.mediaParser.getParserName();
      boolean var1;
      if (!"android.media.mediaparser.FragmentedMp4Parser".equals(var2) && !"android.media.mediaparser.TsParser".equals(var2)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public void onTruncatedSegmentParsed() {
      this.mediaParser.seek(SeekPoint.START);
   }

   @Override
   public boolean read(ExtractorInput var1) throws IOException {
      var1.skipFully(this.pendingSkipBytes);
      this.pendingSkipBytes = 0;
      this.inputReaderAdapter.setDataReader(var1, var1.getLength());
      return this.mediaParser.advance(this.inputReaderAdapter);
   }

   @Override
   public HlsMediaChunkExtractor recreate() {
      Assertions.checkState(this.isReusable() ^ true);
      return new MediaParserHlsMediaChunkExtractor(
         createMediaParserInstance(
            this.outputConsumerAdapter,
            this.format,
            this.overrideInBandCaptionDeclarations,
            this.muxedCaptionMediaFormats,
            this.playerId,
            this.mediaParser.getParserName()
         ),
         this.outputConsumerAdapter,
         this.format,
         this.overrideInBandCaptionDeclarations,
         this.muxedCaptionMediaFormats,
         0,
         this.playerId
      );
   }

   private static final class PeekingInputReader implements SeekableInputReader {
      private final ExtractorInput extractorInput;
      private int totalPeekedBytes;

      private PeekingInputReader(ExtractorInput var1) {
         this.extractorInput = var1;
      }

      public long getLength() {
         return this.extractorInput.getLength();
      }

      public long getPosition() {
         return this.extractorInput.getPeekPosition();
      }

      public int read(byte[] var1, int var2, int var3) throws IOException {
         var2 = this.extractorInput.peek(var1, var2, var3);
         this.totalPeekedBytes += var2;
         return var2;
      }

      public void seekToPosition(long var1) {
         throw new UnsupportedOperationException();
      }
   }
}
