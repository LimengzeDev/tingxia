package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPacket;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

final class RtpH264Reader implements RtpPayloadReader {
   private static final int FU_PAYLOAD_OFFSET = 2;
   private static final long MEDIA_CLOCK_FREQUENCY = 90000L;
   private static final int NAL_UNIT_TYPE_IDR = 5;
   private static final int RTP_PACKET_TYPE_FU_A = 28;
   private static final int RTP_PACKET_TYPE_STAP_A = 24;
   private static final String TAG = "RtpH264Reader";
   private int bufferFlags;
   private long firstReceivedTimestamp;
   private int fragmentedSampleSizeBytes;
   private final ParsableByteArray fuScratchBuffer;
   private final ParsableByteArray nalStartCodeArray = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
   private final RtpPayloadFormat payloadFormat;
   private int previousSequenceNumber;
   private long startTimeOffsetUs;
   private TrackOutput trackOutput;

   public RtpH264Reader(RtpPayloadFormat var1) {
      this.payloadFormat = var1;
      this.fuScratchBuffer = new ParsableByteArray();
      this.firstReceivedTimestamp = -9223372036854775807L;
      this.previousSequenceNumber = -1;
   }

   private static int getBufferFlagsFromNalType(int var0) {
      byte var1;
      if (var0 == 5) {
         var1 = 1;
      } else {
         var1 = 0;
      }

      return var1;
   }

   @RequiresNonNull({"trackOutput"})
   private void processFragmentationUnitPacket(ParsableByteArray var1, int var2) {
      byte var3 = var1.getData()[0];
      byte var4 = var1.getData()[1];
      int var5 = var3 & 224 | var4 & 31;
      boolean var7;
      if ((var4 & 128) > 0) {
         var7 = 1;
      } else {
         var7 = 0;
      }

      boolean var9;
      if ((var4 & 64) > 0) {
         var9 = true;
      } else {
         var9 = false;
      }

      if (var7) {
         this.fragmentedSampleSizeBytes = this.fragmentedSampleSizeBytes + this.writeStartCode();
         var1.getData()[1] = (byte)var5;
         this.fuScratchBuffer.reset(var1.getData());
         this.fuScratchBuffer.setPosition(1);
      } else {
         var7 = RtpPacket.getNextSequenceNumber(this.previousSequenceNumber);
         if (var2 != var7) {
            Log.w(
               "RtpH264Reader",
               Util.formatInvariant(
                  "Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", new Object[]{var7, var2}
               )
            );
            return;
         }

         this.fuScratchBuffer.reset(var1.getData());
         this.fuScratchBuffer.setPosition(2);
      }

      var2 = this.fuScratchBuffer.bytesLeft();
      this.trackOutput.sampleData(this.fuScratchBuffer, var2);
      this.fragmentedSampleSizeBytes += var2;
      if (var9) {
         this.bufferFlags = getBufferFlagsFromNalType(var5 & 31);
      }
   }

   @RequiresNonNull({"trackOutput"})
   private void processSingleNalUnitPacket(ParsableByteArray var1) {
      int var2 = var1.bytesLeft();
      this.fragmentedSampleSizeBytes = this.fragmentedSampleSizeBytes + this.writeStartCode();
      this.trackOutput.sampleData(var1, var2);
      this.fragmentedSampleSizeBytes += var2;
      this.bufferFlags = getBufferFlagsFromNalType(var1.getData()[0] & 31);
   }

   @RequiresNonNull({"trackOutput"})
   private void processSingleTimeAggregationPacket(ParsableByteArray var1) {
      var1.readUnsignedByte();

      while (var1.bytesLeft() > 4) {
         int var2 = var1.readUnsignedShort();
         this.fragmentedSampleSizeBytes = this.fragmentedSampleSizeBytes + this.writeStartCode();
         this.trackOutput.sampleData(var1, var2);
         this.fragmentedSampleSizeBytes += var2;
      }

      this.bufferFlags = 0;
   }

   private static long toSampleUs(long var0, long var2, long var4) {
      return var0 + Util.scaleLargeTimestamp(var2 - var4, 1000000L, 90000L);
   }

   private int writeStartCode() {
      this.nalStartCodeArray.setPosition(0);
      int var1 = this.nalStartCodeArray.bytesLeft();
      ((TrackOutput)Assertions.checkNotNull(this.trackOutput)).sampleData(this.nalStartCodeArray, var1);
      return var1;
   }

   @Override
   public void consume(ParsableByteArray var1, long var2, int var4, boolean var5) throws ParserException {
      byte var6;
      try {
         var6 = var1.getData()[0];
      } catch (IndexOutOfBoundsException var7) {
         throw ParserException.createForMalformedManifest(null, var7);
      }

      var6 &= 31;
      Assertions.checkStateNotNull(this.trackOutput);
      if (var6 > 0 && var6 < 24) {
         this.processSingleNalUnitPacket(var1);
      } else if (var6 == 24) {
         this.processSingleTimeAggregationPacket(var1);
      } else {
         if (var6 != 28) {
            throw ParserException.createForMalformedManifest(String.format("RTP H264 packetization mode [%d] not supported.", var6), null);
         }

         this.processFragmentationUnitPacket(var1, var4);
      }

      if (var5) {
         if (this.firstReceivedTimestamp == -9223372036854775807L) {
            this.firstReceivedTimestamp = var2;
         }

         var2 = toSampleUs(this.startTimeOffsetUs, var2, this.firstReceivedTimestamp);
         this.trackOutput.sampleMetadata(var2, this.bufferFlags, this.fragmentedSampleSizeBytes, 0, null);
         this.fragmentedSampleSizeBytes = 0;
      }

      this.previousSequenceNumber = var4;
   }

   @Override
   public void createTracks(ExtractorOutput var1, int var2) {
      TrackOutput var3 = var1.track(var2, 2);
      this.trackOutput = var3;
      ((TrackOutput)Util.castNonNull(var3)).format(this.payloadFormat.format);
   }

   @Override
   public void onReceivingFirstPacket(long var1, int var3) {
   }

   @Override
   public void seek(long var1, long var3) {
      this.firstReceivedTimestamp = var1;
      this.fragmentedSampleSizeBytes = 0;
      this.startTimeOffsetUs = var3;
   }
}
