package com.google.android.exoplayer2.source.mediaparser;

import android.media.MediaFormat;
import android.media.DrmInitData.SchemeInitData;
import android.media.MediaCodec.CryptoInfo;
import android.media.MediaParser.InputReader;
import android.media.MediaParser.OutputConsumer;
import android.media.MediaParser.SeekMap;
import android.media.MediaParser.SeekPoint;
import android.media.MediaParser.TrackData;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.DummyExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class OutputConsumerAdapterV30 implements OutputConsumer {
   private static final String MEDIA_FORMAT_KEY_CHUNK_INDEX_DURATIONS = "chunk-index-long-us-durations";
   private static final String MEDIA_FORMAT_KEY_CHUNK_INDEX_OFFSETS = "chunk-index-long-offsets";
   private static final String MEDIA_FORMAT_KEY_CHUNK_INDEX_SIZES = "chunk-index-int-sizes";
   private static final String MEDIA_FORMAT_KEY_CHUNK_INDEX_TIMES = "chunk-index-long-us-times";
   private static final String MEDIA_FORMAT_KEY_TRACK_TYPE = "track-type-string";
   private static final Pattern REGEX_CRYPTO_INFO_PATTERN = Pattern.compile("pattern \\(encrypt: (\\d+), skip: (\\d+)\\)");
   private static final Pair<SeekPoint, SeekPoint> SEEK_POINT_PAIR_START = Pair.create(SeekPoint.START, SeekPoint.START);
   private static final String TAG = "OConsumerAdapterV30";
   private String containerMimeType;
   private SeekMap dummySeekMap;
   private final boolean expectDummySeekMap;
   private ExtractorOutput extractorOutput;
   private ChunkIndex lastChunkIndex;
   private final ArrayList<TrackOutput.CryptoData> lastOutputCryptoDatas;
   private final ArrayList<CryptoInfo> lastReceivedCryptoInfos;
   private SeekMap lastSeekMap;
   private List<Format> muxedCaptionFormats;
   private int primaryTrackIndex;
   private final Format primaryTrackManifestFormat;
   private final int primaryTrackType;
   private long sampleTimestampUpperLimitFilterUs;
   private final OutputConsumerAdapterV30.DataReaderAdapter scratchDataReaderAdapter;
   private boolean seekingDisabled;
   private TimestampAdjuster timestampAdjuster;
   private final ArrayList<Format> trackFormats;
   private final ArrayList<TrackOutput> trackOutputs;
   private boolean tracksEnded;
   private boolean tracksFoundCalled;

   public OutputConsumerAdapterV30() {
      this(null, -2, false);
   }

   public OutputConsumerAdapterV30(Format var1, int var2, boolean var3) {
      this.expectDummySeekMap = var3;
      this.primaryTrackManifestFormat = var1;
      this.primaryTrackType = var2;
      this.trackOutputs = new ArrayList<>();
      this.trackFormats = new ArrayList<>();
      this.lastReceivedCryptoInfos = new ArrayList<>();
      this.lastOutputCryptoDatas = new ArrayList<>();
      this.scratchDataReaderAdapter = new OutputConsumerAdapterV30.DataReaderAdapter();
      this.extractorOutput = new DummyExtractorOutput();
      this.sampleTimestampUpperLimitFilterUs = -9223372036854775807L;
      this.muxedCaptionFormats = ImmutableList.of();
   }

   private void ensureSpaceForTrackIndex(int var1) {
      for (int var2 = this.trackOutputs.size(); var2 <= var1; var2++) {
         this.trackOutputs.add(null);
         this.trackFormats.add(null);
         this.lastReceivedCryptoInfos.add(null);
         this.lastOutputCryptoDatas.add(null);
      }
   }

   private static byte[] getArray(ByteBuffer var0) {
      byte[] var1 = new byte[var0.remaining()];
      var0.get(var1);
      return var1;
   }

   private static ColorInfo getColorInfo(MediaFormat var0) {
      ByteBuffer var4 = var0.getByteBuffer("hdr-static-info");
      byte[] var5;
      if (var4 != null) {
         var5 = getArray(var4);
      } else {
         var5 = null;
      }

      int var2 = var0.getInteger("color-transfer", -1);
      int var3 = var0.getInteger("color-range", -1);
      int var1 = var0.getInteger("color-standard", -1);
      return var5 == null && var2 == -1 && var3 == -1 && var1 == -1 ? null : new ColorInfo(var1, var3, var2, var5);
   }

   private static int getFlag(MediaFormat var0, String var1, int var2) {
      if (var0.getInteger(var1, 0) == 0) {
         var2 = 0;
      }

      return var2;
   }

   private static List<byte[]> getInitializationData(MediaFormat var0) {
      ArrayList var2 = new ArrayList();
      int var1 = 0;

      while (true) {
         StringBuilder var3 = new StringBuilder(15);
         var3.append("csd-");
         var3.append(var1);
         ByteBuffer var4 = var0.getByteBuffer(var3.toString());
         if (var4 == null) {
            return var2;
         }

         var2.add(getArray(var4));
         var1++;
      }
   }

   private static String getMimeType(String var0) {
      var0.hashCode();
      int var2 = var0.hashCode();
      byte var1 = -1;
      switch (var2) {
         case -2063506020:
            if (var0.equals("android.media.mediaparser.Mp4Parser")) {
               var1 = 0;
            }
            break;
         case -1870824006:
            if (var0.equals("android.media.mediaparser.OggParser")) {
               var1 = 1;
            }
            break;
         case -1566427438:
            if (var0.equals("android.media.mediaparser.TsParser")) {
               var1 = 2;
            }
            break;
         case -900207883:
            if (var0.equals("android.media.mediaparser.AdtsParser")) {
               var1 = 3;
            }
            break;
         case -589864617:
            if (var0.equals("android.media.mediaparser.WavParser")) {
               var1 = 4;
            }
            break;
         case 52265814:
            if (var0.equals("android.media.mediaparser.PsParser")) {
               var1 = 5;
            }
            break;
         case 116768877:
            if (var0.equals("android.media.mediaparser.FragmentedMp4Parser")) {
               var1 = 6;
            }
            break;
         case 376876796:
            if (var0.equals("android.media.mediaparser.Ac3Parser")) {
               var1 = 7;
            }
            break;
         case 703268017:
            if (var0.equals("android.media.mediaparser.AmrParser")) {
               var1 = 8;
            }
            break;
         case 768643067:
            if (var0.equals("android.media.mediaparser.FlacParser")) {
               var1 = 9;
            }
            break;
         case 965962719:
            if (var0.equals("android.media.mediaparser.MatroskaParser")) {
               var1 = 10;
            }
            break;
         case 1264380477:
            if (var0.equals("android.media.mediaparser.Ac4Parser")) {
               var1 = 11;
            }
            break;
         case 1343957595:
            if (var0.equals("android.media.mediaparser.Mp3Parser")) {
               var1 = 12;
            }
            break;
         case 2063134683:
            if (var0.equals("android.media.mediaparser.FlvParser")) {
               var1 = 13;
            }
      }

      switch (var1) {
         case 0:
         case 6:
            return "video/mp4";
         case 1:
            return "audio/ogg";
         case 2:
            return "video/mp2t";
         case 3:
            return "audio/mp4a-latm";
         case 4:
            return "audio/raw";
         case 5:
            return "video/mp2p";
         case 7:
            return "audio/ac3";
         case 8:
            return "audio/amr";
         case 9:
            return "audio/flac";
         case 10:
            return "video/webm";
         case 11:
            return "audio/ac4";
         case 12:
            return "audio/mpeg";
         case 13:
            return "video/x-flv";
         default:
            var0 = String.valueOf(var0);
            if (var0.length() != 0) {
               var0 = "Illegal parser name: ".concat(var0);
            } else {
               var0 = new String("Illegal parser name: ");
            }

            throw new IllegalArgumentException(var0);
      }
   }

   private static int getSelectionFlags(MediaFormat var0) {
      int var2 = getFlag(var0, "is-autoselect", 4);
      int var1 = getFlag(var0, "is-default", 1);
      return getFlag(var0, "is-forced-subtitle", 2) | var2 | 0 | var1;
   }

   private void maybeEndTracks() {
      if (this.tracksFoundCalled && !this.tracksEnded) {
         int var2 = this.trackOutputs.size();

         for (int var1 = 0; var1 < var2; var1++) {
            if (this.trackOutputs.get(var1) == null) {
               return;
            }
         }

         this.extractorOutput.endTracks();
         this.tracksEnded = true;
      }
   }

   private boolean maybeObtainChunkIndex(MediaFormat var1) {
      ByteBuffer var2 = var1.getByteBuffer("chunk-index-int-sizes");
      if (var2 == null) {
         return false;
      } else {
         IntBuffer var3 = var2.asIntBuffer();
         LongBuffer var4 = ((ByteBuffer)Assertions.checkNotNull(var1.getByteBuffer("chunk-index-long-offsets"))).asLongBuffer();
         LongBuffer var11 = ((ByteBuffer)Assertions.checkNotNull(var1.getByteBuffer("chunk-index-long-us-durations"))).asLongBuffer();
         LongBuffer var7 = ((ByteBuffer)Assertions.checkNotNull(var1.getByteBuffer("chunk-index-long-us-times"))).asLongBuffer();
         int[] var8 = new int[var3.remaining()];
         long[] var9 = new long[var4.remaining()];
         long[] var5 = new long[var11.remaining()];
         long[] var6 = new long[var7.remaining()];
         var3.get(var8);
         var4.get(var9);
         var11.get(var5);
         var7.get(var6);
         ChunkIndex var10 = new ChunkIndex(var8, var9, var5, var6);
         this.lastChunkIndex = var10;
         this.extractorOutput.seekMap(var10);
         return true;
      }
   }

   private TrackOutput.CryptoData toExoPlayerCryptoData(int var1, CryptoInfo var2) {
      if (var2 == null) {
         return null;
      } else {
         TrackOutput.CryptoData var10;
         if (this.lastReceivedCryptoInfos.get(var1) == var2) {
            var10 = (TrackOutput.CryptoData)Assertions.checkNotNull(this.lastOutputCryptoDatas.get(var1));
         } else {
            int var4 = 0;

            int var3;
            label19: {
               int var5;
               try {
                  Matcher var11 = REGEX_CRYPTO_INFO_PATTERN.matcher(var2.toString());
                  var11.find();
                  var5 = Integer.parseInt((String)Util.castNonNull(var11.group(1)));
                  var3 = Integer.parseInt((String)Util.castNonNull(var11.group(2)));
               } catch (RuntimeException var9) {
                  String var6 = String.valueOf(var2);
                  StringBuilder var7 = new StringBuilder(String.valueOf(var6).length() + 43);
                  var7.append("Unexpected error while parsing CryptoInfo: ");
                  var7.append(var6);
                  Log.e("OConsumerAdapterV30", var7.toString(), var9);
                  var3 = 0;
                  break label19;
               }

               var4 = var5;
            }

            TrackOutput.CryptoData var12 = new TrackOutput.CryptoData(var2.mode, var2.key, var4, var3);
            this.lastReceivedCryptoInfos.set(var1, var2);
            this.lastOutputCryptoDatas.set(var1, var12);
            var10 = var12;
         }

         return var10;
      }
   }

   private static DrmInitData toExoPlayerDrmInitData(String var0, android.media.DrmInitData var1) {
      if (var1 == null) {
         return null;
      } else {
         int var3 = var1.getSchemeInitDataCount();
         DrmInitData.SchemeData[] var5 = new DrmInitData.SchemeData[var3];

         for (int var2 = 0; var2 < var3; var2++) {
            SchemeInitData var4 = var1.getSchemeInitDataAt(var2);
            var5[var2] = new DrmInitData.SchemeData(var4.uuid, var4.mimeType, var4.data);
         }

         return new DrmInitData(var0, var5);
      }
   }

   private Format toExoPlayerFormat(TrackData var1) {
      MediaFormat var5 = var1.mediaFormat;
      String var4 = var5.getString("mime");
      int var3 = var5.getInteger("caption-service-number", -1);
      Format.Builder var6 = new Format.Builder()
         .setDrmInitData(toExoPlayerDrmInitData(var5.getString("crypto-mode-fourcc"), var1.drmInitData))
         .setContainerMimeType(this.containerMimeType)
         .setPeakBitrate(var5.getInteger("bitrate", -1))
         .setChannelCount(var5.getInteger("channel-count", -1))
         .setColorInfo(getColorInfo(var5))
         .setSampleMimeType(var4)
         .setCodecs(var5.getString("codecs-string"))
         .setFrameRate(var5.getFloat("frame-rate", -1.0F))
         .setWidth(var5.getInteger("width", -1))
         .setHeight(var5.getInteger("height", -1))
         .setInitializationData(getInitializationData(var5))
         .setLanguage(var5.getString("language"))
         .setMaxInputSize(var5.getInteger("max-input-size", -1))
         .setPcmEncoding(var5.getInteger("exo-pcm-encoding", -1));
      int var2 = 0;

      for (var7 = var6.setRotationDegrees(var5.getInteger("rotation-degrees", 0))
            .setSampleRate(var5.getInteger("sample-rate", -1))
            .setSelectionFlags(getSelectionFlags(var5))
            .setEncoderDelay(var5.getInteger("encoder-delay", 0))
            .setEncoderPadding(var5.getInteger("encoder-padding", 0))
            .setPixelWidthHeightRatio(var5.getFloat("pixel-width-height-ratio-float", 1.0F))
            .setSubsampleOffsetUs(var5.getLong("subsample-offset-us-long", Long.MAX_VALUE))
            .setAccessibilityChannel(var3);
         var2 < this.muxedCaptionFormats.size();
         var2++
      ) {
         Format var8 = this.muxedCaptionFormats.get(var2);
         if (Util.areEqual(var8.sampleMimeType, var4) && var8.accessibilityChannel == var3) {
            var7.setLanguage(var8.language).setRoleFlags(var8.roleFlags).setSelectionFlags(var8.selectionFlags).setLabel(var8.label).setMetadata(var8.metadata);
            break;
         }
      }

      return var7.build();
   }

   private static int toTrackTypeConstant(String var0) {
      if (var0 == null) {
         return -1;
      } else {
         byte var1;
         label40: {
            var0.hashCode();
            switch (var0.hashCode()) {
               case -450004177:
                  if (var0.equals("metadata")) {
                     var1 = 0;
                     break label40;
                  }
                  break;
               case -284840886:
                  if (var0.equals("unknown")) {
                     var1 = 1;
                     break label40;
                  }
                  break;
               case 3556653:
                  if (var0.equals("text")) {
                     var1 = 2;
                     break label40;
                  }
                  break;
               case 93166550:
                  if (var0.equals("audio")) {
                     var1 = 3;
                     break label40;
                  }
                  break;
               case 112202875:
                  if (var0.equals("video")) {
                     var1 = 4;
                     break label40;
                  }
            }

            var1 = -1;
         }

         switch (var1) {
            case 0:
               return 5;
            case 1:
               return -1;
            case 2:
               return 3;
            case 3:
               return 1;
            case 4:
               return 2;
            default:
               return MimeTypes.getTrackType(var0);
         }
      }
   }

   public void disableSeeking() {
      this.seekingDisabled = true;
   }

   public ChunkIndex getChunkIndex() {
      return this.lastChunkIndex;
   }

   public SeekMap getDummySeekMap() {
      return this.dummySeekMap;
   }

   public Format[] getSampleFormats() {
      if (!this.tracksFoundCalled) {
         return null;
      } else {
         Format[] var2 = new Format[this.trackFormats.size()];

         for (int var1 = 0; var1 < this.trackFormats.size(); var1++) {
            var2[var1] = (Format)Assertions.checkNotNull(this.trackFormats.get(var1));
         }

         return var2;
      }
   }

   public Pair<SeekPoint, SeekPoint> getSeekPoints(long var1) {
      SeekMap var3 = this.lastSeekMap;
      Pair var4;
      if (var3 != null) {
         var4 = var3.getSeekPoints(var1);
      } else {
         var4 = SEEK_POINT_PAIR_START;
      }

      return var4;
   }

   public void onSampleCompleted(int var1, long var2, int var4, int var5, int var6, CryptoInfo var7) {
      long var8 = this.sampleTimestampUpperLimitFilterUs;
      if (var8 == -9223372036854775807L || var2 < var8) {
         TimestampAdjuster var10 = this.timestampAdjuster;
         var8 = var2;
         if (var10 != null) {
            var8 = var10.adjustSampleTimestamp(var2);
         }

         ((TrackOutput)Assertions.checkNotNull(this.trackOutputs.get(var1))).sampleMetadata(var8, var4, var5, var6, this.toExoPlayerCryptoData(var1, var7));
      }
   }

   public void onSampleDataFound(int var1, InputReader var2) throws IOException {
      this.ensureSpaceForTrackIndex(var1);
      this.scratchDataReaderAdapter.input = var2;
      TrackOutput var4 = this.trackOutputs.get(var1);
      TrackOutput var3 = var4;
      if (var4 == null) {
         var3 = this.extractorOutput.track(var1, -1);
         this.trackOutputs.set(var1, var3);
      }

      var3.sampleData(this.scratchDataReaderAdapter, (int)var2.getLength(), true);
   }

   public void onSeekMapFound(SeekMap var1) {
      if (this.expectDummySeekMap && this.dummySeekMap == null) {
         this.dummySeekMap = var1;
      } else {
         this.lastSeekMap = var1;
         long var2 = var1.getDurationMicros();
         ExtractorOutput var4 = this.extractorOutput;
         Object var5;
         if (this.seekingDisabled) {
            if (var2 == -2147483648L) {
               var2 = -9223372036854775807L;
            }

            var5 = new com.google.android.exoplayer2.extractor.SeekMap.Unseekable(var2);
         } else {
            var5 = new OutputConsumerAdapterV30.SeekMapAdapter(var1);
         }

         var4.seekMap((com.google.android.exoplayer2.extractor.SeekMap)var5);
      }
   }

   public void onTrackCountFound(int var1) {
      this.tracksFoundCalled = true;
      this.maybeEndTracks();
   }

   public void onTrackDataFound(int var1, TrackData var2) {
      if (!this.maybeObtainChunkIndex(var2.mediaFormat)) {
         this.ensureSpaceForTrackIndex(var1);
         TrackOutput var5 = this.trackOutputs.get(var1);
         TrackOutput var4 = var5;
         if (var5 == null) {
            String var9 = var2.mediaFormat.getString("track-type-string");
            String var8;
            if (var9 != null) {
               var8 = var9;
            } else {
               var8 = var2.mediaFormat.getString("mime");
            }

            int var3 = toTrackTypeConstant(var8);
            if (var3 == this.primaryTrackType) {
               this.primaryTrackIndex = var1;
            }

            var4 = this.extractorOutput.track(var1, var3);
            this.trackOutputs.set(var1, var4);
            if (var9 != null) {
               return;
            }
         }

         Format var10 = this.toExoPlayerFormat(var2);
         Format var6 = this.primaryTrackManifestFormat;
         Format var7;
         if (var6 != null && var1 == this.primaryTrackIndex) {
            var7 = var10.withManifestFormatInfo(var6);
         } else {
            var7 = var10;
         }

         var4.format(var7);
         this.trackFormats.set(var1, var10);
         this.maybeEndTracks();
      }
   }

   public void setExtractorOutput(ExtractorOutput var1) {
      this.extractorOutput = var1;
   }

   public void setMuxedCaptionFormats(List<Format> var1) {
      this.muxedCaptionFormats = var1;
   }

   public void setSampleTimestampUpperLimitFilterUs(long var1) {
      this.sampleTimestampUpperLimitFilterUs = var1;
   }

   public void setSelectedParserName(String var1) {
      this.containerMimeType = getMimeType(var1);
   }

   public void setTimestampAdjuster(TimestampAdjuster var1) {
      this.timestampAdjuster = var1;
   }

   private static final class DataReaderAdapter implements DataReader {
      public InputReader input;

      private DataReaderAdapter() {
      }

      @Override
      public int read(byte[] var1, int var2, int var3) throws IOException {
         return ((InputReader)Util.castNonNull(this.input)).read(var1, var2, var3);
      }
   }

   private static final class SeekMapAdapter implements com.google.android.exoplayer2.extractor.SeekMap {
      private final SeekMap adaptedSeekMap;

      public SeekMapAdapter(SeekMap var1) {
         this.adaptedSeekMap = var1;
      }

      private static com.google.android.exoplayer2.extractor.SeekPoint asExoPlayerSeekPoint(SeekPoint var0) {
         return new com.google.android.exoplayer2.extractor.SeekPoint(var0.timeMicros, var0.position);
      }

      @Override
      public long getDurationUs() {
         long var1 = this.adaptedSeekMap.getDurationMicros();
         if (var1 == -2147483648L) {
            var1 = -9223372036854775807L;
         }

         return var1;
      }

      @Override
      public com.google.android.exoplayer2.extractor.SeekMap.SeekPoints getSeekPoints(long var1) {
         Pair var3 = this.adaptedSeekMap.getSeekPoints(var1);
         com.google.android.exoplayer2.extractor.SeekMap.SeekPoints var4;
         if (var3.first == var3.second) {
            var4 = new com.google.android.exoplayer2.extractor.SeekMap.SeekPoints(asExoPlayerSeekPoint((SeekPoint)var3.first));
         } else {
            var4 = new com.google.android.exoplayer2.extractor.SeekMap.SeekPoints(
               asExoPlayerSeekPoint((SeekPoint)var3.first), asExoPlayerSeekPoint((SeekPoint)var3.second)
            );
         }

         return var4;
      }

      @Override
      public boolean isSeekable() {
         return this.adaptedSeekMap.isSeekable();
      }
   }
}
