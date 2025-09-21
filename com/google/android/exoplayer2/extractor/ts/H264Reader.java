package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.ParsableNalUnitBitArray;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.NalUnitUtil.PpsData;
import com.google.android.exoplayer2.util.NalUnitUtil.SpsData;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class H264Reader implements ElementaryStreamReader {
   private static final int NAL_UNIT_TYPE_PPS = 8;
   private static final int NAL_UNIT_TYPE_SEI = 6;
   private static final int NAL_UNIT_TYPE_SPS = 7;
   private final boolean allowNonIdrKeyframes;
   private final boolean detectAccessUnits;
   private String formatId;
   private boolean hasOutputFormat;
   private TrackOutput output;
   private long pesTimeUs;
   private final NalUnitTargetBuffer pps;
   private final boolean[] prefixFlags;
   private boolean randomAccessIndicator;
   private H264Reader.SampleReader sampleReader;
   private final NalUnitTargetBuffer sei;
   private final SeiReader seiReader;
   private final ParsableByteArray seiWrapper;
   private final NalUnitTargetBuffer sps;
   private long totalBytesWritten;

   public H264Reader(SeiReader var1, boolean var2, boolean var3) {
      this.seiReader = var1;
      this.allowNonIdrKeyframes = var2;
      this.detectAccessUnits = var3;
      this.prefixFlags = new boolean[3];
      this.sps = new NalUnitTargetBuffer(7, 128);
      this.pps = new NalUnitTargetBuffer(8, 128);
      this.sei = new NalUnitTargetBuffer(6, 128);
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
      if (!this.hasOutputFormat || this.sampleReader.needsSpsPps()) {
         this.sps.endNalUnit(var4);
         this.pps.endNalUnit(var4);
         if (!this.hasOutputFormat) {
            if (this.sps.isCompleted() && this.pps.isCompleted()) {
               ArrayList var9 = new ArrayList();
               var9.add(Arrays.copyOf(this.sps.nalData, this.sps.nalLength));
               var9.add(Arrays.copyOf(this.pps.nalData, this.pps.nalLength));
               SpsData var10 = NalUnitUtil.parseSpsNalUnit(this.sps.nalData, 3, this.sps.nalLength);
               PpsData var8 = NalUnitUtil.parsePpsNalUnit(this.pps.nalData, 3, this.pps.nalLength);
               String var7 = CodecSpecificDataUtil.buildAvcCodecString(var10.profileIdc, var10.constraintsFlagsAndReservedZero2Bits, var10.levelIdc);
               this.output
                  .format(
                     new Format.Builder()
                        .setId(this.formatId)
                        .setSampleMimeType("video/avc")
                        .setCodecs(var7)
                        .setWidth(var10.width)
                        .setHeight(var10.height)
                        .setPixelWidthHeightRatio(var10.pixelWidthHeightRatio)
                        .setInitializationData(var9)
                        .build()
                  );
               this.hasOutputFormat = true;
               this.sampleReader.putSps(var10);
               this.sampleReader.putPps(var8);
               this.sps.reset();
               this.pps.reset();
            }
         } else if (this.sps.isCompleted()) {
            SpsData var12 = NalUnitUtil.parseSpsNalUnit(this.sps.nalData, 3, this.sps.nalLength);
            this.sampleReader.putSps(var12);
            this.sps.reset();
         } else if (this.pps.isCompleted()) {
            PpsData var13 = NalUnitUtil.parsePpsNalUnit(this.pps.nalData, 3, this.pps.nalLength);
            this.sampleReader.putPps(var13);
            this.pps.reset();
         }
      }

      if (this.sei.endNalUnit(var4)) {
         var4 = NalUnitUtil.unescapeStream(this.sei.nalData, this.sei.nalLength);
         this.seiWrapper.reset(this.sei.nalData, var4);
         this.seiWrapper.setPosition(4);
         this.seiReader.consume(var5, this.seiWrapper);
      }

      if (this.sampleReader.endNalUnit(var1, var3, this.hasOutputFormat, this.randomAccessIndicator)) {
         this.randomAccessIndicator = false;
      }
   }

   @RequiresNonNull({"sampleReader"})
   private void nalUnitData(byte[] var1, int var2, int var3) {
      if (!this.hasOutputFormat || this.sampleReader.needsSpsPps()) {
         this.sps.appendToNalUnit(var1, var2, var3);
         this.pps.appendToNalUnit(var1, var2, var3);
      }

      this.sei.appendToNalUnit(var1, var2, var3);
      this.sampleReader.appendToNalUnit(var1, var2, var3);
   }

   @RequiresNonNull({"sampleReader"})
   private void startNalUnit(long var1, int var3, long var4) {
      if (!this.hasOutputFormat || this.sampleReader.needsSpsPps()) {
         this.sps.startNalUnit(var3);
         this.pps.startNalUnit(var3);
      }

      this.sei.startNalUnit(var3);
      this.sampleReader.startNalUnit(var1, var3, var4);
   }

   @Override
   public void consume(ParsableByteArray var1) {
      this.assertTracksCreated();
      int var2 = var1.getPosition();
      int var3 = var1.limit();
      byte[] var10 = var1.getData();
      this.totalBytesWritten = this.totalBytesWritten + (long)var1.bytesLeft();
      this.output.sampleData(var1, var1.bytesLeft());

      while (true) {
         int var4 = NalUnitUtil.findNalUnit(var10, var2, var3, this.prefixFlags);
         if (var4 == var3) {
            this.nalUnitData(var10, var2, var3);
            return;
         }

         int var5 = NalUnitUtil.getNalUnitType(var10, var4);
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
         this.startNalUnit(var8, var5, this.pesTimeUs);
         var2 = var4 + 3;
      }
   }

   @Override
   public void createTracks(ExtractorOutput var1, TsPayloadReader.TrackIdGenerator var2) {
      var2.generateNewId();
      this.formatId = var2.getFormatId();
      TrackOutput var3 = var1.track(var2.getTrackId(), 2);
      this.output = var3;
      this.sampleReader = new H264Reader.SampleReader(var3, this.allowNonIdrKeyframes, this.detectAccessUnits);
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

      boolean var4 = this.randomAccessIndicator;
      boolean var5;
      if ((var3 & 2) != 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      this.randomAccessIndicator = var4 | var5;
   }

   @Override
   public void seek() {
      this.totalBytesWritten = 0L;
      this.randomAccessIndicator = false;
      this.pesTimeUs = -9223372036854775807L;
      NalUnitUtil.clearPrefixFlags(this.prefixFlags);
      this.sps.reset();
      this.pps.reset();
      this.sei.reset();
      H264Reader.SampleReader var1 = this.sampleReader;
      if (var1 != null) {
         var1.reset();
      }
   }

   private static final class SampleReader {
      private static final int DEFAULT_BUFFER_SIZE = 128;
      private static final int NAL_UNIT_TYPE_AUD = 9;
      private static final int NAL_UNIT_TYPE_IDR = 5;
      private static final int NAL_UNIT_TYPE_NON_IDR = 1;
      private static final int NAL_UNIT_TYPE_PARTITION_A = 2;
      private final boolean allowNonIdrKeyframes;
      private final ParsableNalUnitBitArray bitArray;
      private byte[] buffer;
      private int bufferLength;
      private final boolean detectAccessUnits;
      private boolean isFilling;
      private long nalUnitStartPosition;
      private long nalUnitTimeUs;
      private int nalUnitType;
      private final TrackOutput output;
      private final SparseArray<PpsData> pps;
      private H264Reader.SampleReader.SliceHeaderData previousSliceHeader;
      private boolean readingSample;
      private boolean sampleIsKeyframe;
      private long samplePosition;
      private long sampleTimeUs;
      private H264Reader.SampleReader.SliceHeaderData sliceHeader;
      private final SparseArray<SpsData> sps;

      public SampleReader(TrackOutput var1, boolean var2, boolean var3) {
         this.output = var1;
         this.allowNonIdrKeyframes = var2;
         this.detectAccessUnits = var3;
         this.sps = new SparseArray();
         this.pps = new SparseArray();
         this.previousSliceHeader = new H264Reader.SampleReader.SliceHeaderData();
         this.sliceHeader = new H264Reader.SampleReader.SliceHeaderData();
         byte[] var4 = new byte[128];
         this.buffer = var4;
         this.bitArray = new ParsableNalUnitBitArray(var4, 0, 0);
         this.reset();
      }

      private void outputSample(int var1) {
         long var4 = this.sampleTimeUs;
         if (var4 != -9223372036854775807L) {
            byte var3 = this.sampleIsKeyframe;
            int var2 = (int)(this.nalUnitStartPosition - this.samplePosition);
            this.output.sampleMetadata(var4, var3, var2, var1, null);
         }
      }

      public void appendToNalUnit(byte[] var1, int var2, int var3) {
         if (this.isFilling) {
            var3 -= var2;
            byte[] var15 = this.buffer;
            int var5 = var15.length;
            int var4 = this.bufferLength;
            if (var5 < var4 + var3) {
               this.buffer = Arrays.copyOf(var15, (var4 + var3) * 2);
            }

            System.arraycopy(var1, var2, this.buffer, this.bufferLength, var3);
            var2 = this.bufferLength + var3;
            this.bufferLength = var2;
            this.bitArray.reset(this.buffer, 0, var2);
            if (this.bitArray.canReadBits(8)) {
               this.bitArray.skipBit();
               int var9 = this.bitArray.readBits(2);
               this.bitArray.skipBits(5);
               if (this.bitArray.canReadExpGolombCodedNum()) {
                  this.bitArray.readUnsignedExpGolombCodedInt();
                  if (this.bitArray.canReadExpGolombCodedNum()) {
                     int var8 = this.bitArray.readUnsignedExpGolombCodedInt();
                     if (!this.detectAccessUnits) {
                        this.isFilling = false;
                        this.sliceHeader.setSliceType(var8);
                     } else if (this.bitArray.canReadExpGolombCodedNum()) {
                        int var7 = this.bitArray.readUnsignedExpGolombCodedInt();
                        if (this.pps.indexOfKey(var7) < 0) {
                           this.isFilling = false;
                        } else {
                           PpsData var16 = (PpsData)this.pps.get(var7);
                           SpsData var23 = (SpsData)this.sps.get(var16.seqParameterSetId);
                           if (var23.separateColorPlaneFlag) {
                              if (!this.bitArray.canReadBits(2)) {
                                 return;
                              }

                              this.bitArray.skipBits(2);
                           }

                           if (this.bitArray.canReadBits(var23.frameNumLength)) {
                              int var10;
                              boolean var11;
                              boolean var12;
                              boolean var13;
                              label112: {
                                 var10 = this.bitArray.readBits(var23.frameNumLength);
                                 if (!var23.frameMbsOnlyFlag) {
                                    if (!this.bitArray.canReadBits(1)) {
                                       return;
                                    }

                                    var11 = this.bitArray.readBit();
                                    if (var11) {
                                       if (!this.bitArray.canReadBits(1)) {
                                          return;
                                       }

                                       var12 = this.bitArray.readBit();
                                       var13 = true;
                                       break label112;
                                    }
                                 } else {
                                    var11 = false;
                                 }

                                 var13 = false;
                                 var12 = false;
                              }

                              boolean var14;
                              if (this.nalUnitType == 5) {
                                 var14 = true;
                              } else {
                                 var14 = false;
                              }

                              if (var14) {
                                 if (!this.bitArray.canReadExpGolombCodedNum()) {
                                    return;
                                 }

                                 var5 = this.bitArray.readUnsignedExpGolombCodedInt();
                              } else {
                                 var5 = 0;
                              }

                              int var6;
                              label105: {
                                 label104: {
                                    label103: {
                                       if (var23.picOrderCountType == 0) {
                                          if (!this.bitArray.canReadBits(var23.picOrderCntLsbLength)) {
                                             return;
                                          }

                                          var2 = this.bitArray.readBits(var23.picOrderCntLsbLength);
                                          if (var16.bottomFieldPicOrderInFramePresentFlag && !var11) {
                                             if (!this.bitArray.canReadExpGolombCodedNum()) {
                                                return;
                                             }

                                             var3 = this.bitArray.readSignedExpGolombCodedInt();
                                             break label103;
                                          }
                                       } else {
                                          if (var23.picOrderCountType == 1 && !var23.deltaPicOrderAlwaysZeroFlag) {
                                             if (!this.bitArray.canReadExpGolombCodedNum()) {
                                                return;
                                             }

                                             var4 = this.bitArray.readSignedExpGolombCodedInt();
                                             if (var16.bottomFieldPicOrderInFramePresentFlag && !var11) {
                                                if (!this.bitArray.canReadExpGolombCodedNum()) {
                                                   return;
                                                }

                                                var6 = this.bitArray.readSignedExpGolombCodedInt();
                                                var2 = 0;
                                                var3 = 0;
                                                break label105;
                                             }

                                             var2 = 0;
                                             var3 = 0;
                                             break label104;
                                          }

                                          var2 = 0;
                                       }

                                       var3 = 0;
                                    }

                                    var4 = 0;
                                 }

                                 var6 = 0;
                              }

                              this.sliceHeader.setAll(var23, var9, var8, var10, var7, var11, var13, var12, var14, var5, var2, var3, var4, var6);
                              this.isFilling = false;
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      public boolean endNalUnit(long var1, int var3, boolean var4, boolean var5) {
         int var7 = this.nalUnitType;
         boolean var6 = false;
         if (var7 == 9 || this.detectAccessUnits && this.sliceHeader.isFirstVclNalUnitOfPicture(this.previousSliceHeader)) {
            if (var4 && this.readingSample) {
               this.outputSample(var3 + (int)(var1 - this.nalUnitStartPosition));
            }

            this.samplePosition = this.nalUnitStartPosition;
            this.sampleTimeUs = this.nalUnitTimeUs;
            this.sampleIsKeyframe = false;
            this.readingSample = true;
         }

         if (this.allowNonIdrKeyframes) {
            var5 = this.sliceHeader.isISlice();
         }

         label27: {
            var4 = this.sampleIsKeyframe;
            var7 = this.nalUnitType;
            if (var7 != 5) {
               var8 = var6;
               if (!var5) {
                  break label27;
               }

               var8 = var6;
               if (var7 != 1) {
                  break label27;
               }
            }

            var8 = true;
         }

         var4 |= var8;
         this.sampleIsKeyframe = var4;
         return var4;
      }

      public boolean needsSpsPps() {
         return this.detectAccessUnits;
      }

      public void putPps(PpsData var1) {
         this.pps.append(var1.picParameterSetId, var1);
      }

      public void putSps(SpsData var1) {
         this.sps.append(var1.seqParameterSetId, var1);
      }

      public void reset() {
         this.isFilling = false;
         this.readingSample = false;
         this.sliceHeader.clear();
      }

      public void startNalUnit(long var1, int var3, long var4) {
         this.nalUnitType = var3;
         this.nalUnitTimeUs = var4;
         this.nalUnitStartPosition = var1;
         if (this.allowNonIdrKeyframes && var3 == 1 || this.detectAccessUnits && (var3 == 5 || var3 == 1 || var3 == 2)) {
            H264Reader.SampleReader.SliceHeaderData var6 = this.previousSliceHeader;
            this.previousSliceHeader = this.sliceHeader;
            this.sliceHeader = var6;
            var6.clear();
            this.bufferLength = 0;
            this.isFilling = true;
         }
      }

      private static final class SliceHeaderData {
         private static final int SLICE_TYPE_ALL_I = 7;
         private static final int SLICE_TYPE_I = 2;
         private boolean bottomFieldFlag;
         private boolean bottomFieldFlagPresent;
         private int deltaPicOrderCnt0;
         private int deltaPicOrderCnt1;
         private int deltaPicOrderCntBottom;
         private boolean fieldPicFlag;
         private int frameNum;
         private boolean hasSliceType;
         private boolean idrPicFlag;
         private int idrPicId;
         private boolean isComplete;
         private int nalRefIdc;
         private int picOrderCntLsb;
         private int picParameterSetId;
         private int sliceType;
         private SpsData spsData;

         private SliceHeaderData() {
         }

         private boolean isFirstVclNalUnitOfPicture(H264Reader.SampleReader.SliceHeaderData var1) {
            boolean var4 = this.isComplete;
            boolean var5 = false;
            if (!var4) {
               return false;
            } else if (!var1.isComplete) {
               return true;
            } else {
               SpsData var8 = (SpsData)Assertions.checkStateNotNull(this.spsData);
               SpsData var7 = (SpsData)Assertions.checkStateNotNull(var1.spsData);
               if (this.frameNum == var1.frameNum
                  && this.picParameterSetId == var1.picParameterSetId
                  && this.fieldPicFlag == var1.fieldPicFlag
                  && (!this.bottomFieldFlagPresent || !var1.bottomFieldFlagPresent || this.bottomFieldFlag == var1.bottomFieldFlag)) {
                  int var3 = this.nalRefIdc;
                  int var2 = var1.nalRefIdc;
                  if ((var3 == var2 || var3 != 0 && var2 != 0)
                     && (
                        var8.picOrderCountType != 0
                           || var7.picOrderCountType != 0
                           || this.picOrderCntLsb == var1.picOrderCntLsb && this.deltaPicOrderCntBottom == var1.deltaPicOrderCntBottom
                     )
                     && (
                        var8.picOrderCountType != 1
                           || var7.picOrderCountType != 1
                           || this.deltaPicOrderCnt0 == var1.deltaPicOrderCnt0 && this.deltaPicOrderCnt1 == var1.deltaPicOrderCnt1
                     )) {
                     boolean var6 = this.idrPicFlag;
                     if (var6 == var1.idrPicFlag) {
                        if (!var6) {
                           return var5;
                        }

                        if (this.idrPicId == var1.idrPicId) {
                           return var5;
                        }
                     }
                  }
               }

               return true;
            }
         }

         public void clear() {
            this.hasSliceType = false;
            this.isComplete = false;
         }

         public boolean isISlice() {
            if (this.hasSliceType) {
               int var1 = this.sliceType;
               if (var1 == 7 || var1 == 2) {
                  return true;
               }
            }

            return false;
         }

         public void setAll(
            SpsData var1,
            int var2,
            int var3,
            int var4,
            int var5,
            boolean var6,
            boolean var7,
            boolean var8,
            boolean var9,
            int var10,
            int var11,
            int var12,
            int var13,
            int var14
         ) {
            this.spsData = var1;
            this.nalRefIdc = var2;
            this.sliceType = var3;
            this.frameNum = var4;
            this.picParameterSetId = var5;
            this.fieldPicFlag = var6;
            this.bottomFieldFlagPresent = var7;
            this.bottomFieldFlag = var8;
            this.idrPicFlag = var9;
            this.idrPicId = var10;
            this.picOrderCntLsb = var11;
            this.deltaPicOrderCntBottom = var12;
            this.deltaPicOrderCnt0 = var13;
            this.deltaPicOrderCnt1 = var14;
            this.isComplete = true;
            this.hasSliceType = true;
         }

         public void setSliceType(int var1) {
            this.sliceType = var1;
            this.hasSliceType = true;
         }
      }
   }
}
