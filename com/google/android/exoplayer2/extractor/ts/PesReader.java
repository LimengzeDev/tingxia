package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class PesReader implements TsPayloadReader {
   private static final int HEADER_SIZE = 9;
   private static final int MAX_HEADER_EXTENSION_SIZE = 10;
   private static final int PES_SCRATCH_SIZE = 10;
   private static final int STATE_FINDING_HEADER = 0;
   private static final int STATE_READING_BODY = 3;
   private static final int STATE_READING_HEADER = 1;
   private static final int STATE_READING_HEADER_EXTENSION = 2;
   private static final String TAG = "PesReader";
   private int bytesRead;
   private boolean dataAlignmentIndicator;
   private boolean dtsFlag;
   private int extendedHeaderLength;
   private int payloadSize;
   private final ParsableBitArray pesScratch;
   private boolean ptsFlag;
   private final ElementaryStreamReader reader;
   private boolean seenFirstDts;
   private int state;
   private long timeUs;
   private TimestampAdjuster timestampAdjuster;

   public PesReader(ElementaryStreamReader var1) {
      this.reader = var1;
      this.pesScratch = new ParsableBitArray(new byte[10]);
      this.state = 0;
   }

   private boolean continueRead(ParsableByteArray var1, byte[] var2, int var3) {
      int var4 = Math.min(var1.bytesLeft(), var3 - this.bytesRead);
      boolean var5 = true;
      if (var4 <= 0) {
         return true;
      } else {
         if (var2 == null) {
            var1.skipBytes(var4);
         } else {
            var1.readBytes(var2, this.bytesRead, var4);
         }

         var4 = this.bytesRead + var4;
         this.bytesRead = var4;
         if (var4 != var3) {
            var5 = false;
         }

         return var5;
      }
   }

   private boolean parseHeader() {
      this.pesScratch.setPosition(0);
      int var1 = this.pesScratch.readBits(24);
      if (var1 != 1) {
         StringBuilder var6 = new StringBuilder(41);
         var6.append("Unexpected start code prefix: ");
         var6.append(var1);
         Log.w("PesReader", var6.toString());
         this.payloadSize = -1;
         return false;
      } else {
         this.pesScratch.skipBits(8);
         int var2 = this.pesScratch.readBits(16);
         this.pesScratch.skipBits(5);
         this.dataAlignmentIndicator = this.pesScratch.readBit();
         this.pesScratch.skipBits(2);
         this.ptsFlag = this.pesScratch.readBit();
         this.dtsFlag = this.pesScratch.readBit();
         this.pesScratch.skipBits(6);
         var1 = this.pesScratch.readBits(8);
         this.extendedHeaderLength = var1;
         if (var2 == 0) {
            this.payloadSize = -1;
         } else {
            var1 = var2 + 6 - 9 - var1;
            this.payloadSize = var1;
            if (var1 < 0) {
               StringBuilder var3 = new StringBuilder(47);
               var3.append("Found negative packet payload size: ");
               var3.append(var1);
               Log.w("PesReader", var3.toString());
               this.payloadSize = -1;
            }
         }

         return true;
      }
   }

   @RequiresNonNull({"timestampAdjuster"})
   private void parseHeaderExtension() {
      this.pesScratch.setPosition(0);
      this.timeUs = -9223372036854775807L;
      if (this.ptsFlag) {
         this.pesScratch.skipBits(4);
         long var7 = (long)this.pesScratch.readBits(3);
         this.pesScratch.skipBits(1);
         long var1 = (long)(this.pesScratch.readBits(15) << 15);
         this.pesScratch.skipBits(1);
         long var9 = (long)this.pesScratch.readBits(15);
         this.pesScratch.skipBits(1);
         if (!this.seenFirstDts && this.dtsFlag) {
            this.pesScratch.skipBits(4);
            long var3 = (long)this.pesScratch.readBits(3);
            this.pesScratch.skipBits(1);
            long var11 = (long)(this.pesScratch.readBits(15) << 15);
            this.pesScratch.skipBits(1);
            long var5 = (long)this.pesScratch.readBits(15);
            this.pesScratch.skipBits(1);
            this.timestampAdjuster.adjustTsTimestamp(var3 << 30 | var11 | var5);
            this.seenFirstDts = true;
         }

         this.timeUs = this.timestampAdjuster.adjustTsTimestamp(var7 << 30 | var1 | var9);
      }
   }

   private void setState(int var1) {
      this.state = var1;
      this.bytesRead = 0;
   }

   @Override
   public final void consume(ParsableByteArray var1, int var2) throws ParserException {
      Assertions.checkStateNotNull(this.timestampAdjuster);
      int var3 = var2;
      if ((var2 & 1) != 0) {
         var3 = this.state;
         if (var3 != 0 && var3 != 1) {
            if (var3 != 2) {
               if (var3 != 3) {
                  throw new IllegalStateException();
               }

               var3 = this.payloadSize;
               if (var3 != -1) {
                  StringBuilder var7 = new StringBuilder(59);
                  var7.append("Unexpected start indicator: expected ");
                  var7.append(var3);
                  var7.append(" more bytes");
                  Log.w("PesReader", var7.toString());
               }

               this.reader.packetFinished();
            } else {
               Log.w("PesReader", "Unexpected start indicator reading extended header");
            }
         }

         this.setState(1);
         var3 = var2;
      }

      while (var1.bytesLeft() > 0) {
         int var6 = this.state;
         if (var6 != 0) {
            int var8 = 0;
            int var5 = 0;
            int var4 = 0;
            if (var6 != 1) {
               if (var6 != 2) {
                  if (var6 != 3) {
                     throw new IllegalStateException();
                  }

                  var5 = var1.bytesLeft();
                  var8 = this.payloadSize;
                  if (var8 != -1) {
                     var4 = var5 - var8;
                  }

                  var8 = var5;
                  if (var4 > 0) {
                     var8 = var5 - var4;
                     var1.setLimit(var1.getPosition() + var8);
                  }

                  this.reader.consume(var1);
                  var4 = this.payloadSize;
                  if (var4 != -1) {
                     var8 = var4 - var8;
                     this.payloadSize = var8;
                     if (var8 == 0) {
                        this.reader.packetFinished();
                        this.setState(1);
                     }
                  }
               } else {
                  var4 = Math.min(10, this.extendedHeaderLength);
                  if (this.continueRead(var1, this.pesScratch.data, var4) && this.continueRead(var1, null, this.extendedHeaderLength)) {
                     this.parseHeaderExtension();
                     if (this.dataAlignmentIndicator) {
                        var8 = 4;
                     }

                     var3 |= var8;
                     this.reader.packetStarted(this.timeUs, var3);
                     this.setState(3);
                  }
               }
            } else if (this.continueRead(var1, this.pesScratch.data, 9)) {
               byte var12 = (byte)var5;
               if (this.parseHeader()) {
                  var12 = 2;
               }

               this.setState(var12);
            }
         } else {
            var1.skipBytes(var1.bytesLeft());
         }
      }
   }

   @Override
   public void init(TimestampAdjuster var1, ExtractorOutput var2, TsPayloadReader.TrackIdGenerator var3) {
      this.timestampAdjuster = var1;
      this.reader.createTracks(var2, var3);
   }

   @Override
   public final void seek() {
      this.state = 0;
      this.bytesRead = 0;
      this.seenFirstDts = false;
      this.reader.seek();
   }
}
