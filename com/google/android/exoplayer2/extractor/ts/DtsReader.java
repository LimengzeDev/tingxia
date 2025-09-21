package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.DtsUtil;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class DtsReader implements ElementaryStreamReader {
   private static final int HEADER_SIZE = 18;
   private static final int STATE_FINDING_SYNC = 0;
   private static final int STATE_READING_HEADER = 1;
   private static final int STATE_READING_SAMPLE = 2;
   private int bytesRead;
   private Format format;
   private String formatId;
   private final ParsableByteArray headerScratchBytes = new ParsableByteArray(new byte[18]);
   private final String language;
   private TrackOutput output;
   private long sampleDurationUs;
   private int sampleSize;
   private int state = 0;
   private int syncBytes;
   private long timeUs = -9223372036854775807L;

   public DtsReader(String var1) {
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
      byte[] var1 = this.headerScratchBytes.getData();
      if (this.format == null) {
         Format var2 = DtsUtil.parseDtsFormat(var1, this.formatId, this.language, null);
         this.format = var2;
         this.output.format(var2);
      }

      this.sampleSize = DtsUtil.getDtsFrameSize(var1);
      this.sampleDurationUs = (long)((int)((long)DtsUtil.parseDtsAudioSampleCount(var1) * 1000000L / (long)this.format.sampleRate));
   }

   private boolean skipToNextSync(ParsableByteArray var1) {
      while (var1.bytesLeft() > 0) {
         int var2 = this.syncBytes << 8;
         this.syncBytes = var2;
         var2 |= var1.readUnsignedByte();
         this.syncBytes = var2;
         if (DtsUtil.isSyncWord(var2)) {
            byte[] var3 = this.headerScratchBytes.getData();
            var2 = this.syncBytes;
            var3[0] = (byte)(var2 >> 24 & 0xFF);
            var3[1] = (byte)(var2 >> 16 & 0xFF);
            var3[2] = (byte)(var2 >> 8 & 0xFF);
            var3[3] = (byte)(var2 & 0xFF);
            this.bytesRead = 4;
            this.syncBytes = 0;
            return true;
         }
      }

      return false;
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

               var2 = Math.min(var1.bytesLeft(), this.sampleSize - this.bytesRead);
               this.output.sampleData(var1, var2);
               var2 = this.bytesRead + var2;
               this.bytesRead = var2;
               int var3 = this.sampleSize;
               if (var2 == var3) {
                  long var4 = this.timeUs;
                  if (var4 != -9223372036854775807L) {
                     this.output.sampleMetadata(var4, 1, var3, 0, null);
                     this.timeUs = this.timeUs + this.sampleDurationUs;
                  }

                  this.state = 0;
               }
            } else if (this.continueRead(var1, this.headerScratchBytes.getData(), 18)) {
               this.parseHeader();
               this.headerScratchBytes.setPosition(0);
               this.output.sampleData(this.headerScratchBytes, 18);
               this.state = 2;
            }
         } else if (this.skipToNextSync(var1)) {
            this.state = 1;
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
      this.syncBytes = 0;
      this.timeUs = -9223372036854775807L;
   }
}
