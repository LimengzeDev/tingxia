package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class PsExtractor implements Extractor {
   public static final int AUDIO_STREAM = 192;
   public static final int AUDIO_STREAM_MASK = 224;
   public static final ExtractorsFactory FACTORY = PsExtractor$$ExternalSyntheticLambda0.INSTANCE;
   private static final long MAX_SEARCH_LENGTH = 1048576L;
   private static final long MAX_SEARCH_LENGTH_AFTER_AUDIO_AND_VIDEO_FOUND = 8192L;
   private static final int MAX_STREAM_ID_PLUS_ONE = 256;
   static final int MPEG_PROGRAM_END_CODE = 441;
   static final int PACKET_START_CODE_PREFIX = 1;
   static final int PACK_START_CODE = 442;
   public static final int PRIVATE_STREAM_1 = 189;
   static final int SYSTEM_HEADER_START_CODE = 443;
   public static final int VIDEO_STREAM = 224;
   public static final int VIDEO_STREAM_MASK = 240;
   private final PsDurationReader durationReader;
   private boolean foundAllTracks;
   private boolean foundAudioTrack;
   private boolean foundVideoTrack;
   private boolean hasOutputSeekMap;
   private long lastTrackPosition;
   private ExtractorOutput output;
   private PsBinarySearchSeeker psBinarySearchSeeker;
   private final ParsableByteArray psPacketBuffer;
   private final SparseArray<PsExtractor.PesReader> psPayloadReaders;
   private final TimestampAdjuster timestampAdjuster;

   public PsExtractor() {
      this(new TimestampAdjuster(0L));
   }

   public PsExtractor(TimestampAdjuster var1) {
      this.timestampAdjuster = var1;
      this.psPacketBuffer = new ParsableByteArray(4096);
      this.psPayloadReaders = new SparseArray();
      this.durationReader = new PsDurationReader();
   }

   @RequiresNonNull({"output"})
   private void maybeOutputSeekMap(long var1) {
      if (!this.hasOutputSeekMap) {
         this.hasOutputSeekMap = true;
         if (this.durationReader.getDurationUs() != -9223372036854775807L) {
            PsBinarySearchSeeker var3 = new PsBinarySearchSeeker(this.durationReader.getScrTimestampAdjuster(), this.durationReader.getDurationUs(), var1);
            this.psBinarySearchSeeker = var3;
            this.output.seekMap(var3.getSeekMap());
         } else {
            this.output.seekMap(new SeekMap.Unseekable(this.durationReader.getDurationUs()));
         }
      }
   }

   @Override
   public void init(ExtractorOutput var1) {
      this.output = var1;
   }

   @Override
   public int read(ExtractorInput var1, PositionHolder var2) throws IOException {
      Assertions.checkStateNotNull(this.output);
      long var5 = var1.getLength();
      long var19;
      int var4 = (var19 = var5 - -1L) == 0L ? 0 : (var19 < 0L ? -1 : 1);
      boolean var3;
      if (var4) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      if (var3 && !this.durationReader.isDurationReadFinished()) {
         return this.durationReader.readDuration(var1, var2);
      } else {
         this.maybeOutputSeekMap(var5);
         PsBinarySearchSeeker var7 = this.psBinarySearchSeeker;
         if (var7 != null && var7.isSeeking()) {
            return this.psBinarySearchSeeker.handlePendingSeek(var1, var2);
         } else {
            var1.resetPeekPosition();
            if (var4) {
               var5 -= var1.getPeekPosition();
            } else {
               var5 = -1L;
            }

            if (var5 != -1L && var5 < 4L) {
               return -1;
            } else if (!var1.peekFully(this.psPacketBuffer.getData(), 0, 4, true)) {
               return -1;
            } else {
               this.psPacketBuffer.setPosition(0);
               var3 = this.psPacketBuffer.readInt();
               if (var3 == 441) {
                  return -1;
               } else if (var3 == 442) {
                  var1.peekFully(this.psPacketBuffer.getData(), 0, 10);
                  this.psPacketBuffer.setPosition(9);
                  var1.skipFully((this.psPacketBuffer.readUnsignedByte() & 7) + 14);
                  return 0;
               } else if (var3 == 443) {
                  var1.peekFully(this.psPacketBuffer.getData(), 0, 2);
                  this.psPacketBuffer.setPosition(0);
                  var1.skipFully(this.psPacketBuffer.readUnsignedShort() + 6);
                  return 0;
               } else if ((var3 & -256) >> 8 != 1) {
                  var1.skipFully(1);
                  return 0;
               } else {
                  var3 &= 255;
                  PsExtractor.PesReader var8 = (PsExtractor.PesReader)this.psPayloadReaders.get(var3);
                  PsExtractor.PesReader var10 = var8;
                  if (!this.foundAllTracks) {
                     PsExtractor.PesReader var17 = var8;
                     if (var8 == null) {
                        Object var11 = null;
                        if (var3 == 189) {
                           var11 = new Ac3Reader();
                           this.foundAudioTrack = true;
                           this.lastTrackPosition = var1.getPosition();
                        } else if ((var3 & 224) == 192) {
                           var11 = new MpegAudioReader();
                           this.foundAudioTrack = true;
                           this.lastTrackPosition = var1.getPosition();
                        } else if ((var3 & 240) == 224) {
                           var11 = new H262Reader();
                           this.foundVideoTrack = true;
                           this.lastTrackPosition = var1.getPosition();
                        }

                        var17 = var8;
                        if (var11 != null) {
                           TsPayloadReader.TrackIdGenerator var18 = new TsPayloadReader.TrackIdGenerator(var3, 256);
                           ((ElementaryStreamReader)var11).createTracks(this.output, var18);
                           var17 = new PsExtractor.PesReader((ElementaryStreamReader)var11, this.timestampAdjuster);
                           this.psPayloadReaders.put(var3, var17);
                        }
                     }

                     if (this.foundAudioTrack && this.foundVideoTrack) {
                        var5 = this.lastTrackPosition + 8192L;
                     } else {
                        var5 = 1048576L;
                     }

                     var10 = var17;
                     if (var1.getPosition() > var5) {
                        this.foundAllTracks = true;
                        this.output.endTracks();
                        var10 = var17;
                     }
                  }

                  var1.peekFully(this.psPacketBuffer.getData(), 0, 2);
                  this.psPacketBuffer.setPosition(0);
                  var3 = this.psPacketBuffer.readUnsignedShort() + 6;
                  if (var10 == null) {
                     var1.skipFully(var3);
                  } else {
                     this.psPacketBuffer.reset(var3);
                     var1.readFully(this.psPacketBuffer.getData(), 0, var3);
                     this.psPacketBuffer.setPosition(6);
                     var10.consume(this.psPacketBuffer);
                     ParsableByteArray var9 = this.psPacketBuffer;
                     var9.setLimit(var9.capacity());
                  }

                  return 0;
               }
            }
         }
      }
   }

   @Override
   public void release() {
   }

   @Override
   public void seek(long var1, long var3) {
      var1 = this.timestampAdjuster.getTimestampOffsetUs();
      boolean var8 = true;
      byte var7 = 0;
      boolean var5;
      if (var1 == -9223372036854775807L) {
         var5 = 1;
      } else {
         var5 = 0;
      }

      boolean var6 = (boolean)var5;
      if (!var5) {
         var1 = this.timestampAdjuster.getFirstSampleTimestampUs();
         if (var1 != -9223372036854775807L && var1 != 0L && var1 != var3) {
            var5 = var8;
         } else {
            var5 = (boolean)0;
         }

         var6 = var5;
      }

      if (var6) {
         this.timestampAdjuster.reset(var3);
      }

      PsBinarySearchSeeker var9 = this.psBinarySearchSeeker;
      var5 = var7;
      if (var9 != null) {
         var9.setSeekTargetUs(var3);
         var5 = var7;
      }

      while (var5 < this.psPayloadReaders.size()) {
         ((PsExtractor.PesReader)this.psPayloadReaders.valueAt(var5)).seek();
         var5++;
      }
   }

   @Override
   public boolean sniff(ExtractorInput var1) throws IOException {
      byte[] var3 = new byte[14];
      boolean var2 = false;
      var1.peekFully(var3, 0, 14);
      if (442 != ((var3[0] & 255) << 24 | (var3[1] & 255) << 16 | (var3[2] & 255) << 8 | var3[3] & 255)) {
         return false;
      } else if ((var3[4] & 196) != 68) {
         return false;
      } else if ((var3[6] & 4) != 4) {
         return false;
      } else if ((var3[8] & 4) != 4) {
         return false;
      } else if ((var3[9] & 1) != 1) {
         return false;
      } else if ((var3[12] & 3) != 3) {
         return false;
      } else {
         var1.advancePeekPosition(var3[13] & 7);
         var1.peekFully(var3, 0, 3);
         if (1 == ((var3[0] & 255) << 16 | (var3[1] & 255) << 8 | var3[2] & 255)) {
            var2 = true;
         }

         return var2;
      }
   }

   private static final class PesReader {
      private static final int PES_SCRATCH_SIZE = 64;
      private boolean dtsFlag;
      private int extendedHeaderLength;
      private final ElementaryStreamReader pesPayloadReader;
      private final ParsableBitArray pesScratch;
      private boolean ptsFlag;
      private boolean seenFirstDts;
      private long timeUs;
      private final TimestampAdjuster timestampAdjuster;

      public PesReader(ElementaryStreamReader var1, TimestampAdjuster var2) {
         this.pesPayloadReader = var1;
         this.timestampAdjuster = var2;
         this.pesScratch = new ParsableBitArray(new byte[64]);
      }

      private void parseHeader() {
         this.pesScratch.skipBits(8);
         this.ptsFlag = this.pesScratch.readBit();
         this.dtsFlag = this.pesScratch.readBit();
         this.pesScratch.skipBits(6);
         this.extendedHeaderLength = this.pesScratch.readBits(8);
      }

      private void parseHeaderExtension() {
         this.timeUs = 0L;
         if (this.ptsFlag) {
            this.pesScratch.skipBits(4);
            long var11 = (long)this.pesScratch.readBits(3);
            this.pesScratch.skipBits(1);
            long var9 = (long)(this.pesScratch.readBits(15) << 15);
            this.pesScratch.skipBits(1);
            long var1 = (long)this.pesScratch.readBits(15);
            this.pesScratch.skipBits(1);
            if (!this.seenFirstDts && this.dtsFlag) {
               this.pesScratch.skipBits(4);
               long var5 = (long)this.pesScratch.readBits(3);
               this.pesScratch.skipBits(1);
               long var3 = (long)(this.pesScratch.readBits(15) << 15);
               this.pesScratch.skipBits(1);
               long var7 = (long)this.pesScratch.readBits(15);
               this.pesScratch.skipBits(1);
               this.timestampAdjuster.adjustTsTimestamp(var5 << 30 | var3 | var7);
               this.seenFirstDts = true;
            }

            this.timeUs = this.timestampAdjuster.adjustTsTimestamp(var11 << 30 | var9 | var1);
         }
      }

      public void consume(ParsableByteArray var1) throws ParserException {
         var1.readBytes(this.pesScratch.data, 0, 3);
         this.pesScratch.setPosition(0);
         this.parseHeader();
         var1.readBytes(this.pesScratch.data, 0, this.extendedHeaderLength);
         this.pesScratch.setPosition(0);
         this.parseHeaderExtension();
         this.pesPayloadReader.packetStarted(this.timeUs, 4);
         this.pesPayloadReader.consume(var1);
         this.pesPayloadReader.packetFinished();
      }

      public void seek() {
         this.seenFirstDts = false;
         this.pesPayloadReader.seek();
      }
   }
}
