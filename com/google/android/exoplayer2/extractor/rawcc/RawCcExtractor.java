package com.google.android.exoplayer2.extractor.rawcc;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class RawCcExtractor implements Extractor {
   private static final int HEADER_ID = 1380139777;
   private static final int HEADER_SIZE = 8;
   private static final int SCRATCH_SIZE = 9;
   private static final int STATE_READING_HEADER = 0;
   private static final int STATE_READING_SAMPLES = 2;
   private static final int STATE_READING_TIMESTAMP_AND_COUNT = 1;
   private static final int TIMESTAMP_SIZE_V0 = 4;
   private static final int TIMESTAMP_SIZE_V1 = 8;
   private final ParsableByteArray dataScratch;
   private final Format format;
   private int parserState;
   private int remainingSampleCount;
   private int sampleBytesWritten;
   private long timestampUs;
   private TrackOutput trackOutput;
   private int version;

   public RawCcExtractor(Format var1) {
      this.format = var1;
      this.dataScratch = new ParsableByteArray(9);
      this.parserState = 0;
   }

   private boolean parseHeader(ExtractorInput var1) throws IOException {
      this.dataScratch.reset(8);
      if (var1.readFully(this.dataScratch.getData(), 0, 8, true)) {
         if (this.dataScratch.readInt() == 1380139777) {
            this.version = this.dataScratch.readUnsignedByte();
            return true;
         } else {
            throw new IOException("Input not RawCC");
         }
      } else {
         return false;
      }
   }

   @RequiresNonNull({"trackOutput"})
   private void parseSamples(ExtractorInput var1) throws IOException {
      while (this.remainingSampleCount > 0) {
         this.dataScratch.reset(3);
         var1.readFully(this.dataScratch.getData(), 0, 3);
         this.trackOutput.sampleData(this.dataScratch, 3);
         this.sampleBytesWritten += 3;
         this.remainingSampleCount--;
      }

      int var2 = this.sampleBytesWritten;
      if (var2 > 0) {
         this.trackOutput.sampleMetadata(this.timestampUs, 1, var2, 0, null);
      }
   }

   private boolean parseTimestampAndSampleCount(ExtractorInput var1) throws IOException {
      int var2 = this.version;
      if (var2 == 0) {
         this.dataScratch.reset(5);
         if (!var1.readFully(this.dataScratch.getData(), 0, 5, true)) {
            return false;
         }

         this.timestampUs = this.dataScratch.readUnsignedInt() * 1000L / 45L;
      } else {
         if (var2 != 1) {
            StringBuilder var3 = new StringBuilder(39);
            var3.append("Unsupported version number: ");
            var3.append(var2);
            throw ParserException.createForMalformedContainer(var3.toString(), null);
         }

         this.dataScratch.reset(9);
         if (!var1.readFully(this.dataScratch.getData(), 0, 9, true)) {
            return false;
         }

         this.timestampUs = this.dataScratch.readLong();
      }

      this.remainingSampleCount = this.dataScratch.readUnsignedByte();
      this.sampleBytesWritten = 0;
      return true;
   }

   @Override
   public void init(ExtractorOutput var1) {
      var1.seekMap(new SeekMap.Unseekable(-9223372036854775807L));
      TrackOutput var2 = var1.track(0, 3);
      this.trackOutput = var2;
      var2.format(this.format);
      var1.endTracks();
   }

   @Override
   public int read(ExtractorInput var1, PositionHolder var2) throws IOException {
      Assertions.checkStateNotNull(this.trackOutput);

      while (true) {
         int var3 = this.parserState;
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 == 2) {
                  this.parseSamples(var1);
                  this.parserState = 1;
                  return 0;
               }

               throw new IllegalStateException();
            }

            if (!this.parseTimestampAndSampleCount(var1)) {
               this.parserState = 0;
               return -1;
            }

            this.parserState = 2;
         } else {
            if (!this.parseHeader(var1)) {
               return -1;
            }

            this.parserState = 1;
         }
      }
   }

   @Override
   public void release() {
   }

   @Override
   public void seek(long var1, long var3) {
      this.parserState = 0;
   }

   @Override
   public boolean sniff(ExtractorInput var1) throws IOException {
      this.dataScratch.reset(8);
      byte[] var3 = this.dataScratch.getData();
      boolean var2 = false;
      var1.peekFully(var3, 0, 8);
      if (this.dataScratch.readInt() == 1380139777) {
         var2 = true;
      }

      return var2;
   }
}
