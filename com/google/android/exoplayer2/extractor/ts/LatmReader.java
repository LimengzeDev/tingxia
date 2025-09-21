package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class LatmReader implements ElementaryStreamReader {
   private static final int INITIAL_BUFFER_SIZE = 1024;
   private static final int STATE_FINDING_SYNC_1 = 0;
   private static final int STATE_FINDING_SYNC_2 = 1;
   private static final int STATE_READING_HEADER = 2;
   private static final int STATE_READING_SAMPLE = 3;
   private static final int SYNC_BYTE_FIRST = 86;
   private static final int SYNC_BYTE_SECOND = 224;
   private int audioMuxVersionA;
   private int bytesRead;
   private int channelCount;
   private String codecs;
   private Format format;
   private String formatId;
   private int frameLengthType;
   private final String language;
   private int numSubframes;
   private long otherDataLenBits;
   private boolean otherDataPresent;
   private TrackOutput output;
   private final ParsableBitArray sampleBitArray;
   private final ParsableByteArray sampleDataBuffer;
   private long sampleDurationUs;
   private int sampleRateHz;
   private int sampleSize;
   private int secondHeaderByte;
   private int state;
   private boolean streamMuxRead;
   private long timeUs;

   public LatmReader(String var1) {
      this.language = var1;
      ParsableByteArray var2 = new ParsableByteArray(1024);
      this.sampleDataBuffer = var2;
      this.sampleBitArray = new ParsableBitArray(var2.getData());
      this.timeUs = -9223372036854775807L;
   }

   private static long latmGetValue(ParsableBitArray var0) {
      return (long)var0.readBits((var0.readBits(2) + 1) * 8);
   }

   @RequiresNonNull({"output"})
   private void parseAudioMuxElement(ParsableBitArray var1) throws ParserException {
      if (!var1.readBit()) {
         this.streamMuxRead = true;
         this.parseStreamMuxConfig(var1);
      } else if (!this.streamMuxRead) {
         return;
      }

      if (this.audioMuxVersionA == 0) {
         if (this.numSubframes == 0) {
            this.parsePayloadMux(var1, this.parsePayloadLengthInfo(var1));
            if (this.otherDataPresent) {
               var1.skipBits((int)this.otherDataLenBits);
            }
         } else {
            throw ParserException.createForMalformedContainer(null, null);
         }
      } else {
         throw ParserException.createForMalformedContainer(null, null);
      }
   }

   private int parseAudioSpecificConfig(ParsableBitArray var1) throws ParserException {
      int var2 = var1.bitsLeft();
      AacUtil.Config var3 = AacUtil.parseAudioSpecificConfig(var1, true);
      this.codecs = var3.codecs;
      this.sampleRateHz = var3.sampleRateHz;
      this.channelCount = var3.channelCount;
      return var2 - var1.bitsLeft();
   }

   private void parseFrameLength(ParsableBitArray var1) {
      int var2 = var1.readBits(3);
      this.frameLengthType = var2;
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 != 3 && var2 != 4 && var2 != 5) {
               if (var2 != 6 && var2 != 7) {
                  throw new IllegalStateException();
               }

               var1.skipBits(1);
            } else {
               var1.skipBits(6);
            }
         } else {
            var1.skipBits(9);
         }
      } else {
         var1.skipBits(8);
      }
   }

   private int parsePayloadLengthInfo(ParsableBitArray var1) throws ParserException {
      if (this.frameLengthType != 0) {
         throw ParserException.createForMalformedContainer(null, null);
      } else {
         int var2 = 0;

         int var3;
         int var4;
         do {
            var4 = var1.readBits(8);
            var3 = var2 + var4;
            var2 = var3;
         } while (var4 == 255);

         return var3;
      }
   }

   @RequiresNonNull({"output"})
   private void parsePayloadMux(ParsableBitArray var1, int var2) {
      int var3 = var1.getPosition();
      if ((var3 & 7) == 0) {
         this.sampleDataBuffer.setPosition(var3 >> 3);
      } else {
         var1.readBits(this.sampleDataBuffer.getData(), 0, var2 * 8);
         this.sampleDataBuffer.setPosition(0);
      }

      this.output.sampleData(this.sampleDataBuffer, var2);
      long var4 = this.timeUs;
      if (var4 != -9223372036854775807L) {
         this.output.sampleMetadata(var4, 1, var2, 0, null);
         this.timeUs = this.timeUs + this.sampleDurationUs;
      }
   }

   @RequiresNonNull({"output"})
   private void parseStreamMuxConfig(ParsableBitArray var1) throws ParserException {
      int var3 = var1.readBits(1);
      int var2;
      if (var3 == 1) {
         var2 = var1.readBits(1);
      } else {
         var2 = 0;
      }

      this.audioMuxVersionA = var2;
      if (var2 != 0) {
         throw ParserException.createForMalformedContainer(null, null);
      } else {
         if (var3 == 1) {
            latmGetValue(var1);
         }

         if (!var1.readBit()) {
            throw ParserException.createForMalformedContainer(null, null);
         } else {
            this.numSubframes = var1.readBits(6);
            var2 = var1.readBits(4);
            int var4 = var1.readBits(3);
            if (var2 == 0 && var4 == 0) {
               if (var3 == 0) {
                  var2 = var1.getPosition();
                  var4 = this.parseAudioSpecificConfig(var1);
                  var1.setPosition(var2);
                  byte[] var6 = new byte[(var4 + 7) / 8];
                  var1.readBits(var6, 0, var4);
                  Format var11 = new Format.Builder()
                     .setId(this.formatId)
                     .setSampleMimeType("audio/mp4a-latm")
                     .setCodecs(this.codecs)
                     .setChannelCount(this.channelCount)
                     .setSampleRate(this.sampleRateHz)
                     .setInitializationData(Collections.singletonList(var6))
                     .setLanguage(this.language)
                     .build();
                  if (!var11.equals(this.format)) {
                     this.format = var11;
                     this.sampleDurationUs = 1024000000L / (long)var11.sampleRate;
                     this.output.format(var11);
                  }
               } else {
                  var1.skipBits((int)latmGetValue(var1) - this.parseAudioSpecificConfig(var1));
               }

               this.parseFrameLength(var1);
               boolean var5 = var1.readBit();
               this.otherDataPresent = var5;
               this.otherDataLenBits = 0L;
               if (var5) {
                  if (var3 == 1) {
                     this.otherDataLenBits = latmGetValue(var1);
                  } else {
                     do {
                        var5 = var1.readBit();
                        this.otherDataLenBits = (this.otherDataLenBits << 8) + (long)var1.readBits(8);
                     } while (var5);
                  }
               }

               if (var1.readBit()) {
                  var1.skipBits(8);
               }
            } else {
               throw ParserException.createForMalformedContainer(null, null);
            }
         }
      }
   }

   private void resetBufferForSize(int var1) {
      this.sampleDataBuffer.reset(var1);
      this.sampleBitArray.reset(this.sampleDataBuffer.getData());
   }

   @Override
   public void consume(ParsableByteArray var1) throws ParserException {
      Assertions.checkStateNotNull(this.output);

      while (var1.bytesLeft() > 0) {
         int var2 = this.state;
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     throw new IllegalStateException();
                  }

                  var2 = Math.min(var1.bytesLeft(), this.sampleSize - this.bytesRead);
                  var1.readBytes(this.sampleBitArray.data, this.bytesRead, var2);
                  var2 = this.bytesRead + var2;
                  this.bytesRead = var2;
                  if (var2 == this.sampleSize) {
                     this.sampleBitArray.setPosition(0);
                     this.parseAudioMuxElement(this.sampleBitArray);
                     this.state = 0;
                  }
               } else {
                  var2 = (this.secondHeaderByte & -225) << 8 | var1.readUnsignedByte();
                  this.sampleSize = var2;
                  if (var2 > this.sampleDataBuffer.getData().length) {
                     this.resetBufferForSize(this.sampleSize);
                  }

                  this.bytesRead = 0;
                  this.state = 3;
               }
            } else {
               var2 = var1.readUnsignedByte();
               if ((var2 & 224) == 224) {
                  this.secondHeaderByte = var2;
                  this.state = 2;
               } else if (var2 != 86) {
                  this.state = 0;
               }
            }
         } else if (var1.readUnsignedByte() == 86) {
            this.state = 1;
         }
      }
   }

   @Override
   public void createTracks(ExtractorOutput var1, TsPayloadReader.TrackIdGenerator var2) {
      var2.generateNewId();
      this.output = var1.track(var2.getTrackId(), 1);
      this.formatId = var2.getFormatId();
   }

   @Override
   public void packetFinished() {
   }

   @Override
   public void packetStarted(long var1, int var3) {
      if (var1 != -9223372036854775807L) {
         this.timeUs = var1;
      }
   }

   @Override
   public void seek() {
      this.state = 0;
      this.timeUs = -9223372036854775807L;
      this.streamMuxRead = false;
   }
}
