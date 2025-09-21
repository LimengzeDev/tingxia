package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class FlacStreamMetadata {
   public static final int NOT_IN_LOOKUP_TABLE = -1;
   private static final String TAG = "FlacStreamMetadata";
   public final int bitsPerSample;
   public final int bitsPerSampleLookupKey;
   public final int channels;
   public final int maxBlockSizeSamples;
   public final int maxFrameSize;
   private final Metadata metadata;
   public final int minBlockSizeSamples;
   public final int minFrameSize;
   public final int sampleRate;
   public final int sampleRateLookupKey;
   public final FlacStreamMetadata.SeekTable seekTable;
   public final long totalSamples;

   private FlacStreamMetadata(
      int var1, int var2, int var3, int var4, int var5, int var6, int var7, long var8, FlacStreamMetadata.SeekTable var10, Metadata var11
   ) {
      this.minBlockSizeSamples = var1;
      this.maxBlockSizeSamples = var2;
      this.minFrameSize = var3;
      this.maxFrameSize = var4;
      this.sampleRate = var5;
      this.sampleRateLookupKey = getSampleRateLookupKey(var5);
      this.channels = var6;
      this.bitsPerSample = var7;
      this.bitsPerSampleLookupKey = getBitsPerSampleLookupKey(var7);
      this.totalSamples = var8;
      this.seekTable = var10;
      this.metadata = var11;
   }

   public FlacStreamMetadata(
      int var1, int var2, int var3, int var4, int var5, int var6, int var7, long var8, ArrayList<String> var10, ArrayList<PictureFrame> var11
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, null, concatenateVorbisMetadata(var10, var11));
   }

   public FlacStreamMetadata(byte[] var1, int var2) {
      ParsableBitArray var3 = new ParsableBitArray(var1);
      var3.setPosition(var2 * 8);
      this.minBlockSizeSamples = var3.readBits(16);
      this.maxBlockSizeSamples = var3.readBits(16);
      this.minFrameSize = var3.readBits(24);
      this.maxFrameSize = var3.readBits(24);
      var2 = var3.readBits(20);
      this.sampleRate = var2;
      this.sampleRateLookupKey = getSampleRateLookupKey(var2);
      this.channels = var3.readBits(3) + 1;
      var2 = var3.readBits(5) + 1;
      this.bitsPerSample = var2;
      this.bitsPerSampleLookupKey = getBitsPerSampleLookupKey(var2);
      this.totalSamples = var3.readBitsToLong(36);
      this.seekTable = null;
      this.metadata = null;
   }

   private static Metadata concatenateVorbisMetadata(List<String> var0, List<PictureFrame> var1) {
      Metadata var2 = VorbisUtil.parseVorbisComments(var0);
      return var2 == null && var1.isEmpty() ? null : new Metadata(var1).copyWithAppendedEntriesFrom(var2);
   }

   private static int getBitsPerSampleLookupKey(int var0) {
      if (var0 != 8) {
         if (var0 != 12) {
            if (var0 != 16) {
               if (var0 != 20) {
                  return var0 != 24 ? -1 : 6;
               } else {
                  return 5;
               }
            } else {
               return 4;
            }
         } else {
            return 2;
         }
      } else {
         return 1;
      }
   }

   private static int getSampleRateLookupKey(int var0) {
      switch (var0) {
         case 8000:
            return 4;
         case 16000:
            return 5;
         case 22050:
            return 6;
         case 24000:
            return 7;
         case 32000:
            return 8;
         case 44100:
            return 9;
         case 48000:
            return 10;
         case 88200:
            return 1;
         case 96000:
            return 11;
         case 176400:
            return 2;
         case 192000:
            return 3;
         default:
            return -1;
      }
   }

   public FlacStreamMetadata copyWithPictureFrames(List<PictureFrame> var1) {
      Metadata var2 = this.getMetadataCopyWithAppendedEntriesFrom(new Metadata(var1));
      return new FlacStreamMetadata(
         this.minBlockSizeSamples,
         this.maxBlockSizeSamples,
         this.minFrameSize,
         this.maxFrameSize,
         this.sampleRate,
         this.channels,
         this.bitsPerSample,
         this.totalSamples,
         this.seekTable,
         var2
      );
   }

   public FlacStreamMetadata copyWithSeekTable(FlacStreamMetadata.SeekTable var1) {
      return new FlacStreamMetadata(
         this.minBlockSizeSamples,
         this.maxBlockSizeSamples,
         this.minFrameSize,
         this.maxFrameSize,
         this.sampleRate,
         this.channels,
         this.bitsPerSample,
         this.totalSamples,
         var1,
         this.metadata
      );
   }

   public FlacStreamMetadata copyWithVorbisComments(List<String> var1) {
      Metadata var2 = this.getMetadataCopyWithAppendedEntriesFrom(VorbisUtil.parseVorbisComments(var1));
      return new FlacStreamMetadata(
         this.minBlockSizeSamples,
         this.maxBlockSizeSamples,
         this.minFrameSize,
         this.maxFrameSize,
         this.sampleRate,
         this.channels,
         this.bitsPerSample,
         this.totalSamples,
         this.seekTable,
         var2
      );
   }

   public long getApproxBytesPerFrame() {
      int var1 = this.maxFrameSize;
      long var2;
      long var4;
      if (var1 > 0) {
         var2 = ((long)var1 + (long)this.minFrameSize) / 2L;
         var4 = 1L;
      } else {
         var1 = this.minBlockSizeSamples;
         if (var1 == this.maxBlockSizeSamples && var1 > 0) {
            var2 = (long)var1;
         } else {
            var2 = 4096L;
         }

         var2 = var2 * (long)this.channels * (long)this.bitsPerSample / 8L;
         var4 = 64L;
      }

      return var2 + var4;
   }

   public int getDecodedBitrate() {
      return this.bitsPerSample * this.sampleRate * this.channels;
   }

   public long getDurationUs() {
      long var1 = this.totalSamples;
      if (var1 == 0L) {
         var1 = -9223372036854775807L;
      } else {
         var1 = var1 * 1000000L / (long)this.sampleRate;
      }

      return var1;
   }

   public Format getFormat(byte[] var1, Metadata var2) {
      var1[4] = -128;
      int var3 = this.maxFrameSize;
      if (var3 <= 0) {
         var3 = -1;
      }

      var2 = this.getMetadataCopyWithAppendedEntriesFrom(var2);
      return new Format.Builder()
         .setSampleMimeType("audio/flac")
         .setMaxInputSize(var3)
         .setChannelCount(this.channels)
         .setSampleRate(this.sampleRate)
         .setInitializationData(Collections.singletonList(var1))
         .setMetadata(var2)
         .build();
   }

   public int getMaxDecodedFrameSize() {
      return this.maxBlockSizeSamples * this.channels * (this.bitsPerSample / 8);
   }

   public Metadata getMetadataCopyWithAppendedEntriesFrom(Metadata var1) {
      Metadata var2 = this.metadata;
      if (var2 != null) {
         var1 = var2.copyWithAppendedEntriesFrom(var1);
      }

      return var1;
   }

   public long getSampleNumber(long var1) {
      return Util.constrainValue(var1 * (long)this.sampleRate / 1000000L, 0L, this.totalSamples - 1L);
   }

   public static class SeekTable {
      public final long[] pointOffsets;
      public final long[] pointSampleNumbers;

      public SeekTable(long[] var1, long[] var2) {
         this.pointSampleNumbers = var1;
         this.pointOffsets = var2;
      }
   }
}
