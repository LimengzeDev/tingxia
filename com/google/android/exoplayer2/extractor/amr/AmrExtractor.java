package com.google.android.exoplayer2.extractor.amr;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ConstantBitrateSeekMap;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class AmrExtractor implements Extractor {
   public static final ExtractorsFactory FACTORY = AmrExtractor$$ExternalSyntheticLambda0.INSTANCE;
   public static final int FLAG_ENABLE_CONSTANT_BITRATE_SEEKING = 1;
   public static final int FLAG_ENABLE_CONSTANT_BITRATE_SEEKING_ALWAYS = 2;
   private static final int MAX_FRAME_SIZE_BYTES;
   private static final int NUM_SAME_SIZE_CONSTANT_BIT_RATE_THRESHOLD = 20;
   private static final int SAMPLE_RATE_NB = 8000;
   private static final int SAMPLE_RATE_WB = 16000;
   private static final int SAMPLE_TIME_PER_FRAME_US = 20000;
   private static final byte[] amrSignatureNb = Util.getUtf8Bytes("#!AMR\n");
   private static final byte[] amrSignatureWb = Util.getUtf8Bytes("#!AMR-WB\n");
   private static final int[] frameSizeBytesByTypeNb = new int[]{13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
   private static final int[] frameSizeBytesByTypeWb;
   private int currentSampleBytesRemaining;
   private int currentSampleSize;
   private long currentSampleTimeUs;
   private ExtractorOutput extractorOutput;
   private long firstSamplePosition;
   private int firstSampleSize;
   private final int flags;
   private boolean hasOutputFormat;
   private boolean hasOutputSeekMap;
   private boolean isWideBand;
   private int numSamplesWithSameSize;
   private final byte[] scratch;
   private SeekMap seekMap;
   private long timeOffsetUs;
   private TrackOutput trackOutput;

   static {
      int[] var0 = new int[]{18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
      frameSizeBytesByTypeWb = var0;
      MAX_FRAME_SIZE_BYTES = var0[8];
   }

   public AmrExtractor() {
      this(0);
   }

   public AmrExtractor(int var1) {
      int var2 = var1;
      if ((var1 & 2) != 0) {
         var2 = var1 | 1;
      }

      this.flags = var2;
      this.scratch = new byte[1];
      this.firstSampleSize = -1;
   }

   static byte[] amrSignatureNb() {
      byte[] var0 = amrSignatureNb;
      return Arrays.copyOf(var0, var0.length);
   }

   static byte[] amrSignatureWb() {
      byte[] var0 = amrSignatureWb;
      return Arrays.copyOf(var0, var0.length);
   }

   @EnsuresNonNull({"extractorOutput", "trackOutput"})
   private void assertInitialized() {
      Assertions.checkStateNotNull(this.trackOutput);
      Util.castNonNull(this.extractorOutput);
   }

   static int frameSizeBytesByTypeNb(int var0) {
      return frameSizeBytesByTypeNb[var0];
   }

   static int frameSizeBytesByTypeWb(int var0) {
      return frameSizeBytesByTypeWb[var0];
   }

   private static int getBitrateFromFrameSize(int var0, long var1) {
      return (int)((long)(var0 * 8) * 1000000L / var1);
   }

   private SeekMap getConstantBitrateSeekMap(long var1, boolean var3) {
      int var4 = getBitrateFromFrameSize(this.firstSampleSize, 20000L);
      return new ConstantBitrateSeekMap(var1, this.firstSamplePosition, var4, this.firstSampleSize, var3);
   }

   private int getFrameSizeInBytes(int var1) throws ParserException {
      if (!this.isValidFrameType(var1)) {
         String var2;
         if (this.isWideBand) {
            var2 = "WB";
         } else {
            var2 = "NB";
         }

         StringBuilder var3 = new StringBuilder(var2.length() + 35);
         var3.append("Illegal AMR ");
         var3.append(var2);
         var3.append(" frame type ");
         var3.append(var1);
         throw ParserException.createForMalformedContainer(var3.toString(), null);
      } else {
         if (this.isWideBand) {
            var1 = frameSizeBytesByTypeWb[var1];
         } else {
            var1 = frameSizeBytesByTypeNb[var1];
         }

         return var1;
      }
   }

   private boolean isNarrowBandValidFrameType(int var1) {
      boolean var2;
      if (this.isWideBand || var1 >= 12 && var1 <= 14) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private boolean isValidFrameType(int var1) {
      boolean var2;
      if (var1 < 0 || var1 > 15 || !this.isWideBandValidFrameType(var1) && !this.isNarrowBandValidFrameType(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private boolean isWideBandValidFrameType(int var1) {
      boolean var2;
      if (!this.isWideBand || var1 >= 10 && var1 <= 13) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   @RequiresNonNull({"trackOutput"})
   private void maybeOutputFormat() {
      if (!this.hasOutputFormat) {
         this.hasOutputFormat = true;
         boolean var2 = this.isWideBand;
         String var3;
         if (var2) {
            var3 = "audio/amr-wb";
         } else {
            var3 = "audio/3gpp";
         }

         short var1;
         if (var2) {
            var1 = 16000;
         } else {
            var1 = 8000;
         }

         this.trackOutput
            .format(new Format.Builder().setSampleMimeType(var3).setMaxInputSize(MAX_FRAME_SIZE_BYTES).setChannelCount(1).setSampleRate(var1).build());
      }
   }

   @RequiresNonNull({"extractorOutput"})
   private void maybeOutputSeekMap(long var1, int var3) {
      if (!this.hasOutputSeekMap) {
         int var5 = this.flags;
         if ((var5 & 1) != 0 && var1 != -1L) {
            int var4 = this.firstSampleSize;
            if (var4 == -1 || var4 == this.currentSampleSize) {
               if (this.numSamplesWithSameSize < 20 && var3 != -1) {
                  return;
               }

               boolean var6;
               if ((var5 & 2) != 0) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               SeekMap var8 = this.getConstantBitrateSeekMap(var1, var6);
               this.seekMap = var8;
               this.extractorOutput.seekMap(var8);
               this.hasOutputSeekMap = true;
               return;
            }
         }

         SeekMap.Unseekable var7 = new SeekMap.Unseekable(-9223372036854775807L);
         this.seekMap = var7;
         this.extractorOutput.seekMap(var7);
         this.hasOutputSeekMap = true;
      }
   }

   private static boolean peekAmrSignature(ExtractorInput var0, byte[] var1) throws IOException {
      var0.resetPeekPosition();
      byte[] var2 = new byte[var1.length];
      var0.peekFully(var2, 0, var1.length);
      return Arrays.equals(var2, var1);
   }

   private int peekNextSampleSize(ExtractorInput var1) throws IOException {
      var1.resetPeekPosition();
      var1.peekFully(this.scratch, 0, 1);
      byte var2 = this.scratch[0];
      if ((var2 & 131) <= 0) {
         return this.getFrameSizeInBytes(var2 >> 3 & 15);
      } else {
         StringBuilder var3 = new StringBuilder(42);
         var3.append("Invalid padding bits for frame header ");
         var3.append((int)var2);
         throw ParserException.createForMalformedContainer(var3.toString(), null);
      }
   }

   private boolean readAmrHeader(ExtractorInput var1) throws IOException {
      byte[] var2 = amrSignatureNb;
      if (peekAmrSignature(var1, var2)) {
         this.isWideBand = false;
         var1.skipFully(var2.length);
         return true;
      } else {
         var2 = amrSignatureWb;
         if (peekAmrSignature(var1, var2)) {
            this.isWideBand = true;
            var1.skipFully(var2.length);
            return true;
         } else {
            return false;
         }
      }
   }

   @RequiresNonNull({"trackOutput"})
   private int readSample(ExtractorInput var1) throws IOException {
      if (this.currentSampleBytesRemaining == 0) {
         int var2;
         try {
            var2 = this.peekNextSampleSize(var1);
            this.currentSampleSize = var2;
         } catch (EOFException var3) {
            return -1;
         }

         this.currentSampleBytesRemaining = var2;
         if (this.firstSampleSize == -1) {
            this.firstSamplePosition = var1.getPosition();
            this.firstSampleSize = this.currentSampleSize;
         }

         if (this.firstSampleSize == this.currentSampleSize) {
            this.numSamplesWithSameSize++;
         }
      }

      int var4 = this.trackOutput.sampleData(var1, this.currentSampleBytesRemaining, true);
      if (var4 == -1) {
         return -1;
      } else {
         var4 = this.currentSampleBytesRemaining - var4;
         this.currentSampleBytesRemaining = var4;
         if (var4 > 0) {
            return 0;
         } else {
            this.trackOutput.sampleMetadata(this.timeOffsetUs + this.currentSampleTimeUs, 1, this.currentSampleSize, 0, null);
            this.currentSampleTimeUs += 20000L;
            return 0;
         }
      }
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
      if (var1.getPosition() == 0L && !this.readAmrHeader(var1)) {
         throw ParserException.createForMalformedContainer("Could not find AMR header.", null);
      } else {
         this.maybeOutputFormat();
         int var3 = this.readSample(var1);
         this.maybeOutputSeekMap(var1.getLength(), var3);
         return var3;
      }
   }

   @Override
   public void release() {
   }

   @Override
   public void seek(long var1, long var3) {
      this.currentSampleTimeUs = 0L;
      this.currentSampleSize = 0;
      this.currentSampleBytesRemaining = 0;
      if (var1 != 0L) {
         SeekMap var5 = this.seekMap;
         if (var5 instanceof ConstantBitrateSeekMap) {
            this.timeOffsetUs = ((ConstantBitrateSeekMap)var5).getTimeUsAtPosition(var1);
            return;
         }
      }

      this.timeOffsetUs = 0L;
   }

   @Override
   public boolean sniff(ExtractorInput var1) throws IOException {
      return this.readAmrHeader(var1);
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface Flags {
   }
}
