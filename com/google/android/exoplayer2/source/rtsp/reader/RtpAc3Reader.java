package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

public final class RtpAc3Reader implements RtpPayloadReader {
   private static final int AC3_FRAME_TYPE_COMPLETE_FRAME = 0;
   private static final int AC3_FRAME_TYPE_INITIAL_FRAGMENT_A = 1;
   private static final int AC3_FRAME_TYPE_INITIAL_FRAGMENT_B = 2;
   private static final int AC3_FRAME_TYPE_NON_INITIAL_FRAGMENT = 3;
   private static final int AC3_PAYLOAD_HEADER_SIZE = 2;
   private long firstReceivedTimestamp;
   private int numBytesPendingMetadataOutput;
   private final RtpPayloadFormat payloadFormat;
   private long sampleTimeUsOfFramePendingMetadataOutput;
   private final ParsableBitArray scratchBitBuffer;
   private long startTimeOffsetUs;
   private TrackOutput trackOutput;

   public RtpAc3Reader(RtpPayloadFormat var1) {
      this.payloadFormat = var1;
      this.scratchBitBuffer = new ParsableBitArray();
      this.firstReceivedTimestamp = -9223372036854775807L;
   }

   private void maybeOutputSampleMetadata() {
      if (this.numBytesPendingMetadataOutput > 0) {
         this.outputSampleMetadataForFragmentedPackets();
      }
   }

   private void outputSampleMetadataForFragmentedPackets() {
      ((TrackOutput)Util.castNonNull(this.trackOutput))
         .sampleMetadata(this.sampleTimeUsOfFramePendingMetadataOutput, 1, this.numBytesPendingMetadataOutput, 0, null);
      this.numBytesPendingMetadataOutput = 0;
   }

   private void processFragmentedPacket(ParsableByteArray var1, boolean var2, int var3, long var4) {
      int var6 = var1.bytesLeft();
      ((TrackOutput)Assertions.checkNotNull(this.trackOutput)).sampleData(var1, var6);
      this.numBytesPendingMetadataOutput += var6;
      this.sampleTimeUsOfFramePendingMetadataOutput = var4;
      if (var2 && var3 == 3) {
         this.outputSampleMetadataForFragmentedPackets();
      }
   }

   private void processMultiFramePacket(ParsableByteArray var1, int var2, long var3) {
      this.scratchBitBuffer.reset(var1.getData());
      this.scratchBitBuffer.skipBytes(2);

      for (int var5 = 0; var5 < var2; var5++) {
         Ac3Util.SyncFrameInfo var6 = Ac3Util.parseAc3SyncframeInfo(this.scratchBitBuffer);
         ((TrackOutput)Assertions.checkNotNull(this.trackOutput)).sampleData(var1, var6.frameSize);
         ((TrackOutput)Util.castNonNull(this.trackOutput)).sampleMetadata(var3, 1, var6.frameSize, 0, null);
         var3 += (long)(var6.sampleCount / var6.sampleRate) * 1000000L;
         this.scratchBitBuffer.skipBytes(var6.frameSize);
      }
   }

   private void processSingleFramePacket(ParsableByteArray var1, long var2) {
      int var4 = var1.bytesLeft();
      ((TrackOutput)Assertions.checkNotNull(this.trackOutput)).sampleData(var1, var4);
      ((TrackOutput)Util.castNonNull(this.trackOutput)).sampleMetadata(var2, 1, var4, 0, null);
   }

   private static long toSampleTimeUs(long var0, long var2, long var4, int var6) {
      return var0 + Util.scaleLargeTimestamp(var2 - var4, 1000000L, (long)var6);
   }

   @Override
   public void consume(ParsableByteArray var1, long var2, int var4, boolean var5) {
      int var6 = var1.readUnsignedByte() & 3;
      var4 = var1.readUnsignedByte() & 0xFF;
      var2 = toSampleTimeUs(this.startTimeOffsetUs, var2, this.firstReceivedTimestamp, this.payloadFormat.clockRate);
      if (var6 != 0) {
         if (var6 != 1 && var6 != 2) {
            if (var6 != 3) {
               throw new IllegalArgumentException(String.valueOf(var6));
            }
         } else {
            this.maybeOutputSampleMetadata();
         }

         this.processFragmentedPacket(var1, var5, var6, var2);
      } else {
         this.maybeOutputSampleMetadata();
         if (var4 == 1) {
            this.processSingleFramePacket(var1, var2);
         } else {
            this.processMultiFramePacket(var1, var4, var2);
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
      boolean var4;
      if (this.firstReceivedTimestamp == -9223372036854775807L) {
         var4 = true;
      } else {
         var4 = false;
      }

      Assertions.checkState(var4);
      this.firstReceivedTimestamp = var1;
   }

   @Override
   public void seek(long var1, long var3) {
      this.firstReceivedTimestamp = var1;
      this.startTimeOffsetUs = var3;
   }
}
