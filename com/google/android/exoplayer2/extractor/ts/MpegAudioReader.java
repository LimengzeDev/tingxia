package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class MpegAudioReader implements ElementaryStreamReader {
   private static final int HEADER_SIZE = 4;
   private static final int STATE_FINDING_HEADER = 0;
   private static final int STATE_READING_FRAME = 2;
   private static final int STATE_READING_HEADER = 1;
   private String formatId;
   private int frameBytesRead;
   private long frameDurationUs;
   private int frameSize;
   private boolean hasOutputFormat;
   private final MpegAudioUtil.Header header;
   private final ParsableByteArray headerScratch;
   private final String language;
   private boolean lastByteWasFF;
   private TrackOutput output;
   private int state = 0;
   private long timeUs;

   public MpegAudioReader() {
      this(null);
   }

   public MpegAudioReader(String var1) {
      ParsableByteArray var2 = new ParsableByteArray(4);
      this.headerScratch = var2;
      var2.getData()[0] = -1;
      this.header = new MpegAudioUtil.Header();
      this.timeUs = -9223372036854775807L;
      this.language = var1;
   }

   private void findHeader(ParsableByteArray var1) {
      byte[] var6 = var1.getData();
      int var2 = var1.getPosition();

      int var4;
      for (var4 = var1.limit(); var2 < var4; var2++) {
         boolean var5;
         if ((var6[var2] & 255) == 255) {
            var5 = true;
         } else {
            var5 = false;
         }

         boolean var3;
         if (this.lastByteWasFF && (var6[var2] & 224) == 224) {
            var3 = true;
         } else {
            var3 = false;
         }

         this.lastByteWasFF = var5;
         if (var3) {
            var1.setPosition(var2 + 1);
            this.lastByteWasFF = false;
            this.headerScratch.getData()[1] = var6[var2];
            this.frameBytesRead = 2;
            this.state = 1;
            return;
         }
      }

      var1.setPosition(var4);
   }

   @RequiresNonNull({"output"})
   private void readFrameRemainder(ParsableByteArray var1) {
      int var2 = Math.min(var1.bytesLeft(), this.frameSize - this.frameBytesRead);
      this.output.sampleData(var1, var2);
      var2 = this.frameBytesRead + var2;
      this.frameBytesRead = var2;
      int var3 = this.frameSize;
      if (var2 >= var3) {
         long var4 = this.timeUs;
         if (var4 != -9223372036854775807L) {
            this.output.sampleMetadata(var4, 1, var3, 0, null);
            this.timeUs = this.timeUs + this.frameDurationUs;
         }

         this.frameBytesRead = 0;
         this.state = 0;
      }
   }

   @RequiresNonNull({"output"})
   private void readHeaderRemainder(ParsableByteArray var1) {
      int var2 = Math.min(var1.bytesLeft(), 4 - this.frameBytesRead);
      var1.readBytes(this.headerScratch.getData(), this.frameBytesRead, var2);
      var2 = this.frameBytesRead + var2;
      this.frameBytesRead = var2;
      if (var2 >= 4) {
         this.headerScratch.setPosition(0);
         if (!this.header.setForHeaderData(this.headerScratch.readInt())) {
            this.frameBytesRead = 0;
            this.state = 1;
         } else {
            this.frameSize = this.header.frameSize;
            if (!this.hasOutputFormat) {
               this.frameDurationUs = (long)this.header.samplesPerFrame * 1000000L / (long)this.header.sampleRate;
               Format var3 = new Format.Builder()
                  .setId(this.formatId)
                  .setSampleMimeType(this.header.mimeType)
                  .setMaxInputSize(4096)
                  .setChannelCount(this.header.channels)
                  .setSampleRate(this.header.sampleRate)
                  .setLanguage(this.language)
                  .build();
               this.output.format(var3);
               this.hasOutputFormat = true;
            }

            this.headerScratch.setPosition(0);
            this.output.sampleData(this.headerScratch, 4);
            this.state = 2;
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
               if (var2 != 2) {
                  throw new IllegalStateException();
               }

               this.readFrameRemainder(var1);
            } else {
               this.readHeaderRemainder(var1);
            }
         } else {
            this.findHeader(var1);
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
      this.frameBytesRead = 0;
      this.lastByteWasFF = false;
      this.timeUs = -9223372036854775807L;
   }
}
