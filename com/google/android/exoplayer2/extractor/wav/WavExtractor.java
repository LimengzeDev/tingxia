package com.google.android.exoplayer2.extractor.wav;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.WavUtil;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class WavExtractor implements Extractor {
   public static final ExtractorsFactory FACTORY = WavExtractor$$ExternalSyntheticLambda0.INSTANCE;
   private static final int STATE_READING_FILE_TYPE = 0;
   private static final int STATE_READING_FORMAT = 2;
   private static final int STATE_READING_RF64_SAMPLE_DATA_SIZE = 1;
   private static final int STATE_READING_SAMPLE_DATA = 4;
   private static final int STATE_SKIPPING_TO_SAMPLE_DATA = 3;
   private static final String TAG = "WavExtractor";
   private static final int TARGET_SAMPLES_PER_SECOND = 10;
   private long dataEndPosition;
   private int dataStartPosition;
   private ExtractorOutput extractorOutput;
   private WavExtractor.OutputWriter outputWriter;
   private long rf64SampleDataSize;
   private int state = 0;
   private TrackOutput trackOutput;

   public WavExtractor() {
      this.rf64SampleDataSize = -1L;
      this.dataStartPosition = -1;
      this.dataEndPosition = -1L;
   }

   @EnsuresNonNull({"extractorOutput", "trackOutput"})
   private void assertInitialized() {
      Assertions.checkStateNotNull(this.trackOutput);
      Util.castNonNull(this.extractorOutput);
   }

   private void readFileType(ExtractorInput var1) throws IOException {
      boolean var3;
      if (var1.getPosition() == 0L) {
         var3 = true;
      } else {
         var3 = false;
      }

      Assertions.checkState(var3);
      int var2 = this.dataStartPosition;
      if (var2 != -1) {
         var1.skipFully(var2);
         this.state = 4;
      } else if (WavHeaderReader.checkFileType(var1)) {
         var1.skipFully((int)(var1.getPeekPosition() - var1.getPosition()));
         this.state = 1;
      } else {
         throw ParserException.createForMalformedContainer("Unsupported or unrecognized wav file type.", null);
      }
   }

   @RequiresNonNull({"extractorOutput", "trackOutput"})
   private void readFormat(ExtractorInput var1) throws IOException {
      WavFormat var3 = WavHeaderReader.readFormat(var1);
      if (var3.formatType == 17) {
         this.outputWriter = new WavExtractor.ImaAdPcmOutputWriter(this.extractorOutput, this.trackOutput, var3);
      } else if (var3.formatType == 6) {
         this.outputWriter = new WavExtractor.PassthroughOutputWriter(this.extractorOutput, this.trackOutput, var3, "audio/g711-alaw", -1);
      } else if (var3.formatType == 7) {
         this.outputWriter = new WavExtractor.PassthroughOutputWriter(this.extractorOutput, this.trackOutput, var3, "audio/g711-mlaw", -1);
      } else {
         int var2 = WavUtil.getPcmEncodingForType(var3.formatType, var3.bitsPerSample);
         if (var2 == 0) {
            var2 = var3.formatType;
            StringBuilder var4 = new StringBuilder(40);
            var4.append("Unsupported WAV format type: ");
            var4.append(var2);
            throw ParserException.createForUnsupportedContainerFeature(var4.toString());
         }

         this.outputWriter = new WavExtractor.PassthroughOutputWriter(this.extractorOutput, this.trackOutput, var3, "audio/raw", var2);
      }

      this.state = 3;
   }

   private void readRf64SampleDataSize(ExtractorInput var1) throws IOException {
      this.rf64SampleDataSize = WavHeaderReader.readRf64SampleDataSize(var1);
      this.state = 2;
   }

   private int readSampleData(ExtractorInput var1) throws IOException {
      long var4 = this.dataEndPosition;
      byte var2 = 0;
      boolean var3;
      if (var4 != -1L) {
         var3 = true;
      } else {
         var3 = false;
      }

      Assertions.checkState(var3);
      long var6 = this.dataEndPosition;
      var4 = var1.getPosition();
      if (((WavExtractor.OutputWriter)Assertions.checkNotNull(this.outputWriter)).sampleData(var1, var6 - var4)) {
         var2 = -1;
      }

      return var2;
   }

   private void skipToSampleData(ExtractorInput var1) throws IOException {
      Pair var8 = WavHeaderReader.skipToSampleData(var1);
      this.dataStartPosition = ((Long)var8.first).intValue();
      long var4 = (Long)var8.second;
      long var6 = this.rf64SampleDataSize;
      long var2 = var4;
      if (var6 != -1L) {
         var2 = var4;
         if (var4 == 4294967295L) {
            var2 = var6;
         }
      }

      this.dataEndPosition = (long)this.dataStartPosition + var2;
      var2 = var1.getLength();
      if (var2 != -1L) {
         var4 = this.dataEndPosition;
         if (var4 > var2) {
            StringBuilder var9 = new StringBuilder(69);
            var9.append("Data exceeds input length: ");
            var9.append(var4);
            var9.append(", ");
            var9.append(var2);
            Log.w("WavExtractor", var9.toString());
            this.dataEndPosition = var2;
         }
      }

      ((WavExtractor.OutputWriter)Assertions.checkNotNull(this.outputWriter)).init(this.dataStartPosition, this.dataEndPosition);
      this.state = 4;
   }

   @Override
   public void init(ExtractorOutput var1) {
      this.extractorOutput = var1;
      this.trackOutput = var1.track(0, 1);
      var1.endTracks();
   }

   @Override
   public int read(ExtractorInput var1, PositionHolder var2) throws IOException {
      this.assertInitialized();
      int var3 = this.state;
      if (var3 != 0) {
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 != 3) {
                  if (var3 == 4) {
                     return this.readSampleData(var1);
                  } else {
                     throw new IllegalStateException();
                  }
               } else {
                  this.skipToSampleData(var1);
                  return 0;
               }
            } else {
               this.readFormat(var1);
               return 0;
            }
         } else {
            this.readRf64SampleDataSize(var1);
            return 0;
         }
      } else {
         this.readFileType(var1);
         return 0;
      }
   }

   @Override
   public void release() {
   }

   @Override
   public void seek(long var1, long var3) {
      byte var5;
      if (var1 == 0L) {
         var5 = 0;
      } else {
         var5 = 4;
      }

      this.state = var5;
      WavExtractor.OutputWriter var6 = this.outputWriter;
      if (var6 != null) {
         var6.reset(var3);
      }
   }

   @Override
   public boolean sniff(ExtractorInput var1) throws IOException {
      return WavHeaderReader.checkFileType(var1);
   }

   private static final class ImaAdPcmOutputWriter implements WavExtractor.OutputWriter {
      private static final int[] INDEX_TABLE = new int[]{-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
      private static final int[] STEP_TABLE = new int[]{
         7,
         8,
         9,
         10,
         11,
         12,
         13,
         14,
         16,
         17,
         19,
         21,
         23,
         25,
         28,
         31,
         34,
         37,
         41,
         45,
         50,
         55,
         60,
         66,
         73,
         80,
         88,
         97,
         107,
         118,
         130,
         143,
         157,
         173,
         190,
         209,
         230,
         253,
         279,
         307,
         337,
         371,
         408,
         449,
         494,
         544,
         598,
         658,
         724,
         796,
         876,
         963,
         1060,
         1166,
         1282,
         1411,
         1552,
         1707,
         1878,
         2066,
         2272,
         2499,
         2749,
         3024,
         3327,
         3660,
         4026,
         4428,
         4871,
         5358,
         5894,
         6484,
         7132,
         7845,
         8630,
         9493,
         10442,
         11487,
         12635,
         13899,
         15289,
         16818,
         18500,
         20350,
         22385,
         24623,
         27086,
         29794,
         32767
      };
      private final ParsableByteArray decodedData;
      private final ExtractorOutput extractorOutput;
      private final Format format;
      private final int framesPerBlock;
      private final byte[] inputData;
      private long outputFrameCount;
      private int pendingInputBytes;
      private int pendingOutputBytes;
      private long startTimeUs;
      private final int targetSampleSizeFrames;
      private final TrackOutput trackOutput;
      private final WavFormat wavFormat;

      public ImaAdPcmOutputWriter(ExtractorOutput var1, TrackOutput var2, WavFormat var3) throws ParserException {
         this.extractorOutput = var1;
         this.trackOutput = var2;
         this.wavFormat = var3;
         int var4 = Math.max(1, var3.frameRateHz / 10);
         this.targetSampleSizeFrames = var4;
         ParsableByteArray var8 = new ParsableByteArray(var3.extraData);
         var8.readLittleEndianUnsignedShort();
         int var6 = var8.readLittleEndianUnsignedShort();
         this.framesPerBlock = var6;
         int var5 = var3.numChannels;
         int var7 = (var3.blockSize - var5 * 4) * 8 / (var3.bitsPerSample * var5) + 1;
         if (var6 == var7) {
            var7 = Util.ceilDivide(var4, var6);
            this.inputData = new byte[var3.blockSize * var7];
            this.decodedData = new ParsableByteArray(var7 * numOutputFramesToBytes(var6, var5));
            var6 = var3.frameRateHz * var3.blockSize * 8 / var6;
            this.format = new Format.Builder()
               .setSampleMimeType("audio/raw")
               .setAverageBitrate(var6)
               .setPeakBitrate(var6)
               .setMaxInputSize(numOutputFramesToBytes(var4, var5))
               .setChannelCount(var3.numChannels)
               .setSampleRate(var3.frameRateHz)
               .setPcmEncoding(2)
               .build();
         } else {
            StringBuilder var9 = new StringBuilder(56);
            var9.append("Expected frames per block: ");
            var9.append(var7);
            var9.append("; got: ");
            var9.append(var6);
            throw ParserException.createForMalformedContainer(var9.toString(), null);
         }
      }

      private void decode(byte[] var1, int var2, ParsableByteArray var3) {
         for (int var4 = 0; var4 < var2; var4++) {
            for (int var5 = 0; var5 < this.wavFormat.numChannels; var5++) {
               this.decodeBlockForChannel(var1, var4, var5, var3.getData());
            }
         }

         var2 = this.numOutputFramesToBytes(this.framesPerBlock * var2);
         var3.setPosition(0);
         var3.setLimit(var2);
      }

      private void decodeBlockForChannel(byte[] var1, int var2, int var3, byte[] var4) {
         int var5 = this.wavFormat.blockSize;
         int var10 = this.wavFormat.numChannels;
         int var11 = var2 * var5 + var3 * 4;
         int var12 = var5 / var10;
         int var6 = (short)((var1[var11 + 1] & 255) << 8 | var1[var11] & 255);
         var5 = Math.min(var1[var11 + 2] & 255, 88);
         int var7 = STEP_TABLE[var5];
         var3 = (var2 * this.framesPerBlock * var10 + var3) * 2;
         var4[var3] = (byte)(var6 & 0xFF);
         var4[var3 + 1] = (byte)(var6 >> 8);

         for (int var14 = 0; var14 < (var12 - 4) * 2; var14++) {
            int var8 = var1[var14 / 8 * var10 * 4 + var10 * 4 + var11 + var14 / 2 % 4] & 255;
            if (var14 % 2 == 0) {
               var8 &= 15;
            } else {
               var8 >>= 4;
            }

            int var9 = ((var8 & 7) * 2 + 1) * var7 >> 3;
            var7 = var9;
            if ((var8 & 8) != 0) {
               var7 = -var9;
            }

            var6 = Util.constrainValue(var6 + var7, -32768, 32767);
            var3 += var10 * 2;
            var4[var3] = (byte)(var6 & 0xFF);
            var4[var3 + 1] = (byte)(var6 >> 8);
            var7 = INDEX_TABLE[var8];
            int[] var13 = STEP_TABLE;
            var5 = Util.constrainValue(var5 + var7, 0, var13.length - 1);
            var7 = var13[var5];
         }
      }

      private int numOutputBytesToFrames(int var1) {
         return var1 / (this.wavFormat.numChannels * 2);
      }

      private int numOutputFramesToBytes(int var1) {
         return numOutputFramesToBytes(var1, this.wavFormat.numChannels);
      }

      private static int numOutputFramesToBytes(int var0, int var1) {
         return var0 * 2 * var1;
      }

      private void writeSampleMetadata(int var1) {
         long var4 = this.startTimeUs;
         long var6 = Util.scaleLargeTimestamp(this.outputFrameCount, 1000000L, (long)this.wavFormat.frameRateHz);
         int var2 = this.numOutputFramesToBytes(var1);
         int var3 = this.pendingOutputBytes;
         this.trackOutput.sampleMetadata(var4 + var6, 1, var2, var3 - var2, null);
         this.outputFrameCount += (long)var1;
         this.pendingOutputBytes -= var2;
      }

      @Override
      public void init(int var1, long var2) {
         this.extractorOutput.seekMap(new WavSeekMap(this.wavFormat, this.framesPerBlock, (long)var1, var2));
         this.trackOutput.format(this.format);
      }

      @Override
      public void reset(long var1) {
         this.pendingInputBytes = 0;
         this.startTimeUs = var1;
         this.pendingOutputBytes = 0;
         this.outputFrameCount = 0L;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      @Override
      public boolean sampleData(ExtractorInput var1, long var2) throws IOException {
         int var4 = Util.ceilDivide(this.targetSampleSizeFrames - this.numOutputBytesToFrames(this.pendingOutputBytes), this.framesPerBlock)
            * this.wavFormat.blockSize;
         boolean var6;
         if (var2 == 0L) {
            var6 = true;
         } else {
            var6 = false;
         }

         while (!var6) {
            int var5 = this.pendingInputBytes;
            if (var5 >= var4) {
               break;
            }

            var5 = (int)Math.min((long)(var4 - var5), var2);
            var5 = var1.read(this.inputData, this.pendingInputBytes, var5);
            if (var5 == -1) {
               var6 = true;
            } else {
               this.pendingInputBytes += var5;
            }
         }

         var4 = this.pendingInputBytes / this.wavFormat.blockSize;
         if (var4 > 0) {
            this.decode(this.inputData, var4, this.decodedData);
            this.pendingInputBytes = this.pendingInputBytes - var4 * this.wavFormat.blockSize;
            var4 = this.decodedData.limit();
            this.trackOutput.sampleData(this.decodedData, var4);
            var4 = this.pendingOutputBytes + var4;
            this.pendingOutputBytes = var4;
            int var14 = this.numOutputBytesToFrames(var4);
            var4 = this.targetSampleSizeFrames;
            if (var14 >= var4) {
               this.writeSampleMetadata(var4);
            }
         }

         if (var6) {
            var4 = this.numOutputBytesToFrames(this.pendingOutputBytes);
            if (var4 > 0) {
               this.writeSampleMetadata(var4);
            }
         }

         return var6;
      }
   }

   private interface OutputWriter {
      void init(int var1, long var2) throws ParserException;

      void reset(long var1);

      boolean sampleData(ExtractorInput var1, long var2) throws IOException;
   }

   private static final class PassthroughOutputWriter implements WavExtractor.OutputWriter {
      private final ExtractorOutput extractorOutput;
      private final Format format;
      private long outputFrameCount;
      private int pendingOutputBytes;
      private long startTimeUs;
      private final int targetSampleSizeBytes;
      private final TrackOutput trackOutput;
      private final WavFormat wavFormat;

      public PassthroughOutputWriter(ExtractorOutput var1, TrackOutput var2, WavFormat var3, String var4, int var5) throws ParserException {
         this.extractorOutput = var1;
         this.trackOutput = var2;
         this.wavFormat = var3;
         int var6 = var3.numChannels * var3.bitsPerSample / 8;
         if (var3.blockSize == var6) {
            int var7 = var3.frameRateHz * var6 * 8;
            var6 = Math.max(var6, var3.frameRateHz * var6 / 10);
            this.targetSampleSizeBytes = var6;
            this.format = new Format.Builder()
               .setSampleMimeType(var4)
               .setAverageBitrate(var7)
               .setPeakBitrate(var7)
               .setMaxInputSize(var6)
               .setChannelCount(var3.numChannels)
               .setSampleRate(var3.frameRateHz)
               .setPcmEncoding(var5)
               .build();
         } else {
            var5 = var3.blockSize;
            StringBuilder var8 = new StringBuilder(50);
            var8.append("Expected block size: ");
            var8.append(var6);
            var8.append("; got: ");
            var8.append(var5);
            throw ParserException.createForMalformedContainer(var8.toString(), null);
         }
      }

      @Override
      public void init(int var1, long var2) {
         this.extractorOutput.seekMap(new WavSeekMap(this.wavFormat, 1, (long)var1, var2));
         this.trackOutput.format(this.format);
      }

      @Override
      public void reset(long var1) {
         this.startTimeUs = var1;
         this.pendingOutputBytes = 0;
         this.outputFrameCount = 0L;
      }

      @Override
      public boolean sampleData(ExtractorInput var1, long var2) throws IOException {
         while (true) {
            boolean var8 = true;
            long var17;
            int var4 = (var17 = var2 - 0L) == 0L ? 0 : (var17 < 0L ? -1 : 1);
            if (var4 > 0) {
               int var6 = this.pendingOutputBytes;
               int var5 = this.targetSampleSizeBytes;
               if (var6 < var5) {
                  var4 = (int)Math.min((long)(var5 - var6), var2);
                  var4 = this.trackOutput.sampleData(var1, var4, true);
                  if (var4 == -1) {
                     var2 = 0L;
                     continue;
                  }

                  this.pendingOutputBytes += var4;
                  var2 -= (long)var4;
                  continue;
               }
            }

            int var15 = this.wavFormat.blockSize;
            int var14 = this.pendingOutputBytes / var15;
            if (var14 > 0) {
               var2 = this.startTimeUs;
               long var9 = Util.scaleLargeTimestamp(this.outputFrameCount, 1000000L, (long)this.wavFormat.frameRateHz);
               var15 = var14 * var15;
               int var7 = this.pendingOutputBytes - var15;
               this.trackOutput.sampleMetadata(var2 + var9, 1, var15, var7, null);
               this.outputFrameCount += (long)var14;
               this.pendingOutputBytes = var7;
            }

            if (var4 > 0) {
               var8 = false;
            }

            return var8;
         }
      }
   }
}
