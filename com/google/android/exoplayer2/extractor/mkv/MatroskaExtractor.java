package com.google.android.exoplayer2.extractor.mkv;

import android.util.Pair;
import android.util.SparseArray;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.TrueHdSampleRechunker;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.LongArray;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.AvcConfig;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.android.exoplayer2.video.DolbyVisionConfig;
import com.google.android.exoplayer2.video.HevcConfig;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public class MatroskaExtractor implements Extractor {
   private static final int BLOCK_ADDITIONAL_ID_VP9_ITU_T_35 = 4;
   private static final int BLOCK_ADD_ID_TYPE_DVCC = 1685480259;
   private static final int BLOCK_ADD_ID_TYPE_DVVC = 1685485123;
   private static final int BLOCK_STATE_DATA = 2;
   private static final int BLOCK_STATE_HEADER = 1;
   private static final int BLOCK_STATE_START = 0;
   private static final String CODEC_ID_AAC = "A_AAC";
   private static final String CODEC_ID_AC3 = "A_AC3";
   private static final String CODEC_ID_ACM = "A_MS/ACM";
   private static final String CODEC_ID_ASS = "S_TEXT/ASS";
   private static final String CODEC_ID_AV1 = "V_AV1";
   private static final String CODEC_ID_DTS = "A_DTS";
   private static final String CODEC_ID_DTS_EXPRESS = "A_DTS/EXPRESS";
   private static final String CODEC_ID_DTS_LOSSLESS = "A_DTS/LOSSLESS";
   private static final String CODEC_ID_DVBSUB = "S_DVBSUB";
   private static final String CODEC_ID_E_AC3 = "A_EAC3";
   private static final String CODEC_ID_FLAC = "A_FLAC";
   private static final String CODEC_ID_FOURCC = "V_MS/VFW/FOURCC";
   private static final String CODEC_ID_H264 = "V_MPEG4/ISO/AVC";
   private static final String CODEC_ID_H265 = "V_MPEGH/ISO/HEVC";
   private static final String CODEC_ID_MP2 = "A_MPEG/L2";
   private static final String CODEC_ID_MP3 = "A_MPEG/L3";
   private static final String CODEC_ID_MPEG2 = "V_MPEG2";
   private static final String CODEC_ID_MPEG4_AP = "V_MPEG4/ISO/AP";
   private static final String CODEC_ID_MPEG4_ASP = "V_MPEG4/ISO/ASP";
   private static final String CODEC_ID_MPEG4_SP = "V_MPEG4/ISO/SP";
   private static final String CODEC_ID_OPUS = "A_OPUS";
   private static final String CODEC_ID_PCM_FLOAT = "A_PCM/FLOAT/IEEE";
   private static final String CODEC_ID_PCM_INT_BIG = "A_PCM/INT/BIG";
   private static final String CODEC_ID_PCM_INT_LIT = "A_PCM/INT/LIT";
   private static final String CODEC_ID_PGS = "S_HDMV/PGS";
   private static final String CODEC_ID_SUBRIP = "S_TEXT/UTF8";
   private static final String CODEC_ID_THEORA = "V_THEORA";
   private static final String CODEC_ID_TRUEHD = "A_TRUEHD";
   private static final String CODEC_ID_VOBSUB = "S_VOBSUB";
   private static final String CODEC_ID_VORBIS = "A_VORBIS";
   private static final String CODEC_ID_VP8 = "V_VP8";
   private static final String CODEC_ID_VP9 = "V_VP9";
   private static final String CODEC_ID_VTT = "S_TEXT/WEBVTT";
   private static final String DOC_TYPE_MATROSKA = "matroska";
   private static final String DOC_TYPE_WEBM = "webm";
   private static final int ENCRYPTION_IV_SIZE = 8;
   public static final ExtractorsFactory FACTORY = MatroskaExtractor$$ExternalSyntheticLambda0.INSTANCE;
   public static final int FLAG_DISABLE_SEEK_FOR_CUES = 1;
   private static final int FOURCC_COMPRESSION_DIVX = 1482049860;
   private static final int FOURCC_COMPRESSION_H263 = 859189832;
   private static final int FOURCC_COMPRESSION_VC1 = 826496599;
   private static final int ID_AUDIO = 225;
   private static final int ID_AUDIO_BIT_DEPTH = 25188;
   private static final int ID_BLOCK = 161;
   private static final int ID_BLOCK_ADDITIONAL = 165;
   private static final int ID_BLOCK_ADDITIONS = 30113;
   private static final int ID_BLOCK_ADDITION_MAPPING = 16868;
   private static final int ID_BLOCK_ADD_ID = 238;
   private static final int ID_BLOCK_ADD_ID_EXTRA_DATA = 16877;
   private static final int ID_BLOCK_ADD_ID_TYPE = 16871;
   private static final int ID_BLOCK_DURATION = 155;
   private static final int ID_BLOCK_GROUP = 160;
   private static final int ID_BLOCK_MORE = 166;
   private static final int ID_CHANNELS = 159;
   private static final int ID_CLUSTER = 524531317;
   private static final int ID_CODEC_DELAY = 22186;
   private static final int ID_CODEC_ID = 134;
   private static final int ID_CODEC_PRIVATE = 25506;
   private static final int ID_COLOUR = 21936;
   private static final int ID_COLOUR_PRIMARIES = 21947;
   private static final int ID_COLOUR_RANGE = 21945;
   private static final int ID_COLOUR_TRANSFER = 21946;
   private static final int ID_CONTENT_COMPRESSION = 20532;
   private static final int ID_CONTENT_COMPRESSION_ALGORITHM = 16980;
   private static final int ID_CONTENT_COMPRESSION_SETTINGS = 16981;
   private static final int ID_CONTENT_ENCODING = 25152;
   private static final int ID_CONTENT_ENCODINGS = 28032;
   private static final int ID_CONTENT_ENCODING_ORDER = 20529;
   private static final int ID_CONTENT_ENCODING_SCOPE = 20530;
   private static final int ID_CONTENT_ENCRYPTION = 20533;
   private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS = 18407;
   private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE = 18408;
   private static final int ID_CONTENT_ENCRYPTION_ALGORITHM = 18401;
   private static final int ID_CONTENT_ENCRYPTION_KEY_ID = 18402;
   private static final int ID_CUES = 475249515;
   private static final int ID_CUE_CLUSTER_POSITION = 241;
   private static final int ID_CUE_POINT = 187;
   private static final int ID_CUE_TIME = 179;
   private static final int ID_CUE_TRACK_POSITIONS = 183;
   private static final int ID_DEFAULT_DURATION = 2352003;
   private static final int ID_DISPLAY_HEIGHT = 21690;
   private static final int ID_DISPLAY_UNIT = 21682;
   private static final int ID_DISPLAY_WIDTH = 21680;
   private static final int ID_DOC_TYPE = 17026;
   private static final int ID_DOC_TYPE_READ_VERSION = 17029;
   private static final int ID_DURATION = 17545;
   private static final int ID_EBML = 440786851;
   private static final int ID_EBML_READ_VERSION = 17143;
   private static final int ID_FLAG_DEFAULT = 136;
   private static final int ID_FLAG_FORCED = 21930;
   private static final int ID_INFO = 357149030;
   private static final int ID_LANGUAGE = 2274716;
   private static final int ID_LUMNINANCE_MAX = 21977;
   private static final int ID_LUMNINANCE_MIN = 21978;
   private static final int ID_MASTERING_METADATA = 21968;
   private static final int ID_MAX_BLOCK_ADDITION_ID = 21998;
   private static final int ID_MAX_CLL = 21948;
   private static final int ID_MAX_FALL = 21949;
   private static final int ID_NAME = 21358;
   private static final int ID_PIXEL_HEIGHT = 186;
   private static final int ID_PIXEL_WIDTH = 176;
   private static final int ID_PRIMARY_B_CHROMATICITY_X = 21973;
   private static final int ID_PRIMARY_B_CHROMATICITY_Y = 21974;
   private static final int ID_PRIMARY_G_CHROMATICITY_X = 21971;
   private static final int ID_PRIMARY_G_CHROMATICITY_Y = 21972;
   private static final int ID_PRIMARY_R_CHROMATICITY_X = 21969;
   private static final int ID_PRIMARY_R_CHROMATICITY_Y = 21970;
   private static final int ID_PROJECTION = 30320;
   private static final int ID_PROJECTION_POSE_PITCH = 30324;
   private static final int ID_PROJECTION_POSE_ROLL = 30325;
   private static final int ID_PROJECTION_POSE_YAW = 30323;
   private static final int ID_PROJECTION_PRIVATE = 30322;
   private static final int ID_PROJECTION_TYPE = 30321;
   private static final int ID_REFERENCE_BLOCK = 251;
   private static final int ID_SAMPLING_FREQUENCY = 181;
   private static final int ID_SEEK = 19899;
   private static final int ID_SEEK_HEAD = 290298740;
   private static final int ID_SEEK_ID = 21419;
   private static final int ID_SEEK_POSITION = 21420;
   private static final int ID_SEEK_PRE_ROLL = 22203;
   private static final int ID_SEGMENT = 408125543;
   private static final int ID_SEGMENT_INFO = 357149030;
   private static final int ID_SIMPLE_BLOCK = 163;
   private static final int ID_STEREO_MODE = 21432;
   private static final int ID_TIMECODE_SCALE = 2807729;
   private static final int ID_TIME_CODE = 231;
   private static final int ID_TRACKS = 374648427;
   private static final int ID_TRACK_ENTRY = 174;
   private static final int ID_TRACK_NUMBER = 215;
   private static final int ID_TRACK_TYPE = 131;
   private static final int ID_VIDEO = 224;
   private static final int ID_WHITE_POINT_CHROMATICITY_X = 21975;
   private static final int ID_WHITE_POINT_CHROMATICITY_Y = 21976;
   private static final int LACING_EBML = 3;
   private static final int LACING_FIXED_SIZE = 2;
   private static final int LACING_NONE = 0;
   private static final int LACING_XIPH = 1;
   private static final int OPUS_MAX_INPUT_SIZE = 5760;
   private static final byte[] SSA_DIALOGUE_FORMAT = Util.getUtf8Bytes(
      "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text"
   );
   private static final byte[] SSA_PREFIX = new byte[]{
      68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44
   };
   private static final int SSA_PREFIX_END_TIMECODE_OFFSET = 21;
   private static final String SSA_TIMECODE_FORMAT = "%01d:%02d:%02d:%02d";
   private static final long SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR = 10000L;
   private static final byte[] SUBRIP_PREFIX = new byte[]{
      49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10
   };
   private static final int SUBRIP_PREFIX_END_TIMECODE_OFFSET = 19;
   private static final String SUBRIP_TIMECODE_FORMAT = "%02d:%02d:%02d,%03d";
   private static final long SUBRIP_TIMECODE_LAST_VALUE_SCALING_FACTOR = 1000L;
   private static final String TAG = "MatroskaExtractor";
   private static final Map<String, Integer> TRACK_NAME_TO_ROTATION_DEGREES;
   private static final int TRACK_TYPE_AUDIO = 2;
   private static final int UNSET_ENTRY_ID = -1;
   private static final int VORBIS_MAX_INPUT_SIZE = 8192;
   private static final byte[] VTT_PREFIX = new byte[]{
      87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10
   };
   private static final int VTT_PREFIX_END_TIMECODE_OFFSET = 25;
   private static final String VTT_TIMECODE_FORMAT = "%02d:%02d:%02d.%03d";
   private static final long VTT_TIMECODE_LAST_VALUE_SCALING_FACTOR = 1000L;
   private static final int WAVE_FORMAT_EXTENSIBLE = 65534;
   private static final int WAVE_FORMAT_PCM = 1;
   private static final int WAVE_FORMAT_SIZE = 18;
   private static final UUID WAVE_SUBFORMAT_PCM = new UUID(72057594037932032L, -9223371306706625679L);
   private final ParsableByteArray blockAdditionalData;
   private int blockAdditionalId;
   private long blockDurationUs;
   private int blockFlags;
   private boolean blockHasReferenceBlock;
   private int blockSampleCount;
   private int blockSampleIndex;
   private int[] blockSampleSizes;
   private int blockState;
   private long blockTimeUs;
   private int blockTrackNumber;
   private int blockTrackNumberLength;
   private long clusterTimecodeUs;
   private LongArray cueClusterPositions;
   private LongArray cueTimesUs;
   private long cuesContentPosition;
   private MatroskaExtractor.Track currentTrack;
   private long durationTimecode;
   private long durationUs;
   private final ParsableByteArray encryptionInitializationVector;
   private final ParsableByteArray encryptionSubsampleData;
   private ByteBuffer encryptionSubsampleDataBuffer;
   private ExtractorOutput extractorOutput;
   private boolean haveOutputSample;
   private final ParsableByteArray nalLength;
   private final ParsableByteArray nalStartCode;
   private final EbmlReader reader;
   private int sampleBytesRead;
   private int sampleBytesWritten;
   private int sampleCurrentNalBytesRemaining;
   private boolean sampleEncodingHandled;
   private boolean sampleInitializationVectorRead;
   private int samplePartitionCount;
   private boolean samplePartitionCountRead;
   private byte sampleSignalByte;
   private boolean sampleSignalByteRead;
   private final ParsableByteArray sampleStrippedBytes;
   private final ParsableByteArray scratch;
   private int seekEntryId;
   private final ParsableByteArray seekEntryIdBytes;
   private long seekEntryPosition;
   private boolean seekForCues;
   private final boolean seekForCuesEnabled;
   private long seekPositionAfterBuildingCues;
   private boolean seenClusterPositionForCurrentCuePoint;
   private long segmentContentPosition = -1L;
   private long segmentContentSize;
   private boolean sentSeekMap;
   private final ParsableByteArray subtitleSample;
   private long timecodeScale = -9223372036854775807L;
   private final SparseArray<MatroskaExtractor.Track> tracks;
   private final VarintReader varintReader;
   private final ParsableByteArray vorbisNumPageSamples;

   static {
      HashMap var0 = new HashMap();
      var0.put("htc_video_rotA-000", 0);
      var0.put("htc_video_rotA-090", 90);
      var0.put("htc_video_rotA-180", 180);
      var0.put("htc_video_rotA-270", 270);
      TRACK_NAME_TO_ROTATION_DEGREES = Collections.unmodifiableMap(var0);
   }

   public MatroskaExtractor() {
      this(0);
   }

   public MatroskaExtractor(int var1) {
      this(new DefaultEbmlReader(), var1);
   }

   MatroskaExtractor(EbmlReader var1, int var2) {
      this.durationTimecode = -9223372036854775807L;
      this.durationUs = -9223372036854775807L;
      this.cuesContentPosition = -1L;
      this.seekPositionAfterBuildingCues = -1L;
      this.clusterTimecodeUs = -9223372036854775807L;
      this.reader = var1;
      var1.init(new MatroskaExtractor.InnerEbmlProcessor(this));
      boolean var3;
      if ((var2 & 1) == 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.seekForCuesEnabled = var3;
      this.varintReader = new VarintReader();
      this.tracks = new SparseArray();
      this.scratch = new ParsableByteArray(4);
      this.vorbisNumPageSamples = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
      this.seekEntryIdBytes = new ParsableByteArray(4);
      this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
      this.nalLength = new ParsableByteArray(4);
      this.sampleStrippedBytes = new ParsableByteArray();
      this.subtitleSample = new ParsableByteArray();
      this.encryptionInitializationVector = new ParsableByteArray(8);
      this.encryptionSubsampleData = new ParsableByteArray();
      this.blockAdditionalData = new ParsableByteArray();
      this.blockSampleSizes = new int[1];
   }

   @EnsuresNonNull({"cueTimesUs", "cueClusterPositions"})
   private void assertInCues(int var1) throws ParserException {
      if (this.cueTimesUs == null || this.cueClusterPositions == null) {
         StringBuilder var2 = new StringBuilder(37);
         var2.append("Element ");
         var2.append(var1);
         var2.append(" must be in a Cues");
         throw ParserException.createForMalformedContainer(var2.toString(), null);
      }
   }

   @EnsuresNonNull({"currentTrack"})
   private void assertInTrackEntry(int var1) throws ParserException {
      if (this.currentTrack == null) {
         StringBuilder var2 = new StringBuilder(43);
         var2.append("Element ");
         var2.append(var1);
         var2.append(" must be in a TrackEntry");
         throw ParserException.createForMalformedContainer(var2.toString(), null);
      }
   }

   @EnsuresNonNull({"extractorOutput"})
   private void assertInitialized() {
      Assertions.checkStateNotNull(this.extractorOutput);
   }

   private SeekMap buildSeekMap(LongArray var1, LongArray var2) {
      if (this.segmentContentPosition != -1L
         && this.durationUs != -9223372036854775807L
         && var1 != null
         && var1.size() != 0
         && var2 != null
         && var2.size() == var1.size()) {
         int var6 = var1.size();
         int[] var14 = new int[var6];
         long[] var13 = new long[var6];
         long[] var12 = new long[var6];
         long[] var11 = new long[var6];
         byte var5 = 0;
         int var4 = 0;

         while (true) {
            int var3 = var5;
            if (var4 >= var6) {
               while (true) {
                  var4 = var6 - 1;
                  if (var3 >= var4) {
                     var14[var4] = (int)(this.segmentContentPosition + this.segmentContentSize - var13[var4]);
                     var12[var4] = this.durationUs - var11[var4];
                     long var7 = var12[var4];
                     int[] var10 = var14;
                     long[] var9 = var13;
                     long[] var17 = var12;
                     long[] var15 = var11;
                     if (var7 <= 0L) {
                        StringBuilder var16 = new StringBuilder(72);
                        var16.append("Discarding last cue point with unexpected duration: ");
                        var16.append(var7);
                        Log.w("MatroskaExtractor", var16.toString());
                        var10 = Arrays.copyOf(var14, var4);
                        var9 = Arrays.copyOf(var13, var4);
                        var17 = Arrays.copyOf(var12, var4);
                        var15 = Arrays.copyOf(var11, var4);
                     }

                     return new ChunkIndex(var10, var9, var17, var15);
                  }

                  var4 = var3 + 1;
                  var14[var3] = (int)(var13[var4] - var13[var3]);
                  var12[var3] = var11[var4] - var11[var3];
                  var3 = var4;
               }
            }

            var11[var4] = var1.get(var4);
            var13[var4] = this.segmentContentPosition + var2.get(var4);
            var4++;
         }
      } else {
         return new SeekMap.Unseekable(this.durationUs);
      }
   }

   @RequiresNonNull({"#1.output"})
   private void commitSampleToOutput(MatroskaExtractor.Track var1, long var2, int var4, int var5, int var6) {
      if (var1.trueHdSampleRechunker != null) {
         var1.trueHdSampleRechunker.sampleMetadata(var1.output, var2, var4, var5, var6, var1.cryptoData);
      } else {
         if ("S_TEXT/UTF8".equals(var1.codecId) || "S_TEXT/ASS".equals(var1.codecId) || "S_TEXT/WEBVTT".equals(var1.codecId)) {
            if (this.blockSampleCount > 1) {
               Log.w("MatroskaExtractor", "Skipping subtitle sample in laced block.");
            } else if (this.blockDurationUs == -9223372036854775807L) {
               Log.w("MatroskaExtractor", "Skipping subtitle sample with no duration.");
            } else {
               setSubtitleEndTime(var1.codecId, this.blockDurationUs, this.subtitleSample.getData());

               for (int var7 = this.subtitleSample.getPosition(); var7 < this.subtitleSample.limit(); var7++) {
                  if (this.subtitleSample.getData()[var7] == 0) {
                     this.subtitleSample.setLimit(var7);
                     break;
                  }
               }

               TrackOutput var8 = var1.output;
               ParsableByteArray var9 = this.subtitleSample;
               var8.sampleData(var9, var9.limit());
               var5 += this.subtitleSample.limit();
            }
         }

         label31: {
            int var10 = var5;
            if ((var4 & 268435456) != 0) {
               if (this.blockSampleCount > 1) {
                  var4 &= -268435457;
                  break label31;
               }

               var10 = this.blockAdditionalData.limit();
               var1.output.sampleData(this.blockAdditionalData, var10, 2);
               var10 = var5 + var10;
            }

            var5 = var10;
         }

         var1.output.sampleMetadata(var2, var4, var5, var6, var1.cryptoData);
      }

      this.haveOutputSample = true;
   }

   private static int[] ensureArrayCapacity(int[] var0, int var1) {
      if (var0 == null) {
         return new int[var1];
      } else {
         return var0.length >= var1 ? var0 : new int[Math.max(var0.length * 2, var1)];
      }
   }

   private int finishWriteSampleData() {
      int var1 = this.sampleBytesWritten;
      this.resetWriteSampleData();
      return var1;
   }

   private static byte[] formatSubtitleTimecode(long var0, String var2, long var3) {
      boolean var9;
      if (var0 != -9223372036854775807L) {
         var9 = true;
      } else {
         var9 = false;
      }

      Assertions.checkArgument(var9);
      int var6 = (int)(var0 / 3600000000L);
      var0 -= (long)(var6 * 3600) * 1000000L;
      int var7 = (int)(var0 / 60000000L);
      var0 -= (long)(var7 * 60) * 1000000L;
      int var8 = (int)(var0 / 1000000L);
      int var5 = (int)((var0 - (long)var8 * 1000000L) / var3);
      return Util.getUtf8Bytes(String.format(Locale.US, var2, var6, var7, var8, var5));
   }

   private static boolean isCodecSupported(String var0) {
      var0.hashCode();
      int var2 = var0.hashCode();
      byte var1 = -1;
      switch (var2) {
         case -2095576542:
            if (var0.equals("V_MPEG4/ISO/AP")) {
               var1 = 0;
            }
            break;
         case -2095575984:
            if (var0.equals("V_MPEG4/ISO/SP")) {
               var1 = 1;
            }
            break;
         case -1985379776:
            if (var0.equals("A_MS/ACM")) {
               var1 = 2;
            }
            break;
         case -1784763192:
            if (var0.equals("A_TRUEHD")) {
               var1 = 3;
            }
            break;
         case -1730367663:
            if (var0.equals("A_VORBIS")) {
               var1 = 4;
            }
            break;
         case -1482641358:
            if (var0.equals("A_MPEG/L2")) {
               var1 = 5;
            }
            break;
         case -1482641357:
            if (var0.equals("A_MPEG/L3")) {
               var1 = 6;
            }
            break;
         case -1373388978:
            if (var0.equals("V_MS/VFW/FOURCC")) {
               var1 = 7;
            }
            break;
         case -933872740:
            if (var0.equals("S_DVBSUB")) {
               var1 = 8;
            }
            break;
         case -538363189:
            if (var0.equals("V_MPEG4/ISO/ASP")) {
               var1 = 9;
            }
            break;
         case -538363109:
            if (var0.equals("V_MPEG4/ISO/AVC")) {
               var1 = 10;
            }
            break;
         case -425012669:
            if (var0.equals("S_VOBSUB")) {
               var1 = 11;
            }
            break;
         case -356037306:
            if (var0.equals("A_DTS/LOSSLESS")) {
               var1 = 12;
            }
            break;
         case 62923557:
            if (var0.equals("A_AAC")) {
               var1 = 13;
            }
            break;
         case 62923603:
            if (var0.equals("A_AC3")) {
               var1 = 14;
            }
            break;
         case 62927045:
            if (var0.equals("A_DTS")) {
               var1 = 15;
            }
            break;
         case 82318131:
            if (var0.equals("V_AV1")) {
               var1 = 16;
            }
            break;
         case 82338133:
            if (var0.equals("V_VP8")) {
               var1 = 17;
            }
            break;
         case 82338134:
            if (var0.equals("V_VP9")) {
               var1 = 18;
            }
            break;
         case 99146302:
            if (var0.equals("S_HDMV/PGS")) {
               var1 = 19;
            }
            break;
         case 444813526:
            if (var0.equals("V_THEORA")) {
               var1 = 20;
            }
            break;
         case 542569478:
            if (var0.equals("A_DTS/EXPRESS")) {
               var1 = 21;
            }
            break;
         case 635596514:
            if (var0.equals("A_PCM/FLOAT/IEEE")) {
               var1 = 22;
            }
            break;
         case 725948237:
            if (var0.equals("A_PCM/INT/BIG")) {
               var1 = 23;
            }
            break;
         case 725957860:
            if (var0.equals("A_PCM/INT/LIT")) {
               var1 = 24;
            }
            break;
         case 738597099:
            if (var0.equals("S_TEXT/ASS")) {
               var1 = 25;
            }
            break;
         case 855502857:
            if (var0.equals("V_MPEGH/ISO/HEVC")) {
               var1 = 26;
            }
            break;
         case 1045209816:
            if (var0.equals("S_TEXT/WEBVTT")) {
               var1 = 27;
            }
            break;
         case 1422270023:
            if (var0.equals("S_TEXT/UTF8")) {
               var1 = 28;
            }
            break;
         case 1809237540:
            if (var0.equals("V_MPEG2")) {
               var1 = 29;
            }
            break;
         case 1950749482:
            if (var0.equals("A_EAC3")) {
               var1 = 30;
            }
            break;
         case 1950789798:
            if (var0.equals("A_FLAC")) {
               var1 = 31;
            }
            break;
         case 1951062397:
            if (var0.equals("A_OPUS")) {
               var1 = 32;
            }
      }

      switch (var1) {
         case 0:
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
            return true;
         default:
            return false;
      }
   }

   private boolean maybeSeekForCues(PositionHolder var1, long var2) {
      if (this.seekForCues) {
         this.seekPositionAfterBuildingCues = var2;
         var1.position = this.cuesContentPosition;
         this.seekForCues = false;
         return true;
      } else {
         if (this.sentSeekMap) {
            var2 = this.seekPositionAfterBuildingCues;
            if (var2 != -1L) {
               var1.position = var2;
               this.seekPositionAfterBuildingCues = -1L;
               return true;
            }
         }

         return false;
      }
   }

   private void readScratch(ExtractorInput var1, int var2) throws IOException {
      if (this.scratch.limit() < var2) {
         if (this.scratch.capacity() < var2) {
            ParsableByteArray var3 = this.scratch;
            var3.ensureCapacity(Math.max(var3.capacity() * 2, var2));
         }

         var1.readFully(this.scratch.getData(), this.scratch.limit(), var2 - this.scratch.limit());
         this.scratch.setLimit(var2);
      }
   }

   private void resetWriteSampleData() {
      this.sampleBytesRead = 0;
      this.sampleBytesWritten = 0;
      this.sampleCurrentNalBytesRemaining = 0;
      this.sampleEncodingHandled = false;
      this.sampleSignalByteRead = false;
      this.samplePartitionCountRead = false;
      this.samplePartitionCount = 0;
      this.sampleSignalByte = 0;
      this.sampleInitializationVectorRead = false;
      this.sampleStrippedBytes.reset(0);
   }

   private long scaleTimecodeToUs(long var1) throws ParserException {
      long var3 = this.timecodeScale;
      if (var3 != -9223372036854775807L) {
         return Util.scaleLargeTimestamp(var1, var3, 1000L);
      } else {
         throw ParserException.createForMalformedContainer("Can't scale timecode prior to timecodeScale being set.", null);
      }
   }

   private static void setSubtitleEndTime(String var0, long var1, byte[] var3) {
      var0.hashCode();
      int var5 = var0.hashCode();
      byte var4 = -1;
      switch (var5) {
         case 738597099:
            if (var0.equals("S_TEXT/ASS")) {
               var4 = 0;
            }
            break;
         case 1045209816:
            if (var0.equals("S_TEXT/WEBVTT")) {
               var4 = 1;
            }
            break;
         case 1422270023:
            if (var0.equals("S_TEXT/UTF8")) {
               var4 = 2;
            }
      }

      byte[] var6;
      switch (var4) {
         case 0:
            var6 = formatSubtitleTimecode(var1, "%01d:%02d:%02d:%02d", 10000L);
            var4 = 21;
            break;
         case 1:
            var6 = formatSubtitleTimecode(var1, "%02d:%02d:%02d.%03d", 1000L);
            var4 = 25;
            break;
         case 2:
            var6 = formatSubtitleTimecode(var1, "%02d:%02d:%02d,%03d", 1000L);
            var4 = 19;
            break;
         default:
            throw new IllegalArgumentException();
      }

      System.arraycopy(var6, 0, var3, var4, var6.length);
   }

   @RequiresNonNull({"#2.output"})
   private int writeSampleData(ExtractorInput var1, MatroskaExtractor.Track var2, int var3) throws IOException {
      if ("S_TEXT/UTF8".equals(var2.codecId)) {
         this.writeSubtitleSampleData(var1, SUBRIP_PREFIX, var3);
         return this.finishWriteSampleData();
      } else if ("S_TEXT/ASS".equals(var2.codecId)) {
         this.writeSubtitleSampleData(var1, SSA_PREFIX, var3);
         return this.finishWriteSampleData();
      } else if ("S_TEXT/WEBVTT".equals(var2.codecId)) {
         this.writeSubtitleSampleData(var1, VTT_PREFIX, var3);
         return this.finishWriteSampleData();
      } else {
         TrackOutput var11 = var2.output;
         boolean var10 = this.sampleEncodingHandled;
         boolean var9 = true;
         if (!var10) {
            if (!var2.hasContentEncryption) {
               if (var2.sampleStrippedBytes != null) {
                  this.sampleStrippedBytes.reset(var2.sampleStrippedBytes, var2.sampleStrippedBytes.length);
               }
            } else {
               this.blockFlags &= -1073741825;
               var10 = this.sampleSignalByteRead;
               int var6 = 128;
               if (!var10) {
                  var1.readFully(this.scratch.getData(), 0, 1);
                  this.sampleBytesRead++;
                  if ((this.scratch.getData()[0] & 128) == 128) {
                     throw ParserException.createForMalformedContainer("Extension bit is set in signal byte", null);
                  }

                  this.sampleSignalByte = this.scratch.getData()[0];
                  this.sampleSignalByteRead = true;
               }

               int var7 = this.sampleSignalByte;
               boolean var5;
               if ((var7 & 1) == 1) {
                  var5 = 1;
               } else {
                  var5 = 0;
               }

               if (var5) {
                  if ((var7 & 2) == 2) {
                     var5 = (boolean)1;
                  } else {
                     var5 = (boolean)0;
                  }

                  this.blockFlags |= 1073741824;
                  if (!this.sampleInitializationVectorRead) {
                     var1.readFully(this.encryptionInitializationVector.getData(), 0, 8);
                     this.sampleBytesRead += 8;
                     this.sampleInitializationVectorRead = true;
                     byte[] var12 = this.scratch.getData();
                     if (!var5) {
                        var6 = 0;
                     }

                     var12[0] = (byte)(var6 | 8);
                     this.scratch.setPosition(0);
                     var11.sampleData(this.scratch, 1, 1);
                     this.sampleBytesWritten++;
                     this.encryptionInitializationVector.setPosition(0);
                     var11.sampleData(this.encryptionInitializationVector, 8, 1);
                     this.sampleBytesWritten += 8;
                  }

                  if (var5) {
                     if (!this.samplePartitionCountRead) {
                        var1.readFully(this.scratch.getData(), 0, 1);
                        this.sampleBytesRead++;
                        this.scratch.setPosition(0);
                        this.samplePartitionCount = this.scratch.readUnsignedByte();
                        this.samplePartitionCountRead = true;
                     }

                     var5 = this.samplePartitionCount * 4;
                     this.scratch.reset(var5);
                     var1.readFully(this.scratch.getData(), 0, var5);
                     this.sampleBytesRead += var5;
                     short var4 = (short)(this.samplePartitionCount / 2 + 1);
                     int var8 = var4 * 6 + 2;
                     ByteBuffer var28 = this.encryptionSubsampleDataBuffer;
                     if (var28 == null || var28.capacity() < var8) {
                        this.encryptionSubsampleDataBuffer = ByteBuffer.allocate(var8);
                     }

                     ((Buffer)this.encryptionSubsampleDataBuffer).position(0);
                     this.encryptionSubsampleDataBuffer.putShort(var4);
                     var6 = 0;
                     var5 = 0;

                     while (true) {
                        var7 = this.samplePartitionCount;
                        if (var6 >= var7) {
                           var5 = var3 - this.sampleBytesRead - var5;
                           if (var7 % 2 == 1) {
                              this.encryptionSubsampleDataBuffer.putInt(var5);
                           } else {
                              this.encryptionSubsampleDataBuffer.putShort((short)var5);
                              this.encryptionSubsampleDataBuffer.putInt(0);
                           }

                           this.encryptionSubsampleData.reset(this.encryptionSubsampleDataBuffer.array(), var8);
                           var11.sampleData(this.encryptionSubsampleData, var8, 1);
                           this.sampleBytesWritten += var8;
                           break;
                        }

                        var7 = this.scratch.readUnsignedIntToInt();
                        if (var6 % 2 == 0) {
                           this.encryptionSubsampleDataBuffer.putShort((short)(var7 - var5));
                        } else {
                           this.encryptionSubsampleDataBuffer.putInt(var7 - var5);
                        }

                        var6++;
                        var5 = var7;
                     }
                  }
               }
            }

            if (var2.maxBlockAdditionId > 0) {
               this.blockFlags |= 268435456;
               this.blockAdditionalData.reset(0);
               this.scratch.reset(4);
               this.scratch.getData()[0] = (byte)(var3 >> 24 & 0xFF);
               this.scratch.getData()[1] = (byte)(var3 >> 16 & 0xFF);
               this.scratch.getData()[2] = (byte)(var3 >> 8 & 0xFF);
               this.scratch.getData()[3] = (byte)(var3 & 0xFF);
               var11.sampleData(this.scratch, 4, 2);
               this.sampleBytesWritten += 4;
            }

            this.sampleEncodingHandled = true;
         }

         var3 += this.sampleStrippedBytes.limit();
         if (!"V_MPEG4/ISO/AVC".equals(var2.codecId) && !"V_MPEGH/ISO/HEVC".equals(var2.codecId)) {
            if (var2.trueHdSampleRechunker != null) {
               if (this.sampleStrippedBytes.limit() != 0) {
                  var9 = false;
               }

               Assertions.checkState(var9);
               var2.trueHdSampleRechunker.startSample(var1);
            }

            while (true) {
               int var19 = this.sampleBytesRead;
               if (var19 >= var3) {
                  break;
               }

               var19 = this.writeToOutput(var1, var11, var3 - var19);
               this.sampleBytesRead += var19;
               this.sampleBytesWritten += var19;
            }
         } else {
            byte[] var29 = this.nalLength.getData();
            var29[0] = 0;
            var29[1] = 0;
            var29[2] = 0;
            int var18 = var2.nalUnitLengthFieldLength;
            int var22 = var2.nalUnitLengthFieldLength;

            while (this.sampleBytesRead < var3) {
               int var25 = this.sampleCurrentNalBytesRemaining;
               if (var25 == 0) {
                  this.writeToTarget(var1, var29, 4 - var22, var18);
                  this.sampleBytesRead += var18;
                  this.nalLength.setPosition(0);
                  this.sampleCurrentNalBytesRemaining = this.nalLength.readUnsignedIntToInt();
                  this.nalStartCode.setPosition(0);
                  var11.sampleData(this.nalStartCode, 4);
                  this.sampleBytesWritten += 4;
               } else {
                  var25 = this.writeToOutput(var1, var11, var25);
                  this.sampleBytesRead += var25;
                  this.sampleBytesWritten += var25;
                  this.sampleCurrentNalBytesRemaining -= var25;
               }
            }
         }

         if ("A_VORBIS".equals(var2.codecId)) {
            this.vorbisNumPageSamples.setPosition(0);
            var11.sampleData(this.vorbisNumPageSamples, 4);
            this.sampleBytesWritten += 4;
         }

         return this.finishWriteSampleData();
      }
   }

   private void writeSubtitleSampleData(ExtractorInput var1, byte[] var2, int var3) throws IOException {
      int var4 = var2.length + var3;
      if (this.subtitleSample.capacity() < var4) {
         this.subtitleSample.reset(Arrays.copyOf(var2, var4 + var3));
      } else {
         System.arraycopy(var2, 0, this.subtitleSample.getData(), 0, var2.length);
      }

      var1.readFully(this.subtitleSample.getData(), var2.length, var3);
      this.subtitleSample.setPosition(0);
      this.subtitleSample.setLimit(var4);
   }

   private int writeToOutput(ExtractorInput var1, TrackOutput var2, int var3) throws IOException {
      int var4 = this.sampleStrippedBytes.bytesLeft();
      if (var4 > 0) {
         var3 = Math.min(var3, var4);
         var2.sampleData(this.sampleStrippedBytes, var3);
      } else {
         var3 = var2.sampleData(var1, var3, false);
      }

      return var3;
   }

   private void writeToTarget(ExtractorInput var1, byte[] var2, int var3, int var4) throws IOException {
      int var5 = Math.min(var4, this.sampleStrippedBytes.bytesLeft());
      var1.readFully(var2, var3 + var5, var4 - var5);
      if (var5 > 0) {
         this.sampleStrippedBytes.readBytes(var2, var3, var5);
      }
   }

   protected void binaryElement(int var1, int var2, ExtractorInput var3) throws IOException {
      if (var1 != 161 && var1 != 163) {
         if (var1 != 165) {
            if (var1 != 16877) {
               if (var1 != 16981) {
                  if (var1 != 18402) {
                     if (var1 != 21419) {
                        if (var1 != 25506) {
                           if (var1 != 30322) {
                              StringBuilder var22 = new StringBuilder(26);
                              var22.append("Unexpected id: ");
                              var22.append(var1);
                              throw ParserException.createForMalformedContainer(var22.toString(), null);
                           }

                           this.assertInTrackEntry(var1);
                           this.currentTrack.projectionData = new byte[var2];
                           var3.readFully(this.currentTrack.projectionData, 0, var2);
                        } else {
                           this.assertInTrackEntry(var1);
                           this.currentTrack.codecPrivate = new byte[var2];
                           var3.readFully(this.currentTrack.codecPrivate, 0, var2);
                        }
                     } else {
                        Arrays.fill(this.seekEntryIdBytes.getData(), (byte)0);
                        var3.readFully(this.seekEntryIdBytes.getData(), 4 - var2, var2);
                        this.seekEntryIdBytes.setPosition(0);
                        this.seekEntryId = (int)this.seekEntryIdBytes.readUnsignedInt();
                     }
                  } else {
                     byte[] var38 = new byte[var2];
                     var3.readFully(var38, 0, var2);
                     this.getCurrentTrack(var1).cryptoData = new TrackOutput.CryptoData(1, var38, 0, 0);
                  }
               } else {
                  this.assertInTrackEntry(var1);
                  this.currentTrack.sampleStrippedBytes = new byte[var2];
                  var3.readFully(this.currentTrack.sampleStrippedBytes, 0, var2);
               }
            } else {
               this.handleBlockAddIDExtraData(this.getCurrentTrack(var1), var3, var2);
            }
         } else {
            if (this.blockState != 2) {
               return;
            }

            this.handleBlockAdditionalData((MatroskaExtractor.Track)this.tracks.get(this.blockTrackNumber), this.blockAdditionalId, var3, var2);
         }
      } else {
         if (this.blockState == 0) {
            this.blockTrackNumber = (int)this.varintReader.readUnsignedVarint(var3, false, true, 8);
            this.blockTrackNumberLength = this.varintReader.getLastLength();
            this.blockDurationUs = -9223372036854775807L;
            this.blockState = 1;
            this.scratch.reset(0);
         }

         MatroskaExtractor.Track var14 = (MatroskaExtractor.Track)this.tracks.get(this.blockTrackNumber);
         if (var14 == null) {
            var3.skipFully(var2 - this.blockTrackNumberLength);
            this.blockState = 0;
            return;
         }

         var14.assertOutputInitialized();
         if (this.blockState == 1) {
            this.readScratch(var3, 3);
            int var5 = (this.scratch.getData()[2] & 6) >> 1;
            if (var5 == 0) {
               this.blockSampleCount = 1;
               int[] var15 = ensureArrayCapacity(this.blockSampleSizes, 1);
               this.blockSampleSizes = var15;
               var15[0] = var2 - this.blockTrackNumberLength - 3;
            } else {
               int var4 = 4;
               this.readScratch(var3, 4);
               int var6 = (this.scratch.getData()[3] & 255) + 1;
               this.blockSampleCount = var6;
               int[] var39 = ensureArrayCapacity(this.blockSampleSizes, var6);
               this.blockSampleSizes = var39;
               if (var5 == 2) {
                  var4 = this.blockTrackNumberLength;
                  var5 = this.blockSampleCount;
                  Arrays.fill(var39, 0, var5, (var2 - var4 - 4) / var5);
               } else if (var5 == 1) {
                  var6 = 0;
                  var5 = 0;

                  while (true) {
                     int var7 = this.blockSampleCount;
                     if (var6 >= var7 - 1) {
                        this.blockSampleSizes[var7 - 1] = var2 - this.blockTrackNumberLength - var4 - var5;
                        break;
                     }

                     this.blockSampleSizes[var6] = 0;
                     var7 = var4;

                     int var8;
                     do {
                        var4 = var7 + 1;
                        this.readScratch(var3, var4);
                        var8 = this.scratch.getData()[var4 - 1] & 255;
                        var39 = this.blockSampleSizes;
                        var39[var6] += var8;
                        var7 = var4;
                     } while (var8 == 255);

                     var5 += var39[var6];
                     var6++;
                  }
               } else {
                  if (var5 != 3) {
                     StringBuilder var21 = new StringBuilder(36);
                     var21.append("Unexpected lacing value: ");
                     var21.append(var5);
                     throw ParserException.createForMalformedContainer(var21.toString(), null);
                  }

                  var6 = 0;
                  var5 = 0;

                  while (true) {
                     int var31 = this.blockSampleCount;
                     if (var6 >= var31 - 1) {
                        this.blockSampleSizes[var31 - 1] = var2 - this.blockTrackNumberLength - var4 - var5;
                        break;
                     }

                     this.blockSampleSizes[var6] = 0;
                     this.readScratch(var3, ++var4);
                     byte[] var41 = this.scratch.getData();
                     int var34 = var4 - 1;
                     if (var41[var34] == 0) {
                        throw ParserException.createForMalformedContainer("No valid varint length mask found", null);
                     }

                     var31 = 0;

                     long var36;
                     while (true) {
                        if (var31 >= 8) {
                           var36 = 0L;
                           break;
                        }

                        int var9 = 1 << 7 - var31;
                        if ((this.scratch.getData()[var34] & var9) != 0) {
                           var4 += var31;
                           this.readScratch(var3, var4);
                           var36 = (long)(~var9 & this.scratch.getData()[var34] & 255);
                           var34++;

                           while (var34 < var4) {
                              var36 = var36 << 8 | (long)(this.scratch.getData()[var34] & 255);
                              var34++;
                           }

                           var36 = var36;
                           if (var6 > 0) {
                              var36 -= (1L << var31 * 7 + 6) - 1L;
                           }
                           break;
                        }

                        var31++;
                     }

                     if (var36 < -2147483648L || var36 > 2147483647L) {
                        throw ParserException.createForMalformedContainer("EBML lacing sample size out of range.", null);
                     }

                     var31 = (int)var36;
                     var39 = this.blockSampleSizes;
                     if (var6 != 0) {
                        var31 += var39[var6 - 1];
                     }

                     var39[var6] = var31;
                     var5 += var39[var6];
                     var6++;
                  }
               }
            }

            byte var19 = this.scratch.getData()[0];
            byte var24 = this.scratch.getData()[1];
            this.blockTimeUs = this.clusterTimecodeUs + this.scaleTimecodeToUs((long)(var19 << 8 | var24 & 255));
            if (var14.type == 2 || var1 == 163 && (this.scratch.getData()[2] & 128) == 128) {
               var19 = 1;
            } else {
               var19 = 0;
            }

            this.blockFlags = var19;
            this.blockState = 2;
            this.blockSampleIndex = 0;
         }

         if (var1 != 163) {
            while (true) {
               var1 = this.blockSampleIndex;
               if (var1 >= this.blockSampleCount) {
                  break;
               }

               int[] var43 = this.blockSampleSizes;
               var43[var1] = this.writeSampleData(var3, var14, var43[var1]);
               this.blockSampleIndex++;
            }
         } else {
            while (true) {
               var1 = this.blockSampleIndex;
               if (var1 >= this.blockSampleCount) {
                  this.blockState = 0;
                  break;
               }

               var1 = this.writeSampleData(var3, var14, this.blockSampleSizes[var1]);
               long var37 = this.blockTimeUs;
               this.commitSampleToOutput(var14, (long)(this.blockSampleIndex * var14.defaultSampleDurationNs / 1000) + var37, this.blockFlags, var1, 0);
               this.blockSampleIndex++;
            }
         }
      }
   }

   protected void endMasterElement(int var1) throws ParserException {
      this.assertInitialized();
      if (var1 != 160) {
         if (var1 != 174) {
            if (var1 != 19899) {
               if (var1 != 25152) {
                  if (var1 != 28032) {
                     if (var1 != 357149030) {
                        if (var1 != 374648427) {
                           if (var1 == 475249515) {
                              if (!this.sentSeekMap) {
                                 this.extractorOutput.seekMap(this.buildSeekMap(this.cueTimesUs, this.cueClusterPositions));
                                 this.sentSeekMap = true;
                              }

                              this.cueTimesUs = null;
                              this.cueClusterPositions = null;
                           }
                        } else {
                           if (this.tracks.size() == 0) {
                              throw ParserException.createForMalformedContainer("No valid tracks were found", null);
                           }

                           this.extractorOutput.endTracks();
                        }
                     } else {
                        if (this.timecodeScale == -9223372036854775807L) {
                           this.timecodeScale = 1000000L;
                        }

                        long var5 = this.durationTimecode;
                        if (var5 != -9223372036854775807L) {
                           this.durationUs = this.scaleTimecodeToUs(var5);
                        }
                     }
                  } else {
                     this.assertInTrackEntry(var1);
                     if (this.currentTrack.hasContentEncryption && this.currentTrack.sampleStrippedBytes != null) {
                        throw ParserException.createForMalformedContainer("Combining encryption and compression is not supported", null);
                     }
                  }
               } else {
                  this.assertInTrackEntry(var1);
                  if (this.currentTrack.hasContentEncryption) {
                     if (this.currentTrack.cryptoData == null) {
                        throw ParserException.createForMalformedContainer("Encrypted Track found but ContentEncKeyID was not found", null);
                     }

                     this.currentTrack.drmInitData = new DrmInitData(
                        new DrmInitData.SchemeData(C.UUID_NIL, "video/webm", this.currentTrack.cryptoData.encryptionKey)
                     );
                  }
               }
            } else {
               var1 = this.seekEntryId;
               if (var1 == -1) {
                  throw ParserException.createForMalformedContainer("Mandatory element SeekID or SeekPosition not found", null);
               }

               long var14 = this.seekEntryPosition;
               if (var14 == -1L) {
                  throw ParserException.createForMalformedContainer("Mandatory element SeekID or SeekPosition not found", null);
               }

               if (var1 == 475249515) {
                  this.cuesContentPosition = var14;
               }
            }
         } else {
            MatroskaExtractor.Track var9 = (MatroskaExtractor.Track)Assertions.checkStateNotNull(this.currentTrack);
            if (var9.codecId == null) {
               throw ParserException.createForMalformedContainer("CodecId is missing in TrackEntry element", null);
            }

            if (isCodecSupported(var9.codecId)) {
               var9.initializeOutput(this.extractorOutput, var9.number);
               this.tracks.put(var9.number, var9);
            }

            this.currentTrack = null;
         }
      } else {
         if (this.blockState != 2) {
            return;
         }

         int var2 = 0;

         for (var1 = 0; var2 < this.blockSampleCount; var2++) {
            var1 += this.blockSampleSizes[var2];
         }

         MatroskaExtractor.Track var16 = (MatroskaExtractor.Track)this.tracks.get(this.blockTrackNumber);
         var16.assertOutputInitialized();

         for (int var12 = 0; var12 < this.blockSampleCount; var12++) {
            long var15 = this.blockTimeUs;
            long var7 = (long)(var16.defaultSampleDurationNs * var12 / 1000);
            int var4 = this.blockFlags;
            int var3 = var4;
            if (var12 == 0) {
               var3 = var4;
               if (!this.blockHasReferenceBlock) {
                  var3 = var4 | 1;
               }
            }

            var4 = this.blockSampleSizes[var12];
            var1 -= var4;
            this.commitSampleToOutput(var16, var7 + var15, var3, var4, var1);
         }

         this.blockState = 0;
      }
   }

   protected void floatElement(int var1, double var2) throws ParserException {
      if (var1 != 181) {
         if (var1 != 17545) {
            switch (var1) {
               case 21969:
                  this.getCurrentTrack(var1).primaryRChromaticityX = (float)var2;
                  break;
               case 21970:
                  this.getCurrentTrack(var1).primaryRChromaticityY = (float)var2;
                  break;
               case 21971:
                  this.getCurrentTrack(var1).primaryGChromaticityX = (float)var2;
                  break;
               case 21972:
                  this.getCurrentTrack(var1).primaryGChromaticityY = (float)var2;
                  break;
               case 21973:
                  this.getCurrentTrack(var1).primaryBChromaticityX = (float)var2;
                  break;
               case 21974:
                  this.getCurrentTrack(var1).primaryBChromaticityY = (float)var2;
                  break;
               case 21975:
                  this.getCurrentTrack(var1).whitePointChromaticityX = (float)var2;
                  break;
               case 21976:
                  this.getCurrentTrack(var1).whitePointChromaticityY = (float)var2;
                  break;
               case 21977:
                  this.getCurrentTrack(var1).maxMasteringLuminance = (float)var2;
                  break;
               case 21978:
                  this.getCurrentTrack(var1).minMasteringLuminance = (float)var2;
                  break;
               default:
                  switch (var1) {
                     case 30323:
                        this.getCurrentTrack(var1).projectionPoseYaw = (float)var2;
                        break;
                     case 30324:
                        this.getCurrentTrack(var1).projectionPosePitch = (float)var2;
                        break;
                     case 30325:
                        this.getCurrentTrack(var1).projectionPoseRoll = (float)var2;
                  }
            }
         } else {
            this.durationTimecode = (long)var2;
         }
      } else {
         this.getCurrentTrack(var1).sampleRate = (int)var2;
      }
   }

   protected MatroskaExtractor.Track getCurrentTrack(int var1) throws ParserException {
      this.assertInTrackEntry(var1);
      return this.currentTrack;
   }

   protected int getElementType(int var1) {
      switch (var1) {
         case 131:
         case 136:
         case 155:
         case 159:
         case 176:
         case 179:
         case 186:
         case 215:
         case 231:
         case 238:
         case 241:
         case 251:
         case 16871:
         case 16980:
         case 17029:
         case 17143:
         case 18401:
         case 18408:
         case 20529:
         case 20530:
         case 21420:
         case 21432:
         case 21680:
         case 21682:
         case 21690:
         case 21930:
         case 21945:
         case 21946:
         case 21947:
         case 21948:
         case 21949:
         case 21998:
         case 22186:
         case 22203:
         case 25188:
         case 30321:
         case 2352003:
         case 2807729:
            return 2;
         case 134:
         case 17026:
         case 21358:
         case 2274716:
            return 3;
         case 160:
         case 166:
         case 174:
         case 183:
         case 187:
         case 224:
         case 225:
         case 16868:
         case 18407:
         case 19899:
         case 20532:
         case 20533:
         case 21936:
         case 21968:
         case 25152:
         case 28032:
         case 30113:
         case 30320:
         case 290298740:
         case 357149030:
         case 374648427:
         case 408125543:
         case 440786851:
         case 475249515:
         case 524531317:
            return 1;
         case 161:
         case 163:
         case 165:
         case 16877:
         case 16981:
         case 18402:
         case 21419:
         case 25506:
         case 30322:
            return 4;
         case 181:
         case 17545:
         case 21969:
         case 21970:
         case 21971:
         case 21972:
         case 21973:
         case 21974:
         case 21975:
         case 21976:
         case 21977:
         case 21978:
         case 30323:
         case 30324:
         case 30325:
            return 5;
         default:
            return 0;
      }
   }

   protected void handleBlockAddIDExtraData(MatroskaExtractor.Track var1, ExtractorInput var2, int var3) throws IOException {
      if (var1.blockAddIdType != 1685485123 && var1.blockAddIdType != 1685480259) {
         var2.skipFully(var3);
      } else {
         var1.dolbyVisionConfigBytes = new byte[var3];
         var2.readFully(var1.dolbyVisionConfigBytes, 0, var3);
      }
   }

   protected void handleBlockAdditionalData(MatroskaExtractor.Track var1, int var2, ExtractorInput var3, int var4) throws IOException {
      if (var2 == 4 && "V_VP9".equals(var1.codecId)) {
         this.blockAdditionalData.reset(var4);
         var3.readFully(this.blockAdditionalData.getData(), 0, var4);
      } else {
         var3.skipFully(var4);
      }
   }

   @Override
   public final void init(ExtractorOutput var1) {
      this.extractorOutput = var1;
   }

   protected void integerElement(int var1, long var2) throws ParserException {
      if (var1 != 20529) {
         if (var1 != 20530) {
            boolean var5 = false;
            boolean var6 = false;
            switch (var1) {
               case 131:
                  this.getCurrentTrack(var1).type = (int)var2;
                  break;
               case 136:
                  MatroskaExtractor.Track var18 = this.getCurrentTrack(var1);
                  if (var2 == 1L) {
                     var5 = true;
                  }

                  var18.flagDefault = var5;
                  break;
               case 155:
                  this.blockDurationUs = this.scaleTimecodeToUs(var2);
                  break;
               case 159:
                  this.getCurrentTrack(var1).channelCount = (int)var2;
                  break;
               case 176:
                  this.getCurrentTrack(var1).width = (int)var2;
                  break;
               case 179:
                  this.assertInCues(var1);
                  this.cueTimesUs.add(this.scaleTimecodeToUs(var2));
                  break;
               case 186:
                  this.getCurrentTrack(var1).height = (int)var2;
                  break;
               case 215:
                  this.getCurrentTrack(var1).number = (int)var2;
                  break;
               case 231:
                  this.clusterTimecodeUs = this.scaleTimecodeToUs(var2);
                  break;
               case 238:
                  this.blockAdditionalId = (int)var2;
                  break;
               case 241:
                  if (!this.seenClusterPositionForCurrentCuePoint) {
                     this.assertInCues(var1);
                     this.cueClusterPositions.add(var2);
                     this.seenClusterPositionForCurrentCuePoint = true;
                  }
                  break;
               case 251:
                  this.blockHasReferenceBlock = true;
                  break;
               case 16871:
                  this.getCurrentTrack(var1).blockAddIdType = (int)var2;
                  break;
               case 16980:
                  if (var2 != 3L) {
                     StringBuilder var17 = new StringBuilder(50);
                     var17.append("ContentCompAlgo ");
                     var17.append(var2);
                     var17.append(" not supported");
                     throw ParserException.createForMalformedContainer(var17.toString(), null);
                  }
                  break;
               case 17029:
                  if (var2 < 1L || var2 > 2L) {
                     StringBuilder var16 = new StringBuilder(53);
                     var16.append("DocTypeReadVersion ");
                     var16.append(var2);
                     var16.append(" not supported");
                     throw ParserException.createForMalformedContainer(var16.toString(), null);
                  }
                  break;
               case 17143:
                  if (var2 != 1L) {
                     StringBuilder var15 = new StringBuilder(50);
                     var15.append("EBMLReadVersion ");
                     var15.append(var2);
                     var15.append(" not supported");
                     throw ParserException.createForMalformedContainer(var15.toString(), null);
                  }
                  break;
               case 18401:
                  if (var2 != 5L) {
                     StringBuilder var14 = new StringBuilder(49);
                     var14.append("ContentEncAlgo ");
                     var14.append(var2);
                     var14.append(" not supported");
                     throw ParserException.createForMalformedContainer(var14.toString(), null);
                  }
                  break;
               case 18408:
                  if (var2 != 1L) {
                     StringBuilder var13 = new StringBuilder(56);
                     var13.append("AESSettingsCipherMode ");
                     var13.append(var2);
                     var13.append(" not supported");
                     throw ParserException.createForMalformedContainer(var13.toString(), null);
                  }
                  break;
               case 21420:
                  this.seekEntryPosition = var2 + this.segmentContentPosition;
                  break;
               case 21432:
                  int var4 = (int)var2;
                  this.assertInTrackEntry(var1);
                  if (var4 != 0) {
                     if (var4 != 1) {
                        if (var4 != 3) {
                           if (var4 == 15) {
                              this.currentTrack.stereoMode = 3;
                           }
                        } else {
                           this.currentTrack.stereoMode = 1;
                        }
                     } else {
                        this.currentTrack.stereoMode = 2;
                     }
                  } else {
                     this.currentTrack.stereoMode = 0;
                  }
                  break;
               case 21680:
                  this.getCurrentTrack(var1).displayWidth = (int)var2;
                  break;
               case 21682:
                  this.getCurrentTrack(var1).displayUnit = (int)var2;
                  break;
               case 21690:
                  this.getCurrentTrack(var1).displayHeight = (int)var2;
                  break;
               case 21930:
                  MatroskaExtractor.Track var7 = this.getCurrentTrack(var1);
                  var5 = var6;
                  if (var2 == 1L) {
                     var5 = true;
                  }

                  var7.flagForced = var5;
                  break;
               case 21998:
                  this.getCurrentTrack(var1).maxBlockAdditionId = (int)var2;
                  break;
               case 22186:
                  this.getCurrentTrack(var1).codecDelayNs = var2;
                  break;
               case 22203:
                  this.getCurrentTrack(var1).seekPreRollNs = var2;
                  break;
               case 25188:
                  this.getCurrentTrack(var1).audioBitDepth = (int)var2;
                  break;
               case 30321:
                  this.assertInTrackEntry(var1);
                  var1 = (int)var2;
                  if (var1 != 0) {
                     if (var1 != 1) {
                        if (var1 != 2) {
                           if (var1 == 3) {
                              this.currentTrack.projectionType = 3;
                           }
                        } else {
                           this.currentTrack.projectionType = 2;
                        }
                     } else {
                        this.currentTrack.projectionType = 1;
                     }
                  } else {
                     this.currentTrack.projectionType = 0;
                  }
                  break;
               case 2352003:
                  this.getCurrentTrack(var1).defaultSampleDurationNs = (int)var2;
                  break;
               case 2807729:
                  this.timecodeScale = var2;
                  break;
               default:
                  switch (var1) {
                     case 21945:
                        this.assertInTrackEntry(var1);
                        var1 = (int)var2;
                        if (var1 != 1) {
                           if (var1 == 2) {
                              this.currentTrack.colorRange = 1;
                           }
                        } else {
                           this.currentTrack.colorRange = 2;
                        }
                        break;
                     case 21946:
                        this.assertInTrackEntry(var1);
                        var1 = ColorInfo.isoTransferCharacteristicsToColorTransfer((int)var2);
                        if (var1 != -1) {
                           this.currentTrack.colorTransfer = var1;
                        }
                        break;
                     case 21947:
                        this.assertInTrackEntry(var1);
                        this.currentTrack.hasColorInfo = true;
                        var1 = ColorInfo.isoColorPrimariesToColorSpace((int)var2);
                        if (var1 != -1) {
                           this.currentTrack.colorSpace = var1;
                        }
                        break;
                     case 21948:
                        this.getCurrentTrack(var1).maxContentLuminance = (int)var2;
                        break;
                     case 21949:
                        this.getCurrentTrack(var1).maxFrameAverageLuminance = (int)var2;
                  }
            }
         } else if (var2 != 1L) {
            StringBuilder var19 = new StringBuilder(55);
            var19.append("ContentEncodingScope ");
            var19.append(var2);
            var19.append(" not supported");
            throw ParserException.createForMalformedContainer(var19.toString(), null);
         }
      } else if (var2 != 0L) {
         StringBuilder var20 = new StringBuilder(55);
         var20.append("ContentEncodingOrder ");
         var20.append(var2);
         var20.append(" not supported");
         throw ParserException.createForMalformedContainer(var20.toString(), null);
      }
   }

   protected boolean isLevel1Element(int var1) {
      boolean var2;
      if (var1 != 357149030 && var1 != 524531317 && var1 != 475249515 && var1 != 374648427) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   @Override
   public final int read(ExtractorInput var1, PositionHolder var2) throws IOException {
      int var3 = 0;
      this.haveOutputSample = false;
      boolean var4 = true;

      while (var4 && !this.haveOutputSample) {
         boolean var5 = this.reader.read(var1);
         var4 = var5;
         if (var5) {
            var4 = var5;
            if (this.maybeSeekForCues(var2, var1.getPosition())) {
               return 1;
            }
         }
      }

      if (var4) {
         return 0;
      } else {
         while (var3 < this.tracks.size()) {
            MatroskaExtractor.Track var6 = (MatroskaExtractor.Track)this.tracks.valueAt(var3);
            var6.assertOutputInitialized();
            var6.outputPendingSampleMetadata();
            var3++;
         }

         return -1;
      }
   }

   @Override
   public final void release() {
   }

   @Override
   public void seek(long var1, long var3) {
      this.clusterTimecodeUs = -9223372036854775807L;
      int var5 = 0;
      this.blockState = 0;
      this.reader.reset();
      this.varintReader.reset();
      this.resetWriteSampleData();

      while (var5 < this.tracks.size()) {
         ((MatroskaExtractor.Track)this.tracks.valueAt(var5)).reset();
         var5++;
      }
   }

   @Override
   public final boolean sniff(ExtractorInput var1) throws IOException {
      return new Sniffer().sniff(var1);
   }

   protected void startMasterElement(int var1, long var2, long var4) throws ParserException {
      this.assertInitialized();
      if (var1 != 160) {
         if (var1 != 174) {
            if (var1 != 187) {
               if (var1 != 19899) {
                  if (var1 != 20533) {
                     if (var1 != 21968) {
                        if (var1 != 408125543) {
                           if (var1 != 475249515) {
                              if (var1 == 524531317 && !this.sentSeekMap) {
                                 if (this.seekForCuesEnabled && this.cuesContentPosition != -1L) {
                                    this.seekForCues = true;
                                 } else {
                                    this.extractorOutput.seekMap(new SeekMap.Unseekable(this.durationUs));
                                    this.sentSeekMap = true;
                                 }
                              }
                           } else {
                              this.cueTimesUs = new LongArray();
                              this.cueClusterPositions = new LongArray();
                           }
                        } else {
                           long var6 = this.segmentContentPosition;
                           if (var6 != -1L && var6 != var2) {
                              throw ParserException.createForMalformedContainer("Multiple Segment elements not supported", null);
                           }

                           this.segmentContentPosition = var2;
                           this.segmentContentSize = var4;
                        }
                     } else {
                        this.getCurrentTrack(var1).hasColorInfo = true;
                     }
                  } else {
                     this.getCurrentTrack(var1).hasContentEncryption = true;
                  }
               } else {
                  this.seekEntryId = -1;
                  this.seekEntryPosition = -1L;
               }
            } else {
               this.seenClusterPositionForCurrentCuePoint = false;
            }
         } else {
            this.currentTrack = new MatroskaExtractor.Track();
         }
      } else {
         this.blockHasReferenceBlock = false;
      }
   }

   protected void stringElement(int var1, String var2) throws ParserException {
      if (var1 != 134) {
         if (var1 != 17026) {
            if (var1 != 21358) {
               if (var1 == 2274716) {
                  this.getCurrentTrack(var1).language = var2;
               }
            } else {
               this.getCurrentTrack(var1).name = var2;
            }
         } else if (!"webm".equals(var2) && !"matroska".equals(var2)) {
            StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 22);
            var3.append("DocType ");
            var3.append(var2);
            var3.append(" not supported");
            throw ParserException.createForMalformedContainer(var3.toString(), null);
         }
      } else {
         this.getCurrentTrack(var1).codecId = var2;
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface Flags {
   }

   private final class InnerEbmlProcessor implements EbmlProcessor {
      final MatroskaExtractor this$0;

      private InnerEbmlProcessor(MatroskaExtractor var1) {
         this.this$0 = var1;
      }

      @Override
      public void binaryElement(int var1, int var2, ExtractorInput var3) throws IOException {
         this.this$0.binaryElement(var1, var2, var3);
      }

      @Override
      public void endMasterElement(int var1) throws ParserException {
         this.this$0.endMasterElement(var1);
      }

      @Override
      public void floatElement(int var1, double var2) throws ParserException {
         this.this$0.floatElement(var1, var2);
      }

      @Override
      public int getElementType(int var1) {
         return this.this$0.getElementType(var1);
      }

      @Override
      public void integerElement(int var1, long var2) throws ParserException {
         this.this$0.integerElement(var1, var2);
      }

      @Override
      public boolean isLevel1Element(int var1) {
         return this.this$0.isLevel1Element(var1);
      }

      @Override
      public void startMasterElement(int var1, long var2, long var4) throws ParserException {
         this.this$0.startMasterElement(var1, var2, var4);
      }

      @Override
      public void stringElement(int var1, String var2) throws ParserException {
         this.this$0.stringElement(var1, var2);
      }
   }

   protected static final class Track {
      private static final int DEFAULT_MAX_CLL = 1000;
      private static final int DEFAULT_MAX_FALL = 200;
      private static final int DISPLAY_UNIT_PIXELS = 0;
      private static final int MAX_CHROMATICITY = 50000;
      public int audioBitDepth;
      private int blockAddIdType;
      public int channelCount;
      public long codecDelayNs;
      public String codecId;
      public byte[] codecPrivate;
      public int colorRange;
      public int colorSpace;
      public int colorTransfer;
      public TrackOutput.CryptoData cryptoData;
      public int defaultSampleDurationNs;
      public int displayHeight;
      public int displayUnit;
      public int displayWidth;
      public byte[] dolbyVisionConfigBytes;
      public DrmInitData drmInitData;
      public boolean flagDefault;
      public boolean flagForced;
      public boolean hasColorInfo;
      public boolean hasContentEncryption;
      public int height;
      private String language;
      public int maxBlockAdditionId;
      public int maxContentLuminance;
      public int maxFrameAverageLuminance;
      public float maxMasteringLuminance;
      public float minMasteringLuminance;
      public int nalUnitLengthFieldLength;
      public String name;
      public int number;
      public TrackOutput output;
      public float primaryBChromaticityX;
      public float primaryBChromaticityY;
      public float primaryGChromaticityX;
      public float primaryGChromaticityY;
      public float primaryRChromaticityX;
      public float primaryRChromaticityY;
      public byte[] projectionData;
      public float projectionPosePitch;
      public float projectionPoseRoll;
      public float projectionPoseYaw;
      public int projectionType;
      public int sampleRate;
      public byte[] sampleStrippedBytes;
      public long seekPreRollNs;
      public int stereoMode;
      public TrueHdSampleRechunker trueHdSampleRechunker;
      public int type;
      public float whitePointChromaticityX;
      public float whitePointChromaticityY;
      public int width = -1;

      protected Track() {
         this.height = -1;
         this.displayWidth = -1;
         this.displayHeight = -1;
         this.displayUnit = 0;
         this.projectionType = -1;
         this.projectionPoseYaw = 0.0F;
         this.projectionPosePitch = 0.0F;
         this.projectionPoseRoll = 0.0F;
         this.projectionData = null;
         this.stereoMode = -1;
         this.hasColorInfo = false;
         this.colorSpace = -1;
         this.colorTransfer = -1;
         this.colorRange = -1;
         this.maxContentLuminance = 1000;
         this.maxFrameAverageLuminance = 200;
         this.primaryRChromaticityX = -1.0F;
         this.primaryRChromaticityY = -1.0F;
         this.primaryGChromaticityX = -1.0F;
         this.primaryGChromaticityY = -1.0F;
         this.primaryBChromaticityX = -1.0F;
         this.primaryBChromaticityY = -1.0F;
         this.whitePointChromaticityX = -1.0F;
         this.whitePointChromaticityY = -1.0F;
         this.maxMasteringLuminance = -1.0F;
         this.minMasteringLuminance = -1.0F;
         this.channelCount = 1;
         this.audioBitDepth = -1;
         this.sampleRate = 8000;
         this.codecDelayNs = 0L;
         this.seekPreRollNs = 0L;
         this.flagDefault = true;
         this.language = "eng";
      }

      @EnsuresNonNull({"output"})
      private void assertOutputInitialized() {
         Assertions.checkNotNull(this.output);
      }

      @EnsuresNonNull({"codecPrivate"})
      private byte[] getCodecPrivate(String var1) throws ParserException {
         byte[] var2 = this.codecPrivate;
         if (var2 == null) {
            var1 = String.valueOf(var1);
            if (var1.length() != 0) {
               var1 = "Missing CodecPrivate for codec ".concat(var1);
            } else {
               var1 = new String("Missing CodecPrivate for codec ");
            }

            throw ParserException.createForMalformedContainer(var1, null);
         } else {
            return var2;
         }
      }

      private byte[] getHdrStaticInfo() {
         if (this.primaryRChromaticityX != -1.0F
            && this.primaryRChromaticityY != -1.0F
            && this.primaryGChromaticityX != -1.0F
            && this.primaryGChromaticityY != -1.0F
            && this.primaryBChromaticityX != -1.0F
            && this.primaryBChromaticityY != -1.0F
            && this.whitePointChromaticityX != -1.0F
            && this.whitePointChromaticityY != -1.0F
            && this.maxMasteringLuminance != -1.0F
            && this.minMasteringLuminance != -1.0F) {
            byte[] var2 = new byte[25];
            ByteBuffer var1 = ByteBuffer.wrap(var2).order(ByteOrder.LITTLE_ENDIAN);
            var1.put((byte)0);
            var1.putShort((short)((int)(this.primaryRChromaticityX * 50000.0F + 0.5F)));
            var1.putShort((short)((int)(this.primaryRChromaticityY * 50000.0F + 0.5F)));
            var1.putShort((short)((int)(this.primaryGChromaticityX * 50000.0F + 0.5F)));
            var1.putShort((short)((int)(this.primaryGChromaticityY * 50000.0F + 0.5F)));
            var1.putShort((short)((int)(this.primaryBChromaticityX * 50000.0F + 0.5F)));
            var1.putShort((short)((int)(this.primaryBChromaticityY * 50000.0F + 0.5F)));
            var1.putShort((short)((int)(this.whitePointChromaticityX * 50000.0F + 0.5F)));
            var1.putShort((short)((int)(this.whitePointChromaticityY * 50000.0F + 0.5F)));
            var1.putShort((short)((int)(this.maxMasteringLuminance + 0.5F)));
            var1.putShort((short)((int)(this.minMasteringLuminance + 0.5F)));
            var1.putShort((short)this.maxContentLuminance);
            var1.putShort((short)this.maxFrameAverageLuminance);
            return var2;
         } else {
            return null;
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      private static Pair<String, List<byte[]>> parseFourCcPrivate(ParsableByteArray var0) throws ParserException {
         long var2;
         try {
            var0.skipBytes(16);
            var2 = var0.readLittleEndianUnsignedInt();
         } catch (ArrayIndexOutOfBoundsException var10) {
            boolean var10001 = false;
            throw ParserException.createForMalformedContainer("Error parsing FourCC private data", null);
         }

         if (var2 == 1482049860L) {
            try {
               return new Pair("video/divx", null);
            } catch (ArrayIndexOutOfBoundsException var4) {
               boolean var12 = false;
            }
         } else if (var2 == 859189832L) {
            try {
               return new Pair("video/3gpp", null);
            } catch (ArrayIndexOutOfBoundsException var5) {
               boolean var13 = false;
            }
         } else {
            if (var2 != 826496599L) {
               Log.w("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
               return new Pair("video/x-unknown", null);
            }

            int var1;
            try {
               var1 = var0.getPosition() + 20;
               var11 = var0.getData();
            } catch (ArrayIndexOutOfBoundsException var8) {
               boolean var14 = false;
               throw ParserException.createForMalformedContainer("Error parsing FourCC private data", null);
            }

            while (true) {
               try {
                  if (var1 >= var11.length - 4) {
                     break;
                  }
               } catch (ArrayIndexOutOfBoundsException var9) {
                  boolean var15 = false;
                  throw ParserException.createForMalformedContainer("Error parsing FourCC private data", null);
               }

               if (var11[var1] == 0 && var11[var1 + 1] == 0 && var11[var1 + 2] == 1 && var11[var1 + 3] == 15) {
                  try {
                     return new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(var11, var1, var11.length)));
                  } catch (ArrayIndexOutOfBoundsException var6) {
                     boolean var16 = false;
                     throw ParserException.createForMalformedContainer("Error parsing FourCC private data", null);
                  }
               }

               var1++;
            }

            try {
               throw ParserException.createForMalformedContainer("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException var7) {
               boolean var17 = false;
            }
         }

         throw ParserException.createForMalformedContainer("Error parsing FourCC private data", null);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      private static boolean parseMsAcmCodecPrivate(ParsableByteArray var0) throws ParserException {
         int var1;
         try {
            var1 = var0.readLittleEndianUnsignedShort();
         } catch (ArrayIndexOutOfBoundsException var8) {
            boolean var10001 = false;
            throw ParserException.createForMalformedContainer("Error parsing MS/ACM codec private", null);
         }

         boolean var6 = true;
         if (var1 == 1) {
            return true;
         } else if (var1 != 65534) {
            return false;
         } else {
            long var2;
            long var4;
            try {
               var0.setPosition(24);
               if (var0.readLong() != MatroskaExtractor.WAVE_SUBFORMAT_PCM.getMostSignificantBits()) {
                  return false;
               }

               var4 = var0.readLong();
               var2 = MatroskaExtractor.WAVE_SUBFORMAT_PCM.getLeastSignificantBits();
            } catch (ArrayIndexOutOfBoundsException var7) {
               boolean var9 = false;
               throw ParserException.createForMalformedContainer("Error parsing MS/ACM codec private", null);
            }

            return var4 == var2 ? var6 : false;
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      private static List<byte[]> parseVorbisCodecPrivate(byte[] var0) throws ParserException {
         if (var0[0] == 2) {
            int var1 = 1;

            short var2;
            for (var2 = 0; (var0[var1] & 255) == 255; var1++) {
               var2 += 255;
            }

            int var3 = var1 + 1;
            int var4 = var2 + (var0[var1] & 255);
            int var14 = 0;

            for (var2 = var3; (var0[var2] & 255) == 255; var2++) {
               var14 += 255;
            }

            var3 = var2 + 1;
            byte var17 = var0[var2];
            if (var0[var3] == 1) {
               byte[] var6;
               try {
                  var6 = new byte[var4];
                  System.arraycopy(var0, var3, var6, 0, var4);
               } catch (ArrayIndexOutOfBoundsException var10) {
                  boolean var10001 = false;
                  throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
               }

               var3 += var4;
               if (var0[var3] == 3) {
                  var14 = var3 + var14 + (var17 & 255);
                  if (var0[var14] == 5) {
                     try {
                        byte[] var5 = new byte[var0.length - var14];
                        System.arraycopy(var0, var14, var5, 0, var0.length - var14);
                        ArrayList var13 = new ArrayList(2);
                        var13.add(var6);
                        var13.add(var5);
                        return var13;
                     } catch (ArrayIndexOutOfBoundsException var7) {
                        boolean var20 = false;
                     }
                  } else {
                     try {
                        throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                     } catch (ArrayIndexOutOfBoundsException var8) {
                        boolean var21 = false;
                     }
                  }
               } else {
                  try {
                     throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                  } catch (ArrayIndexOutOfBoundsException var9) {
                     boolean var22 = false;
                  }
               }
            } else {
               try {
                  throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
               } catch (ArrayIndexOutOfBoundsException var11) {
                  boolean var23 = false;
               }
            }
         } else {
            try {
               throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
            } catch (ArrayIndexOutOfBoundsException var12) {
               boolean var24 = false;
            }
         }

         throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
      }

      @EnsuresNonNull({"this.output"})
      @RequiresNonNull({"codecId"})
      public void initializeOutput(ExtractorOutput var1, int var2) throws ParserException {
         byte var5;
         label359: {
            String var11 = this.codecId;
            var11.hashCode();
            switch (var11.hashCode()) {
               case -2095576542:
                  if (var11.equals("V_MPEG4/ISO/AP")) {
                     var5 = 0;
                     break label359;
                  }
                  break;
               case -2095575984:
                  if (var11.equals("V_MPEG4/ISO/SP")) {
                     var5 = 1;
                     break label359;
                  }
                  break;
               case -1985379776:
                  if (var11.equals("A_MS/ACM")) {
                     var5 = 2;
                     break label359;
                  }
                  break;
               case -1784763192:
                  if (var11.equals("A_TRUEHD")) {
                     var5 = 3;
                     break label359;
                  }
                  break;
               case -1730367663:
                  if (var11.equals("A_VORBIS")) {
                     var5 = 4;
                     break label359;
                  }
                  break;
               case -1482641358:
                  if (var11.equals("A_MPEG/L2")) {
                     var5 = 5;
                     break label359;
                  }
                  break;
               case -1482641357:
                  if (var11.equals("A_MPEG/L3")) {
                     var5 = 6;
                     break label359;
                  }
                  break;
               case -1373388978:
                  if (var11.equals("V_MS/VFW/FOURCC")) {
                     var5 = 7;
                     break label359;
                  }
                  break;
               case -933872740:
                  if (var11.equals("S_DVBSUB")) {
                     var5 = 8;
                     break label359;
                  }
                  break;
               case -538363189:
                  if (var11.equals("V_MPEG4/ISO/ASP")) {
                     var5 = 9;
                     break label359;
                  }
                  break;
               case -538363109:
                  if (var11.equals("V_MPEG4/ISO/AVC")) {
                     var5 = 10;
                     break label359;
                  }
                  break;
               case -425012669:
                  if (var11.equals("S_VOBSUB")) {
                     var5 = 11;
                     break label359;
                  }
                  break;
               case -356037306:
                  if (var11.equals("A_DTS/LOSSLESS")) {
                     var5 = 12;
                     break label359;
                  }
                  break;
               case 62923557:
                  if (var11.equals("A_AAC")) {
                     var5 = 13;
                     break label359;
                  }
                  break;
               case 62923603:
                  if (var11.equals("A_AC3")) {
                     var5 = 14;
                     break label359;
                  }
                  break;
               case 62927045:
                  if (var11.equals("A_DTS")) {
                     var5 = 15;
                     break label359;
                  }
                  break;
               case 82318131:
                  if (var11.equals("V_AV1")) {
                     var5 = 16;
                     break label359;
                  }
                  break;
               case 82338133:
                  if (var11.equals("V_VP8")) {
                     var5 = 17;
                     break label359;
                  }
                  break;
               case 82338134:
                  if (var11.equals("V_VP9")) {
                     var5 = 18;
                     break label359;
                  }
                  break;
               case 99146302:
                  if (var11.equals("S_HDMV/PGS")) {
                     var5 = 19;
                     break label359;
                  }
                  break;
               case 444813526:
                  if (var11.equals("V_THEORA")) {
                     var5 = 20;
                     break label359;
                  }
                  break;
               case 542569478:
                  if (var11.equals("A_DTS/EXPRESS")) {
                     var5 = 21;
                     break label359;
                  }
                  break;
               case 635596514:
                  if (var11.equals("A_PCM/FLOAT/IEEE")) {
                     var5 = 22;
                     break label359;
                  }
                  break;
               case 725948237:
                  if (var11.equals("A_PCM/INT/BIG")) {
                     var5 = 23;
                     break label359;
                  }
                  break;
               case 725957860:
                  if (var11.equals("A_PCM/INT/LIT")) {
                     var5 = 24;
                     break label359;
                  }
                  break;
               case 738597099:
                  if (var11.equals("S_TEXT/ASS")) {
                     var5 = 25;
                     break label359;
                  }
                  break;
               case 855502857:
                  if (var11.equals("V_MPEGH/ISO/HEVC")) {
                     var5 = 26;
                     break label359;
                  }
                  break;
               case 1045209816:
                  if (var11.equals("S_TEXT/WEBVTT")) {
                     var5 = 27;
                     break label359;
                  }
                  break;
               case 1422270023:
                  if (var11.equals("S_TEXT/UTF8")) {
                     var5 = 28;
                     break label359;
                  }
                  break;
               case 1809237540:
                  if (var11.equals("V_MPEG2")) {
                     var5 = 29;
                     break label359;
                  }
                  break;
               case 1950749482:
                  if (var11.equals("A_EAC3")) {
                     var5 = 30;
                     break label359;
                  }
                  break;
               case 1950789798:
                  if (var11.equals("A_FLAC")) {
                     var5 = 31;
                     break label359;
                  }
                  break;
               case 1951062397:
                  if (var11.equals("A_OPUS")) {
                     var5 = 32;
                     break label359;
                  }
            }

            var5 = -1;
         }

         int var6;
         String var12;
         Object var13;
         Object var16;
         String var36;
         label319: {
            String var14;
            label318: {
               label384: {
                  label314: {
                     label385: {
                        label386: {
                           label305: {
                              label304: {
                                 var14 = "audio/raw";
                                 var16 = null;
                                 switch (var5) {
                                    case 0:
                                    case 1:
                                    case 9:
                                       byte[] var47 = this.codecPrivate;
                                       if (var47 == null) {
                                          var36 = null;
                                       } else {
                                          var36 = Collections.<byte[]>singletonList(var47);
                                       }

                                       var56 = "video/mp4v-es";
                                       break;
                                    case 2:
                                       if (parseMsAcmCodecPrivate(new ParsableByteArray(this.getCodecPrivate(this.codecId)))) {
                                          var6 = Util.getPcmEncoding(this.audioBitDepth);
                                          var5 = var6;
                                          if (var6 != 0) {
                                             break label385;
                                          }

                                          var5 = this.audioBitDepth;
                                          StringBuilder var45 = new StringBuilder("audio/x-unknown".length() + 60);
                                          var45.append("Unsupported PCM bit depth: ");
                                          var45.append(var5);
                                          var45.append(". Setting mimeType to ");
                                          var45.append("audio/x-unknown");
                                          Log.w("MatroskaExtractor", var45.toString());
                                       } else {
                                          if ("audio/x-unknown".length() != 0) {
                                             var36 = "Non-PCM MS/ACM is unsupported. Setting mimeType to ".concat("audio/x-unknown");
                                          } else {
                                             var36 = new String("Non-PCM MS/ACM is unsupported. Setting mimeType to ");
                                          }

                                          Log.w("MatroskaExtractor", var36);
                                       }
                                       break label305;
                                    case 3:
                                       this.trueHdSampleRechunker = new TrueHdSampleRechunker();
                                       var36 = "audio/true-hd";
                                       break label304;
                                    case 4:
                                       var13 = parseVorbisCodecPrivate(this.getCodecPrivate(this.codecId));
                                       var12 = "audio/vorbis";
                                       var36 = null;
                                       var6 = -1;
                                       var5 = (short)8192;
                                       break label319;
                                    case 5:
                                       var12 = "audio/mpeg-L2";
                                       break label314;
                                    case 6:
                                       var12 = "audio/mpeg";
                                       break label314;
                                    case 7:
                                       Pair var44 = parseFourCcPrivate(new ParsableByteArray(this.getCodecPrivate(this.codecId)));
                                       var56 = (String)var44.first;
                                       var36 = (List)var44.second;
                                       break;
                                    case 8:
                                       byte[] var43 = new byte[4];
                                       System.arraycopy(this.getCodecPrivate(this.codecId), 0, var43, 0, 4);
                                       var36 = ImmutableList.of(var43);
                                       var56 = "application/dvbsubs";
                                       break;
                                    case 10:
                                       AvcConfig var54 = AvcConfig.parse(new ParsableByteArray(this.getCodecPrivate(this.codecId)));
                                       var39 = var54.initializationData;
                                       this.nalUnitLengthFieldLength = var54.nalUnitLengthFieldLength;
                                       var57 = var54.codecs;
                                       var12 = "video/avc";
                                       break label384;
                                    case 11:
                                       var36 = ImmutableList.of(this.getCodecPrivate(this.codecId));
                                       var12 = null;
                                       var56 = "application/vobsub";
                                       break label386;
                                    case 12:
                                       var36 = "audio/vnd.dts.hd";
                                       break label304;
                                    case 13:
                                       var36 = Collections.<byte[]>singletonList(this.getCodecPrivate(this.codecId));
                                       AacUtil.Config var53 = AacUtil.parseAudioSpecificConfig(this.codecPrivate);
                                       this.sampleRate = var53.sampleRateHz;
                                       this.channelCount = var53.channelCount;
                                       var12 = var53.codecs;
                                       var56 = "audio/mp4a-latm";
                                       break label386;
                                    case 14:
                                       var36 = "audio/ac3";
                                       break label304;
                                    case 15:
                                    case 21:
                                       var36 = "audio/vnd.dts";
                                       break label304;
                                    case 16:
                                       var36 = "video/av01";
                                       break label304;
                                    case 17:
                                       var36 = "video/x-vnd.on2.vp8";
                                       break label304;
                                    case 18:
                                       var36 = "video/x-vnd.on2.vp9";
                                       break label304;
                                    case 19:
                                       var36 = null;
                                       var12 = null;
                                       var56 = "application/pgs";
                                       break label386;
                                    case 20:
                                       var36 = "video/x-unknown";
                                       break label304;
                                    case 22:
                                       var5 = this.audioBitDepth;
                                       if (var5 == 32) {
                                          var36 = null;
                                          var12 = null;
                                          var5 = 4;
                                          break label318;
                                       }

                                       StringBuilder var42 = new StringBuilder("audio/x-unknown".length() + 75);
                                       var42.append("Unsupported floating point PCM bit depth: ");
                                       var42.append(var5);
                                       var42.append(". Setting mimeType to ");
                                       var42.append("audio/x-unknown");
                                       Log.w("MatroskaExtractor", var42.toString());
                                       break label305;
                                    case 23:
                                       var5 = this.audioBitDepth;
                                       if (var5 == 8) {
                                          var36 = null;
                                          var12 = null;
                                          var5 = 3;
                                          break label318;
                                       }

                                       if (var5 == 16) {
                                          var36 = null;
                                          var12 = null;
                                          var5 = 268435456;
                                          break label318;
                                       }

                                       StringBuilder var41 = new StringBuilder("audio/x-unknown".length() + 71);
                                       var41.append("Unsupported big endian PCM bit depth: ");
                                       var41.append(var5);
                                       var41.append(". Setting mimeType to ");
                                       var41.append("audio/x-unknown");
                                       Log.w("MatroskaExtractor", var41.toString());
                                       break label305;
                                    case 24:
                                       var6 = Util.getPcmEncoding(this.audioBitDepth);
                                       var5 = var6;
                                       if (var6 != 0) {
                                          break label385;
                                       }

                                       var5 = this.audioBitDepth;
                                       StringBuilder var40 = new StringBuilder("audio/x-unknown".length() + 74);
                                       var40.append("Unsupported little endian PCM bit depth: ");
                                       var40.append(var5);
                                       var40.append(". Setting mimeType to ");
                                       var40.append("audio/x-unknown");
                                       Log.w("MatroskaExtractor", var40.toString());
                                       break label305;
                                    case 25:
                                       var36 = ImmutableList.of(MatroskaExtractor.SSA_DIALOGUE_FORMAT, this.getCodecPrivate(this.codecId));
                                       var12 = null;
                                       var56 = "text/x-ssa";
                                       break label386;
                                    case 26:
                                       HevcConfig var52 = HevcConfig.parse(new ParsableByteArray(this.getCodecPrivate(this.codecId)));
                                       var39 = var52.initializationData;
                                       this.nalUnitLengthFieldLength = var52.nalUnitLengthFieldLength;
                                       var57 = var52.codecs;
                                       var12 = "video/hevc";
                                       break label384;
                                    case 27:
                                       var36 = null;
                                       var12 = null;
                                       var56 = "text/vtt";
                                       break label386;
                                    case 28:
                                       var36 = "application/x-subrip";
                                       break label304;
                                    case 29:
                                       var36 = "video/mpeg2";
                                       break label304;
                                    case 30:
                                       var36 = "audio/eac3";
                                       break label304;
                                    case 31:
                                       var36 = Collections.<byte[]>singletonList(this.getCodecPrivate(this.codecId));
                                       var56 = "audio/flac";
                                       break;
                                    case 32:
                                       var13 = new ArrayList(3);
                                       var13.add(this.getCodecPrivate(this.codecId));
                                       var13.add(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.codecDelayNs).array());
                                       var13.add(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.seekPreRollNs).array());
                                       var12 = "audio/opus";
                                       var36 = null;
                                       var6 = -1;
                                       var5 = (short)5760;
                                       break label319;
                                    default:
                                       throw ParserException.createForMalformedContainer("Unrecognized codec identifier.", null);
                                 }

                                 var12 = null;
                                 break label386;
                              }

                              var14 = null;
                              var12 = null;
                              var56 = var36;
                              var36 = var14;
                              break label386;
                           }

                           var36 = null;
                           var12 = null;
                           var56 = "audio/x-unknown";
                        }

                        var5 = -1;
                        var14 = var56;
                        break label318;
                     }

                     var36 = null;
                     var12 = null;
                     break label318;
                  }

                  var13 = null;
                  var36 = null;
                  var6 = -1;
                  var5 = (short)4096;
                  break label319;
               }

               var6 = -1;
               var5 = (short)-1;
               var13 = var39;
               var36 = var57;
               break label319;
            }

            byte var7 = -1;
            var13 = var36;
            var36 = var12;
            var6 = var5;
            var5 = var7;
            var12 = var14;
         }

         String var15 = var36;
         String var60 = var12;
         if (this.dolbyVisionConfigBytes != null) {
            DolbyVisionConfig var17 = DolbyVisionConfig.parse(new ParsableByteArray(this.dolbyVisionConfigBytes));
            var15 = var36;
            var60 = var12;
            if (var17 != null) {
               var15 = var17.codecs;
               var60 = "video/dolby-vision";
            }
         }

         byte var10 = this.flagDefault;
         byte var8;
         if (this.flagForced) {
            var8 = 2;
         } else {
            var8 = 0;
         }

         Format.Builder var55 = new Format.Builder();
         byte var27;
         if (MimeTypes.isAudio(var60)) {
            var55.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(var6);
            var27 = 1;
         } else if (MimeTypes.isVideo(var60)) {
            if (this.displayUnit == 0) {
               int var32 = this.displayWidth;
               var27 = var32;
               if (var32 == -1) {
                  var27 = this.width;
               }

               this.displayWidth = var27;
               var32 = this.displayHeight;
               var27 = var32;
               if (var32 == -1) {
                  var27 = this.height;
               }

               this.displayHeight = var27;
            }

            int var30 = -1;
            float var4 = -1.0F;
            int var34 = this.displayWidth;
            float var3 = var4;
            if (var34 != -1) {
               int var9 = this.displayHeight;
               var3 = var4;
               if (var9 != -1) {
                  var3 = (float)(this.height * var34) / (float)(this.width * var9);
               }
            }

            ColorInfo var48 = (ColorInfo)var16;
            if (this.hasColorInfo) {
               byte[] var49 = this.getHdrStaticInfo();
               var48 = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, var49);
            }

            var34 = var30;
            if (this.name != null) {
               var34 = var30;
               if (MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.containsKey(this.name)) {
                  var34 = MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name);
               }
            }

            var30 = var34;
            if (this.projectionType == 0) {
               var30 = var34;
               if (Float.compare(this.projectionPoseYaw, 0.0F) == 0) {
                  var30 = var34;
                  if (Float.compare(this.projectionPosePitch, 0.0F) == 0) {
                     if (Float.compare(this.projectionPoseRoll, 0.0F) == 0) {
                        var30 = 0;
                     } else if (Float.compare(this.projectionPosePitch, 90.0F) == 0) {
                        var30 = 90;
                     } else if (Float.compare(this.projectionPosePitch, -180.0F) != 0 && Float.compare(this.projectionPosePitch, 180.0F) != 0) {
                        var30 = var34;
                        if (Float.compare(this.projectionPosePitch, -90.0F) == 0) {
                           var30 = 270;
                        }
                     } else {
                        var30 = 180;
                     }
                  }
               }
            }

            var55.setWidth(this.width)
               .setHeight(this.height)
               .setPixelWidthHeightRatio(var3)
               .setRotationDegrees(var30)
               .setProjectionData(this.projectionData)
               .setStereoMode(this.stereoMode)
               .setColorInfo(var48);
            var27 = 2;
         } else {
            if (!"application/x-subrip".equals(var60)
               && !"text/x-ssa".equals(var60)
               && !"text/vtt".equals(var60)
               && !"application/vobsub".equals(var60)
               && !"application/pgs".equals(var60)
               && !"application/dvbsubs".equals(var60)) {
               throw ParserException.createForMalformedContainer("Unexpected MIME type.", null);
            }

            var27 = 3;
         }

         if (this.name != null && !MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.containsKey(this.name)) {
            var55.setLabel(this.name);
         }

         Format var50 = var55.setId(var2)
            .setSampleMimeType(var60)
            .setMaxInputSize(var5)
            .setLanguage(this.language)
            .setSelectionFlags(var8 | var10 | 0)
            .setInitializationData((List<byte[]>)var13)
            .setCodecs(var15)
            .setDrmInitData(this.drmInitData)
            .build();
         TrackOutput var18 = var1.track(this.number, var27);
         this.output = var18;
         var18.format(var50);
      }

      @RequiresNonNull({"output"})
      public void outputPendingSampleMetadata() {
         TrueHdSampleRechunker var1 = this.trueHdSampleRechunker;
         if (var1 != null) {
            var1.outputPendingSampleMetadata(this.output, this.cryptoData);
         }
      }

      public void reset() {
         TrueHdSampleRechunker var1 = this.trueHdSampleRechunker;
         if (var1 != null) {
            var1.reset();
         }
      }
   }
}
