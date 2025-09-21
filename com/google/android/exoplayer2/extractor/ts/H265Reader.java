package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.ParsableNalUnitBitArray;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class H265Reader implements ElementaryStreamReader {
   private static final int AUD_NUT = 35;
   private static final int BLA_W_LP = 16;
   private static final int CRA_NUT = 21;
   private static final int PPS_NUT = 34;
   private static final int PREFIX_SEI_NUT = 39;
   private static final int RASL_R = 9;
   private static final int SPS_NUT = 33;
   private static final int SUFFIX_SEI_NUT = 40;
   private static final String TAG = "H265Reader";
   private static final int VPS_NUT = 32;
   private String formatId;
   private boolean hasOutputFormat;
   private TrackOutput output;
   private long pesTimeUs;
   private final NalUnitTargetBuffer pps;
   private final boolean[] prefixFlags;
   private final NalUnitTargetBuffer prefixSei;
   private H265Reader.SampleReader sampleReader;
   private final SeiReader seiReader;
   private final ParsableByteArray seiWrapper;
   private final NalUnitTargetBuffer sps;
   private final NalUnitTargetBuffer suffixSei;
   private long totalBytesWritten;
   private final NalUnitTargetBuffer vps;

   public H265Reader(SeiReader var1) {
      this.seiReader = var1;
      this.prefixFlags = new boolean[3];
      this.vps = new NalUnitTargetBuffer(32, 128);
      this.sps = new NalUnitTargetBuffer(33, 128);
      this.pps = new NalUnitTargetBuffer(34, 128);
      this.prefixSei = new NalUnitTargetBuffer(39, 128);
      this.suffixSei = new NalUnitTargetBuffer(40, 128);
      this.pesTimeUs = -9223372036854775807L;
      this.seiWrapper = new ParsableByteArray();
   }

   @EnsuresNonNull({"output", "sampleReader"})
   private void assertTracksCreated() {
      Assertions.checkStateNotNull(this.output);
      Util.castNonNull(this.sampleReader);
   }

   @RequiresNonNull({"output", "sampleReader"})
   private void endNalUnit(long var1, int var3, int var4, long var5) {
      this.sampleReader.endNalUnit(var1, var3, this.hasOutputFormat);
      if (!this.hasOutputFormat) {
         this.vps.endNalUnit(var4);
         this.sps.endNalUnit(var4);
         this.pps.endNalUnit(var4);
         if (this.vps.isCompleted() && this.sps.isCompleted() && this.pps.isCompleted()) {
            this.output.format(parseMediaFormat(this.formatId, this.vps, this.sps, this.pps));
            this.hasOutputFormat = true;
         }
      }

      if (this.prefixSei.endNalUnit(var4)) {
         var3 = NalUnitUtil.unescapeStream(this.prefixSei.nalData, this.prefixSei.nalLength);
         this.seiWrapper.reset(this.prefixSei.nalData, var3);
         this.seiWrapper.skipBytes(5);
         this.seiReader.consume(var5, this.seiWrapper);
      }

      if (this.suffixSei.endNalUnit(var4)) {
         var3 = NalUnitUtil.unescapeStream(this.suffixSei.nalData, this.suffixSei.nalLength);
         this.seiWrapper.reset(this.suffixSei.nalData, var3);
         this.seiWrapper.skipBytes(5);
         this.seiReader.consume(var5, this.seiWrapper);
      }
   }

   @RequiresNonNull({"sampleReader"})
   private void nalUnitData(byte[] var1, int var2, int var3) {
      this.sampleReader.readNalUnitData(var1, var2, var3);
      if (!this.hasOutputFormat) {
         this.vps.appendToNalUnit(var1, var2, var3);
         this.sps.appendToNalUnit(var1, var2, var3);
         this.pps.appendToNalUnit(var1, var2, var3);
      }

      this.prefixSei.appendToNalUnit(var1, var2, var3);
      this.suffixSei.appendToNalUnit(var1, var2, var3);
   }

   private static Format parseMediaFormat(String var0, NalUnitTargetBuffer var1, NalUnitTargetBuffer var2, NalUnitTargetBuffer var3) {
      byte[] var21 = new byte[var1.nalLength + var2.nalLength + var3.nalLength];
      System.arraycopy(var1.nalData, 0, var21, 0, var1.nalLength);
      System.arraycopy(var2.nalData, 0, var21, var1.nalLength, var2.nalLength);
      System.arraycopy(var3.nalData, 0, var21, var1.nalLength + var2.nalLength, var3.nalLength);
      ParsableNalUnitBitArray var24 = new ParsableNalUnitBitArray(var2.nalData, 0, var2.nalLength);
      var24.skipBits(44);
      int var11 = var24.readBits(3);
      var24.skipBit();
      int var14 = var24.readBits(2);
      boolean var20 = var24.readBit();
      int var15 = var24.readBits(5);
      int var7 = 0;
      int var9 = 0;

      while (var7 < 32) {
         int var8 = var9;
         if (var24.readBit()) {
            var8 = var9 | 1 << var7;
         }

         var7++;
         var9 = var8;
      }

      int[] var22 = new int[6];

      for (int var26 = 0; var26 < 6; var26++) {
         var22[var26] = var24.readBits(8);
      }

      int var16 = var24.readBits(8);
      int var10 = 0;

      int var30;
      for (var30 = 0; var10 < var11; var10++) {
         var7 = var30;
         if (var24.readBit()) {
            var7 = var30 + 89;
         }

         var30 = var7;
         if (var24.readBit()) {
            var30 = var7 + 8;
         }
      }

      var24.skipBits(var30);
      if (var11 > 0) {
         var24.skipBits((8 - var11) * 2);
      }

      var24.readUnsignedExpGolombCodedInt();
      var30 = var24.readUnsignedExpGolombCodedInt();
      if (var30 == 3) {
         var24.skipBit();
      }

      int var13 = var24.readUnsignedExpGolombCodedInt();
      int var12 = var24.readUnsignedExpGolombCodedInt();
      var10 = var13;
      var7 = var12;
      if (var24.readBit()) {
         var10 = var24.readUnsignedExpGolombCodedInt();
         int var19 = var24.readUnsignedExpGolombCodedInt();
         int var18 = var24.readUnsignedExpGolombCodedInt();
         int var17 = var24.readUnsignedExpGolombCodedInt();
         byte var29;
         if (var30 != 1 && var30 != 2) {
            var29 = 1;
         } else {
            var29 = 2;
         }

         byte var32;
         if (var30 == 1) {
            var32 = 2;
         } else {
            var32 = 1;
         }

         var10 = var13 - var29 * (var10 + var19);
         var7 = var12 - var32 * (var18 + var17);
      }

      var24.readUnsignedExpGolombCodedInt();
      var24.readUnsignedExpGolombCodedInt();
      var12 = var24.readUnsignedExpGolombCodedInt();
      if (var24.readBit()) {
         var30 = 0;
      } else {
         var30 = var11;
      }

      while (var30 <= var11) {
         var24.readUnsignedExpGolombCodedInt();
         var24.readUnsignedExpGolombCodedInt();
         var24.readUnsignedExpGolombCodedInt();
         var30++;
      }

      var24.readUnsignedExpGolombCodedInt();
      var24.readUnsignedExpGolombCodedInt();
      var24.readUnsignedExpGolombCodedInt();
      var24.readUnsignedExpGolombCodedInt();
      var24.readUnsignedExpGolombCodedInt();
      var24.readUnsignedExpGolombCodedInt();
      if (var24.readBit() && var24.readBit()) {
         skipScalingList(var24);
      }

      var24.skipBits(2);
      if (var24.readBit()) {
         var24.skipBits(8);
         var24.readUnsignedExpGolombCodedInt();
         var24.readUnsignedExpGolombCodedInt();
         var24.skipBit();
      }

      skipShortTermRefPicSets(var24);
      if (var24.readBit()) {
         for (int var34 = 0; var34 < var24.readUnsignedExpGolombCodedInt(); var34++) {
            var24.skipBits(var12 + 4 + 1);
         }
      }

      var24.skipBits(2);
      float var6 = 1.0F;
      float var5 = var6;
      var30 = var7;
      if (var24.readBit()) {
         float var4 = var6;
         if (var24.readBit()) {
            var30 = var24.readBits(8);
            if (var30 == 255) {
               var11 = var24.readBits(16);
               var30 = var24.readBits(16);
               var4 = var6;
               if (var11 != 0) {
                  var4 = var6;
                  if (var30 != 0) {
                     var4 = (float)var11 / (float)var30;
                  }
               }
            } else if (var30 < NalUnitUtil.ASPECT_RATIO_IDC_VALUES.length) {
               var4 = NalUnitUtil.ASPECT_RATIO_IDC_VALUES[var30];
            } else {
               StringBuilder var25 = new StringBuilder(46);
               var25.append("Unexpected aspect_ratio_idc value: ");
               var25.append(var30);
               Log.w("H265Reader", var25.toString());
               var4 = var6;
            }
         }

         if (var24.readBit()) {
            var24.skipBit();
         }

         if (var24.readBit()) {
            var24.skipBits(4);
            if (var24.readBit()) {
               var24.skipBits(24);
            }
         }

         if (var24.readBit()) {
            var24.readUnsignedExpGolombCodedInt();
            var24.readUnsignedExpGolombCodedInt();
         }

         var24.skipBit();
         var5 = var4;
         var30 = var7;
         if (var24.readBit()) {
            var30 = var7 * 2;
            var5 = var4;
         }
      }

      String var23 = CodecSpecificDataUtil.buildHevcCodecString(var14, var20, var15, var9, var22, var16);
      return new Format.Builder()
         .setId(var0)
         .setSampleMimeType("video/hevc")
         .setCodecs(var23)
         .setWidth(var10)
         .setHeight(var30)
         .setPixelWidthHeightRatio(var5)
         .setInitializationData(Collections.singletonList(var21))
         .build();
   }

   private static void skipScalingList(ParsableNalUnitBitArray var0) {
      for (int var1 = 0; var1 < 4; var1++) {
         byte var2 = 0;

         while (var2 < 6) {
            boolean var6 = var0.readBit();
            byte var4 = 1;
            if (!var6) {
               var0.readUnsignedExpGolombCodedInt();
            } else {
               int var5 = Math.min(64, 1 << (var1 << 1) + 4);
               if (var1 > 1) {
                  var0.readSignedExpGolombCodedInt();
               }

               for (int var3 = 0; var3 < var5; var3++) {
                  var0.readSignedExpGolombCodedInt();
               }
            }

            byte var7 = var4;
            if (var1 == 3) {
               var7 = 3;
            }

            var2 += var7;
         }
      }
   }

   private static void skipShortTermRefPicSets(ParsableNalUnitBitArray var0) {
      int var5 = var0.readUnsignedExpGolombCodedInt();
      int var1 = 0;
      boolean var6 = false;
      int var2 = 0;

      while (var1 < var5) {
         if (var1 != 0) {
            var6 = var0.readBit();
         }

         int var9;
         if (var6) {
            var0.skipBit();
            var0.readUnsignedExpGolombCodedInt();
            int var10 = 0;

            while (true) {
               var9 = var2;
               if (var10 > var2) {
                  break;
               }

               if (var0.readBit()) {
                  var0.skipBit();
               }

               var10++;
            }
         } else {
            var9 = var0.readUnsignedExpGolombCodedInt();
            int var4 = var0.readUnsignedExpGolombCodedInt();

            for (int var7 = 0; var7 < var9; var7++) {
               var0.readUnsignedExpGolombCodedInt();
               var0.skipBit();
            }

            for (int var8 = 0; var8 < var4; var8++) {
               var0.readUnsignedExpGolombCodedInt();
               var0.skipBit();
            }

            var9 += var4;
         }

         var1++;
         var2 = var9;
      }
   }

   @RequiresNonNull({"sampleReader"})
   private void startNalUnit(long var1, int var3, int var4, long var5) {
      this.sampleReader.startNalUnit(var1, var3, var4, var5, this.hasOutputFormat);
      if (!this.hasOutputFormat) {
         this.vps.startNalUnit(var4);
         this.sps.startNalUnit(var4);
         this.pps.startNalUnit(var4);
      }

      this.prefixSei.startNalUnit(var4);
      this.suffixSei.startNalUnit(var4);
   }

   @Override
   public void consume(ParsableByteArray var1) {
      this.assertTracksCreated();

      while (var1.bytesLeft() > 0) {
         int var2 = var1.getPosition();
         int var3 = var1.limit();
         byte[] var10 = var1.getData();
         this.totalBytesWritten = this.totalBytesWritten + (long)var1.bytesLeft();
         this.output.sampleData(var1, var1.bytesLeft());

         while (var2 < var3) {
            int var4 = NalUnitUtil.findNalUnit(var10, var2, var3, this.prefixFlags);
            if (var4 == var3) {
               this.nalUnitData(var10, var2, var3);
               return;
            }

            int var5 = NalUnitUtil.getH265NalUnitType(var10, var4);
            int var7 = var4 - var2;
            if (var7 > 0) {
               this.nalUnitData(var10, var2, var4);
            }

            int var6 = var3 - var4;
            long var8 = this.totalBytesWritten - (long)var6;
            if (var7 < 0) {
               var2 = -var7;
            } else {
               var2 = 0;
            }

            this.endNalUnit(var8, var6, var2, this.pesTimeUs);
            this.startNalUnit(var8, var6, var5, this.pesTimeUs);
            var2 = var4 + 3;
         }
      }
   }

   @Override
   public void createTracks(ExtractorOutput var1, TsPayloadReader.TrackIdGenerator var2) {
      var2.generateNewId();
      this.formatId = var2.getFormatId();
      TrackOutput var3 = var1.track(var2.getTrackId(), 2);
      this.output = var3;
      this.sampleReader = new H265Reader.SampleReader(var3);
      this.seiReader.createTracks(var1, var2);
   }

   @Override
   public void packetFinished() {
   }

   @Override
   public void packetStarted(long var1, int var3) {
      if (var1 != -9223372036854775807L) {
         this.pesTimeUs = var1;
      }
   }

   @Override
   public void seek() {
      this.totalBytesWritten = 0L;
      this.pesTimeUs = -9223372036854775807L;
      NalUnitUtil.clearPrefixFlags(this.prefixFlags);
      this.vps.reset();
      this.sps.reset();
      this.pps.reset();
      this.prefixSei.reset();
      this.suffixSei.reset();
      H265Reader.SampleReader var1 = this.sampleReader;
      if (var1 != null) {
         var1.reset();
      }
   }

   private static final class SampleReader {
      private static final int FIRST_SLICE_FLAG_OFFSET = 2;
      private boolean isFirstPrefixNalUnit;
      private boolean isFirstSlice;
      private boolean lookingForFirstSliceFlag;
      private int nalUnitBytesRead;
      private boolean nalUnitHasKeyframeData;
      private long nalUnitPosition;
      private long nalUnitTimeUs;
      private final TrackOutput output;
      private boolean readingPrefix;
      private boolean readingSample;
      private boolean sampleIsKeyframe;
      private long samplePosition;
      private long sampleTimeUs;

      public SampleReader(TrackOutput var1) {
         this.output = var1;
      }

      private static boolean isPrefixNalUnit(int var0) {
         boolean var1;
         if ((32 > var0 || var0 > 35) && var0 != 39) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      private static boolean isVclBodyNalUnit(int var0) {
         boolean var1;
         if (var0 >= 32 && var0 != 40) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      private void outputSample(int var1) {
         long var4 = this.sampleTimeUs;
         if (var4 != -9223372036854775807L) {
            byte var2 = this.sampleIsKeyframe;
            int var3 = (int)(this.nalUnitPosition - this.samplePosition);
            this.output.sampleMetadata(var4, var2, var3, var1, null);
         }
      }

      public void endNalUnit(long var1, int var3, boolean var4) {
         if (this.readingPrefix && this.isFirstSlice) {
            this.sampleIsKeyframe = this.nalUnitHasKeyframeData;
            this.readingPrefix = false;
         } else if (this.isFirstPrefixNalUnit || this.isFirstSlice) {
            if (var4 && this.readingSample) {
               this.outputSample(var3 + (int)(var1 - this.nalUnitPosition));
            }

            this.samplePosition = this.nalUnitPosition;
            this.sampleTimeUs = this.nalUnitTimeUs;
            this.sampleIsKeyframe = this.nalUnitHasKeyframeData;
            this.readingSample = true;
         }
      }

      public void readNalUnitData(byte[] var1, int var2, int var3) {
         if (this.lookingForFirstSliceFlag) {
            int var5 = this.nalUnitBytesRead;
            int var4 = var2 + 2 - var5;
            if (var4 < var3) {
               boolean var6;
               if ((var1[var4] & 128) != 0) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               this.isFirstSlice = var6;
               this.lookingForFirstSliceFlag = false;
            } else {
               this.nalUnitBytesRead = var5 + (var3 - var2);
            }
         }
      }

      public void reset() {
         this.lookingForFirstSliceFlag = false;
         this.isFirstSlice = false;
         this.isFirstPrefixNalUnit = false;
         this.readingSample = false;
         this.readingPrefix = false;
      }

      public void startNalUnit(long var1, int var3, int var4, long var5, boolean var7) {
         boolean var8 = false;
         this.isFirstSlice = false;
         this.isFirstPrefixNalUnit = false;
         this.nalUnitTimeUs = var5;
         this.nalUnitBytesRead = 0;
         this.nalUnitPosition = var1;
         if (!isVclBodyNalUnit(var4)) {
            if (this.readingSample && !this.readingPrefix) {
               if (var7) {
                  this.outputSample(var3);
               }

               this.readingSample = false;
            }

            if (isPrefixNalUnit(var4)) {
               this.isFirstPrefixNalUnit = this.readingPrefix ^ true;
               this.readingPrefix = true;
            }
         }

         if (var4 >= 16 && var4 <= 21) {
            var7 = true;
         } else {
            var7 = false;
         }

         label30: {
            this.nalUnitHasKeyframeData = var7;
            if (!var7) {
               var7 = var8;
               if (var4 > 9) {
                  break label30;
               }
            }

            var7 = true;
         }

         this.lookingForFirstSliceFlag = var7;
      }
   }
}
