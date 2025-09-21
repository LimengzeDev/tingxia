package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;

final class RtpAacReader implements RtpPayloadReader {
   private static final String AAC_HIGH_BITRATE_MODE = "AAC-hbr";
   private static final String AAC_LOW_BITRATE_MODE = "AAC-lbr";
   private static final String TAG = "RtpAacReader";
   private final ParsableBitArray auHeaderScratchBit;
   private final int auIndexFieldBitSize;
   private final int auSizeFieldBitSize;
   private long firstReceivedTimestamp;
   private final int numBitsInAuHeader;
   private final RtpPayloadFormat payloadFormat;
   private final int sampleRate;
   private long startTimeOffsetUs;
   private TrackOutput trackOutput;

   public RtpAacReader(RtpPayloadFormat var1) {
      this.payloadFormat = var1;
      this.auHeaderScratchBit = new ParsableBitArray();
      this.sampleRate = var1.clockRate;
      String var2 = (String)Assertions.checkNotNull((String)var1.fmtpParameters.get("mode"));
      if (Ascii.equalsIgnoreCase(var2, "AAC-hbr")) {
         this.auSizeFieldBitSize = 13;
         this.auIndexFieldBitSize = 3;
      } else {
         if (!Ascii.equalsIgnoreCase(var2, "AAC-lbr")) {
            throw new UnsupportedOperationException("AAC mode not supported");
         }

         this.auSizeFieldBitSize = 6;
         this.auIndexFieldBitSize = 2;
      }

      this.numBitsInAuHeader = this.auIndexFieldBitSize + this.auSizeFieldBitSize;
   }

   private static void outputSampleMetadata(TrackOutput var0, long var1, int var3) {
      var0.sampleMetadata(var1, 1, var3, 0, null);
   }

   private static long toSampleTimeUs(long var0, long var2, long var4, int var6) {
      return var0 + Util.scaleLargeTimestamp(var2 - var4, 1000000L, (long)var6);
   }

   @Override
   public void consume(ParsableByteArray var1, long var2, int var4, boolean var5) {
      Assertions.checkNotNull(this.trackOutput);
      int var9 = var1.readShort();
      int var6 = var9 / this.numBitsInAuHeader;
      var2 = toSampleTimeUs(this.startTimeOffsetUs, var2, this.firstReceivedTimestamp, this.sampleRate);
      this.auHeaderScratchBit.reset(var1);
      if (var6 == 1) {
         var9 = this.auHeaderScratchBit.readBits(this.auSizeFieldBitSize);
         this.auHeaderScratchBit.skipBits(this.auIndexFieldBitSize);
         this.trackOutput.sampleData(var1, var1.bytesLeft());
         if (var5) {
            outputSampleMetadata(this.trackOutput, var2, var9);
         }
      } else {
         var1.skipBytes((var9 + 7) / 8);

         for (int var11 = 0; var11 < var6; var11++) {
            int var7 = this.auHeaderScratchBit.readBits(this.auSizeFieldBitSize);
            this.auHeaderScratchBit.skipBits(this.auIndexFieldBitSize);
            this.trackOutput.sampleData(var1, var7);
            outputSampleMetadata(this.trackOutput, var2, var7);
            var2 += Util.scaleLargeTimestamp((long)var6, 1000000L, (long)this.sampleRate);
         }
      }
   }

   @Override
   public void createTracks(ExtractorOutput var1, int var2) {
      TrackOutput var3 = var1.track(var2, 1);
      this.trackOutput = var3;
      var3.format(this.payloadFormat.format);
   }

   @Override
   public void onReceivingFirstPacket(long var1, int var3) {
      this.firstReceivedTimestamp = var1;
   }

   @Override
   public void seek(long var1, long var3) {
      this.firstReceivedTimestamp = var1;
      this.startTimeOffsetUs = var3;
   }
}
