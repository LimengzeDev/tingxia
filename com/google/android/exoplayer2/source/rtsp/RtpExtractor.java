package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.source.rtsp.reader.DefaultRtpPayloadReaderFactory;
import com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

final class RtpExtractor implements Extractor {
   private boolean firstPacketRead;
   private volatile int firstSequenceNumber;
   private volatile long firstTimestamp;
   private boolean isSeekPending;
   private final Object lock;
   private long nextRtpTimestamp;
   private ExtractorOutput output;
   private final RtpPayloadReader payloadReader;
   private long playbackStartTimeUs;
   private final RtpPacketReorderingQueue reorderingQueue;
   private final ParsableByteArray rtpPacketDataBuffer;
   private final ParsableByteArray rtpPacketScratchBuffer;
   private final int trackId;

   public RtpExtractor(RtpPayloadFormat var1, int var2) {
      this.trackId = var2;
      this.payloadReader = (RtpPayloadReader)Assertions.checkNotNull(new DefaultRtpPayloadReaderFactory().createPayloadReader(var1));
      this.rtpPacketScratchBuffer = new ParsableByteArray(65507);
      this.rtpPacketDataBuffer = new ParsableByteArray();
      this.lock = new Object();
      this.reorderingQueue = new RtpPacketReorderingQueue();
      this.firstTimestamp = -9223372036854775807L;
      this.firstSequenceNumber = -1;
      this.nextRtpTimestamp = -9223372036854775807L;
      this.playbackStartTimeUs = -9223372036854775807L;
   }

   private static long getCutoffTimeMs(long var0) {
      return var0 - 30L;
   }

   public boolean hasReadFirstRtpPacket() {
      return this.firstPacketRead;
   }

   @Override
   public void init(ExtractorOutput var1) {
      this.payloadReader.createTracks(var1, this.trackId);
      var1.endTracks();
      var1.seekMap(new SeekMap.Unseekable(-9223372036854775807L));
      this.output = var1;
   }

