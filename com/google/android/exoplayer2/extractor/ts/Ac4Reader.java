package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class Ac4Reader implements ElementaryStreamReader {
   private static final int STATE_FINDING_SYNC = 0;
   private static final int STATE_READING_HEADER = 1;
   private static final int STATE_READING_SAMPLE = 2;
   private int bytesRead;
   private Format format;
   private String formatId;
   private boolean hasCRC;
   private final ParsableBitArray headerScratchBits;
   private final ParsableByteArray headerScratchBytes;
   private final String language;
   private boolean lastByteWasAC;
   private TrackOutput output;
   private long sampleDurationUs;
   private int sampleSize;
   private int state;
   private long timeUs;

   public Ac4Reader() {
      this(null);
   }

   public Ac4Reader(String var1) {
      ParsableBitArray var2 = new ParsableBitArray(new byte[16]);
      this.headerScratchBits = var2;
      this.headerScratchBytes = new ParsableByteArray(var2.data);
      this.state = 0;
      this.bytesRead = 0;
      this.lastByteWasAC = false;
      this.hasCRC = false;
      this.timeUs = -9223372036854775807L;
      this.language = var1;
   }

   private boolean continueRead(ParsableByteArray var1, byte[] var2, int var3) {
      int var4 = Math.min(var1.bytesLeft(), var3 - this.bytesRead);
      var1.readBytes(var2, this.bytesRead, var4);
      var4 = this.bytesRead + var4;
      this.bytesRead = var4;
      boolean var5;
      if (var4 == var3) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   @RequiresNonNull({"output"})
   private void parseHeader() {
      this.headerScratchBits.setPosition(0);
      Ac4Util.SyncFrameInfo var2 = Ac4Util.parseAc4SyncframeInfo(this.headerScratchBits);
      if (this.format == null
         || var2.channelCount != this.format.channelCount
         || var2.sampleRate != this.format.sampleRate
         || !"audio/ac4".equals(this.format.sampleMimeType)) {
         Format var1 = new Format.Builder()
            .setId(this.formatId)
            .setSampleMimeType("audio/ac4")
            .setChannelCount(var2.channelCount)
            .setSampleRate(var2.sampleRate)
            .setLanguage(this.language)
            .build();
         this.format = var1;
         this.output.format(var1);
      }

      this.sampleSize = var2.frameSize;
      this.sampleDurationUs = (long)var2.sampleCount * 1000000L / (long)this.format.sampleRate;
   }

   private boolean skipToNextSync(ParsableByteArray var1) {
      while (true) {
         int var2 = var1.bytesLeft();
         boolean var4 = false;
         boolean var3 = false;
         if (var2 > 0) {
            if (!this.lastByteWasAC) {
               if (var1.readUnsignedByte() == 172) {
                  var3 = true;
               }

               this.lastByteWasAC = var3;
               continue;
            }

            var2 = var1.readUnsignedByte();
            if (var2 == 172) {
               var3 = true;
            } else {
               var3 = false;
            }

            this.lastByteWasAC = var3;
            if (var2 != 64 && var2 != 65) {
               continue;
            }

            var3 = var4;
            if (var2 == 65) {
               var3 = true;
            }

            this.hasCRC = var3;
            return true;
         }

         return false;
      }
   }

   @Override
   public void consume(ParsableByteArray var1) {
      Assertions.checkStateNotNull(this.output);

      while (var1.bytesLeft() > 0) {
         int var2 = this.state;
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 == 2) {
                  var2 = Math.min(var1.bytesLeft(), this.sampleSize - this.bytesRead);
                  this.output.sampleData(var1, var2);
                  int var3 = this.bytesRead + var2;
                  this.bytesRead = var3;
                  var2 = this.sampleSize;
                  if (var3 == var2) {
                     long var4 = this.timeUs;
                     if (var4 != -9223372036854775807L) {
                        this.output.sampleMetadata(var4, 1, var2, 0, null);
                        this.timeUs = this.timeUs + this.sampleDurationUs;
                     }

                     this.state = 0;
                  }
               }
            } else if (this.continueRead(var1, this.headerScratchBytes.getData(), 16)) {
               this.parseHeader();
               this.headerScratchBytes.setPosition(0);
               this.output.sampleData(this.headerScratchBytes, 16);
               this.state = 2;
            }
         } else if (this.skipToNextSync(var1)) {
            this.state = 1;
            this.headerScratchBytes.getData()[0] = -84;
            byte[] var6 = this.headerScratchBytes.getData();
            byte var9;
            if (this.hasCRC) {
               var9 = 65;
            } else {
               var9 = 64;
            }

            var6[1] = (byte)var9;
            this.bytesRead = 2;
         }
      }
   }

   @Override
   public void createTracks(ExtractorOutput var1, TsPayloadReader.TrackIdGenerator var2) {
      var2.generateNewId();
      this.formatId = var2.getFormatId();
      this.output = var1.track(var2.getTrackId(), 1);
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
      this.bytesRead = 0;
      this.lastByteWasAC = false;
      this.hasCRC = false;
      this.timeUs = -9223372036854775807L;
   }
}
