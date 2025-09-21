package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class Ac3Reader implements ElementaryStreamReader {
   private static final int HEADER_SIZE = 128;
   private static final int STATE_FINDING_SYNC = 0;
   private static final int STATE_READING_HEADER = 1;
   private static final int STATE_READING_SAMPLE = 2;
   private int bytesRead;
   private Format format;
   private String formatId;
   private final ParsableBitArray headerScratchBits;
   private final ParsableByteArray headerScratchBytes;
   private final String language;
   private boolean lastByteWas0B;
   private TrackOutput output;
   private long sampleDurationUs;
   private int sampleSize;
   private int state;
   private long timeUs;

   public Ac3Reader() {
      this(null);
   }

   public Ac3Reader(String var1) {
      ParsableBitArray var2 = new ParsableBitArray(new byte[128]);
      this.headerScratchBits = var2;
      this.headerScratchBytes = new ParsableByteArray(var2.data);
      this.state = 0;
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
      Ac3Util.SyncFrameInfo var1 = Ac3Util.parseAc3SyncframeInfo(this.headerScratchBits);
      if (this.format == null
         || var1.channelCount != this.format.channelCount
         || var1.sampleRate != this.format.sampleRate
         || !Util.areEqual(var1.mimeType, this.format.sampleMimeType)) {
         Format var2 = new Format.Builder()
            .setId(this.formatId)
            .setSampleMimeType(var1.mimeType)
            .setChannelCount(var1.channelCount)
            .setSampleRate(var1.sampleRate)
            .setLanguage(this.language)
            .build();
         this.format = var2;
         this.output.format(var2);
      }

      this.sampleSize = var1.frameSize;
      this.sampleDurationUs = (long)var1.sampleCount * 1000000L / (long)this.format.sampleRate;
   }

   private boolean skipToNextSync(ParsableByteArray var1) {
      while (true) {
         int var2 = var1.bytesLeft();
         boolean var4 = false;
         boolean var3 = false;
         if (var2 <= 0) {
            return false;
         }

         if (!this.lastByteWas0B) {
            if (var1.readUnsignedByte() == 11) {
               var3 = true;
            }

            this.lastByteWas0B = var3;
         } else {
            var2 = var1.readUnsignedByte();
            if (var2 == 119) {
               this.lastByteWas0B = false;
               return true;
            }

            var3 = var4;
            if (var2 == 11) {
               var3 = true;
            }

            this.lastByteWas0B = var3;
         }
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
            } else if (this.continueRead(var1, this.headerScratchBytes.getData(), 128)) {
               this.parseHeader();
               this.headerScratchBytes.setPosition(0);
               this.output.sampleData(this.headerScratchBytes, 128);
               this.state = 2;
            }
         } else if (this.skipToNextSync(var1)) {
            this.state = 1;
            this.headerScratchBytes.getData()[0] = 11;
            this.headerScratchBytes.getData()[1] = 119;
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
      this.lastByteWas0B = false;
      this.timeUs = -9223372036854775807L;
   }
}