   public void preSeek() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.lock Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: bipush 1
      // 09: putfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.isSeekPending Z
      // 0c: aload 1
      // 0d: monitorexit
      // 0e: return
      // 0f: astore 2
      // 10: aload 1
      // 11: monitorexit
      // 12: aload 2
      // 13: athrow
   }

   @Override
   public int read(ExtractorInput param1, PositionHolder param2) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.output Lcom/google/android/exoplayer2/extractor/ExtractorOutput;
      // 004: invokestatic com/google/android/exoplayer2/util/Assertions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 007: pop
      // 008: aload 1
      // 009: aload 0
      // 00a: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.rtpPacketScratchBuffer Lcom/google/android/exoplayer2/util/ParsableByteArray;
      // 00d: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.getData ()[B
      // 010: bipush 0
      // 011: ldc 65507
      // 013: invokeinterface com/google/android/exoplayer2/extractor/ExtractorInput.read ([BII)I 4
      // 018: istore 3
      // 019: iload 3
      // 01a: bipush -1
      // 01b: if_icmpne 020
      // 01e: bipush -1
      // 01f: ireturn
      // 020: iload 3
      // 021: ifne 026
      // 024: bipush 0
      // 025: ireturn
      // 026: aload 0
      // 027: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.rtpPacketScratchBuffer Lcom/google/android/exoplayer2/util/ParsableByteArray;
      // 02a: bipush 0
      // 02b: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.setPosition (I)V
      // 02e: aload 0
      // 02f: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.rtpPacketScratchBuffer Lcom/google/android/exoplayer2/util/ParsableByteArray;
      // 032: iload 3
      // 033: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.setLimit (I)V
      // 036: aload 0
      // 037: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.rtpPacketScratchBuffer Lcom/google/android/exoplayer2/util/ParsableByteArray;
      // 03a: invokestatic com/google/android/exoplayer2/source/rtsp/RtpPacket.parse (Lcom/google/android/exoplayer2/util/ParsableByteArray;)Lcom/google/android/exoplayer2/source/rtsp/RtpPacket;
      // 03d: astore 1
      // 03e: aload 1
      // 03f: ifnonnull 044
      // 042: bipush 0
      // 043: ireturn
      // 044: invokestatic android/os/SystemClock.elapsedRealtime ()J
      // 047: lstore 4
      // 049: lload 4
      // 04b: invokestatic com/google/android/exoplayer2/source/rtsp/RtpExtractor.getCutoffTimeMs (J)J
      // 04e: lstore 6
      // 050: aload 0
      // 051: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.reorderingQueue Lcom/google/android/exoplayer2/source/rtsp/RtpPacketReorderingQueue;
      // 054: aload 1
      // 055: lload 4
      // 057: invokevirtual com/google/android/exoplayer2/source/rtsp/RtpPacketReorderingQueue.offer (Lcom/google/android/exoplayer2/source/rtsp/RtpPacket;J)Z
      // 05a: pop
      // 05b: aload 0
      // 05c: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.reorderingQueue Lcom/google/android/exoplayer2/source/rtsp/RtpPacketReorderingQueue;
      // 05f: lload 6
      // 061: invokevirtual com/google/android/exoplayer2/source/rtsp/RtpPacketReorderingQueue.poll (J)Lcom/google/android/exoplayer2/source/rtsp/RtpPacket;
      // 064: astore 1
      // 065: aload 1
      // 066: ifnonnull 06b
      // 069: bipush 0
      // 06a: ireturn
      // 06b: aload 0
      // 06c: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.firstPacketRead Z
      // 06f: ifne 0ab
      // 072: aload 0
      // 073: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.firstTimestamp J
      // 076: ldc2_w -9223372036854775807
      // 079: lcmp
      // 07a: ifne 085
      // 07d: aload 0
      // 07e: aload 1
      // 07f: getfield com/google/android/exoplayer2/source/rtsp/RtpPacket.timestamp J
      // 082: putfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.firstTimestamp J
      // 085: aload 0
      // 086: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.firstSequenceNumber I
      // 089: bipush -1
      // 08a: if_icmpne 095
      // 08d: aload 0
      // 08e: aload 1
      // 08f: getfield com/google/android/exoplayer2/source/rtsp/RtpPacket.sequenceNumber I
      // 092: putfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.firstSequenceNumber I
      // 095: aload 0
      // 096: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.payloadReader Lcom/google/android/exoplayer2/source/rtsp/reader/RtpPayloadReader;
      // 099: aload 0
      // 09a: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.firstTimestamp J
      // 09d: aload 0
      // 09e: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.firstSequenceNumber I
      // 0a1: invokeinterface com/google/android/exoplayer2/source/rtsp/reader/RtpPayloadReader.onReceivingFirstPacket (JI)V 4
      // 0a6: aload 0
      // 0a7: bipush 1
      // 0a8: putfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.firstPacketRead Z
      // 0ab: aload 0
      // 0ac: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.lock Ljava/lang/Object;
      // 0af: astore 8
      // 0b1: aload 8
      // 0b3: monitorenter
      // 0b4: aload 0
      // 0b5: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.isSeekPending Z
      // 0b8: ifeq 0ff
      // 0bb: aload 0
      // 0bc: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.nextRtpTimestamp J
      // 0bf: ldc2_w -9223372036854775807
      // 0c2: lcmp
      // 0c3: ifeq 133
      // 0c6: aload 0
      // 0c7: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.playbackStartTimeUs J
      // 0ca: ldc2_w -9223372036854775807
      // 0cd: lcmp
      // 0ce: ifeq 133
      // 0d1: aload 0
      // 0d2: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.reorderingQueue Lcom/google/android/exoplayer2/source/rtsp/RtpPacketReorderingQueue;
      // 0d5: invokevirtual com/google/android/exoplayer2/source/rtsp/RtpPacketReorderingQueue.reset ()V
      // 0d8: aload 0
      // 0d9: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.payloadReader Lcom/google/android/exoplayer2/source/rtsp/reader/RtpPayloadReader;
      // 0dc: aload 0
      // 0dd: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.nextRtpTimestamp J
      // 0e0: aload 0
      // 0e1: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.playbackStartTimeUs J
      // 0e4: invokeinterface com/google/android/exoplayer2/source/rtsp/reader/RtpPayloadReader.seek (JJ)V 5
      // 0e9: aload 0
      // 0ea: bipush 0
      // 0eb: putfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.isSeekPending Z
      // 0ee: aload 0
      // 0ef: ldc2_w -9223372036854775807
      // 0f2: putfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.nextRtpTimestamp J
      // 0f5: aload 0
      // 0f6: ldc2_w -9223372036854775807
      // 0f9: putfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.playbackStartTimeUs J
      // 0fc: goto 133
      // 0ff: aload 0
      // 100: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.rtpPacketDataBuffer Lcom/google/android/exoplayer2/util/ParsableByteArray;
      // 103: aload 1
      // 104: getfield com/google/android/exoplayer2/source/rtsp/RtpPacket.payloadData [B
      // 107: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.reset ([B)V
      // 10a: aload 0
      // 10b: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.payloadReader Lcom/google/android/exoplayer2/source/rtsp/reader/RtpPayloadReader;
      // 10e: aload 0
      // 10f: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.rtpPacketDataBuffer Lcom/google/android/exoplayer2/util/ParsableByteArray;
      // 112: aload 1
      // 113: getfield com/google/android/exoplayer2/source/rtsp/RtpPacket.timestamp J
      // 116: aload 1
      // 117: getfield com/google/android/exoplayer2/source/rtsp/RtpPacket.sequenceNumber I
      // 11a: aload 1
      // 11b: getfield com/google/android/exoplayer2/source/rtsp/RtpPacket.marker Z
      // 11e: invokeinterface com/google/android/exoplayer2/source/rtsp/reader/RtpPayloadReader.consume (Lcom/google/android/exoplayer2/util/ParsableByteArray;JIZ)V 6
      // 123: aload 0
      // 124: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.reorderingQueue Lcom/google/android/exoplayer2/source/rtsp/RtpPacketReorderingQueue;
      // 127: lload 6
      // 129: invokevirtual com/google/android/exoplayer2/source/rtsp/RtpPacketReorderingQueue.poll (J)Lcom/google/android/exoplayer2/source/rtsp/RtpPacket;
      // 12c: astore 2
      // 12d: aload 2
      // 12e: astore 1
      // 12f: aload 2
      // 130: ifnonnull 0ff
      // 133: aload 8
      // 135: monitorexit
      // 136: bipush 0
      // 137: ireturn
      // 138: astore 1
      // 139: aload 8
      // 13b: monitorexit
      // 13c: aload 1
      // 13d: athrow
   }

   @Override
   public void release() {
   }

   @Override
   public void seek(long param1, long param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.lock Ljava/lang/Object;
      // 04: astore 6
      // 06: aload 6
      // 08: monitorenter
      // 09: aload 0
      // 0a: lload 1
      // 0b: putfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.nextRtpTimestamp J
      // 0e: aload 0
      // 0f: lload 3
      // 10: putfield com/google/android/exoplayer2/source/rtsp/RtpExtractor.playbackStartTimeUs J
      // 13: aload 6
      // 15: monitorexit
      // 16: return
      // 17: astore 5
      // 19: aload 6
      // 1b: monitorexit
      // 1c: aload 5
      // 1e: athrow
   }

   public void setFirstSequenceNumber(int var1) {
      this.firstSequenceNumber = var1;
   }

   public void setFirstTimestamp(long var1) {
      this.firstTimestamp = var1;
   }

   @Override
   public boolean sniff(ExtractorInput var1) {
      throw new UnsupportedOperationException("RTP packets are transmitted in a packet stream do not support sniffing.");
   }
}
