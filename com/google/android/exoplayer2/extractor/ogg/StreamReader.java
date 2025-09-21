package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

abstract class StreamReader {
   private static final int STATE_END_OF_INPUT = 3;
   private static final int STATE_READ_HEADERS = 0;
   private static final int STATE_READ_PAYLOAD = 2;
   private static final int STATE_SKIP_HEADERS = 1;
   private long currentGranule;
   private ExtractorOutput extractorOutput;
   private boolean formatSet;
   private long lengthOfReadPacket;
   private final OggPacket oggPacket = new OggPacket();
   private OggSeeker oggSeeker;
   private long payloadStartPosition;
   private int sampleRate;
   private boolean seekMapSet;
   private StreamReader.SetupData setupData = new StreamReader.SetupData();
   private int state;
   private long targetGranule;
   private TrackOutput trackOutput;

   public StreamReader() {
   }

   @EnsuresNonNull({"trackOutput", "extractorOutput"})
   private void assertInitialized() {
      Assertions.checkStateNotNull(this.trackOutput);
      Util.castNonNull(this.extractorOutput);
   }

   @EnsuresNonNullIf(
      expression = {"setupData.format"},
      result = true
   )
   private boolean readHeaders(ExtractorInput var1) throws IOException {
      while (this.oggPacket.populate(var1)) {
         this.lengthOfReadPacket = var1.getPosition() - this.payloadStartPosition;
         if (!this.readHeaders(this.oggPacket.getPayload(), this.payloadStartPosition, this.setupData)) {
            return true;
         }

         this.payloadStartPosition = var1.getPosition();
      }

      this.state = 3;
      return false;
   }

   @RequiresNonNull({"trackOutput"})
   private int readHeadersAndUpdateState(ExtractorInput var1) throws IOException {
      if (!this.readHeaders(var1)) {
         return -1;
      } else {
         this.sampleRate = this.setupData.format.sampleRate;
         if (!this.formatSet) {
            this.trackOutput.format(this.setupData.format);
            this.formatSet = true;
         }

         if (this.setupData.oggSeeker != null) {
            this.oggSeeker = this.setupData.oggSeeker;
         } else if (var1.getLength() == -1L) {
            this.oggSeeker = new StreamReader.UnseekableOggSeeker();
         } else {
            OggPageHeader var3 = this.oggPacket.getPageHeader();
            boolean var2;
            if ((var3.type & 4) != 0) {
               var2 = true;
            } else {
               var2 = false;
            }

            this.oggSeeker = new DefaultOggSeeker(
               this, this.payloadStartPosition, var1.getLength(), (long)(var3.headerSize + var3.bodySize), var3.granulePosition, var2
            );
         }

         this.state = 2;
         this.oggPacket.trimPayload();
         return 0;
      }
   }

   @RequiresNonNull({"trackOutput", "oggSeeker", "extractorOutput"})
   private int readPayload(ExtractorInput var1, PositionHolder var2) throws IOException {
      long var3 = this.oggSeeker.read(var1);
      if (var3 >= 0L) {
         var2.position = var3;
         return 1;
      } else {
         if (var3 < -1L) {
            this.onSeekEnd(-(var3 + 2L));
         }

         if (!this.seekMapSet) {
            SeekMap var8 = (SeekMap)Assertions.checkStateNotNull(this.oggSeeker.createSeekMap());
            this.extractorOutput.seekMap(var8);
            this.seekMapSet = true;
         }

         if (this.lengthOfReadPacket <= 0L && !this.oggPacket.populate(var1)) {
            this.state = 3;
            return -1;
         } else {
            this.lengthOfReadPacket = 0L;
            ParsableByteArray var7 = this.oggPacket.getPayload();
            var3 = this.preparePayload(var7);
            if (var3 >= 0L) {
               long var5 = this.currentGranule;
               if (var5 + var3 >= this.targetGranule) {
                  var5 = this.convertGranuleToTime(var5);
                  this.trackOutput.sampleData(var7, var7.limit());
                  this.trackOutput.sampleMetadata(var5, 1, var7.limit(), 0, null);
                  this.targetGranule = -1L;
               }
            }

            this.currentGranule += var3;
            return 0;
         }
      }
   }

   protected long convertGranuleToTime(long var1) {
      return var1 * 1000000L / (long)this.sampleRate;
   }

   protected long convertTimeToGranule(long var1) {
      return (long)this.sampleRate * var1 / 1000000L;
   }

   void init(ExtractorOutput var1, TrackOutput var2) {
      this.extractorOutput = var1;
      this.trackOutput = var2;
      this.reset(true);
   }

   protected void onSeekEnd(long var1) {
      this.currentGranule = var1;
   }

   protected abstract long preparePayload(ParsableByteArray var1);

   final int read(ExtractorInput var1, PositionHolder var2) throws IOException {
      this.assertInitialized();
      int var3 = this.state;
      if (var3 != 0) {
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 == 3) {
                  return -1;
               } else {
                  throw new IllegalStateException();
               }
            } else {
               Util.castNonNull(this.oggSeeker);
               return this.readPayload(var1, var2);
            }
         } else {
            var1.skipFully((int)this.payloadStartPosition);
            this.state = 2;
            return 0;
         }
      } else {
         return this.readHeadersAndUpdateState(var1);
      }
   }

   @EnsuresNonNullIf(
      expression = {"#3.format"},
      result = false
   )
   protected abstract boolean readHeaders(ParsableByteArray var1, long var2, StreamReader.SetupData var4) throws IOException;

   protected void reset(boolean var1) {
      if (var1) {
         this.setupData = new StreamReader.SetupData();
         this.payloadStartPosition = 0L;
         this.state = 0;
      } else {
         this.state = 1;
      }

      this.targetGranule = -1L;
      this.currentGranule = 0L;
   }

   final void seek(long var1, long var3) {
      this.oggPacket.reset();
      if (var1 == 0L) {
         this.reset(this.seekMapSet ^ true);
      } else if (this.state != 0) {
         this.targetGranule = this.convertTimeToGranule(var3);
         ((OggSeeker)Util.castNonNull(this.oggSeeker)).startSeek(this.targetGranule);
         this.state = 2;
      }
   }

   static class SetupData {
      Format format;
      OggSeeker oggSeeker;
   }

   private static final class UnseekableOggSeeker implements OggSeeker {
      private UnseekableOggSeeker() {
      }

      @Override
      public SeekMap createSeekMap() {
         return new SeekMap.Unseekable(-9223372036854775807L);
      }

      @Override
      public long read(ExtractorInput var1) {
         return -1L;
      }

      @Override
      public void startSeek(long var1) {
      }
   }
}
