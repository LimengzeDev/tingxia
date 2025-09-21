package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;

public final class SectionReader implements TsPayloadReader {
   private static final int DEFAULT_SECTION_BUFFER_LENGTH = 32;
   private static final int MAX_SECTION_LENGTH = 4098;
   private static final int SECTION_HEADER_LENGTH = 3;
   private int bytesRead;
   private final SectionPayloadReader reader;
   private final ParsableByteArray sectionData;
   private boolean sectionSyntaxIndicator;
   private int totalSectionLength;
   private boolean waitingForPayloadStart;

   public SectionReader(SectionPayloadReader var1) {
      this.reader = var1;
      this.sectionData = new ParsableByteArray(32);
   }

   @Override
   public void consume(ParsableByteArray var1, int var2) {
      boolean var5;
      if ((var2 & 1) != 0) {
         var5 = 1;
      } else {
         var5 = 0;
      }

      int var15;
      if (var5) {
         var15 = var1.readUnsignedByte();
         var15 = var1.getPosition() + var15;
      } else {
         var15 = -1;
      }

      if (this.waitingForPayloadStart) {
         if (!var5) {
            return;
         }

         this.waitingForPayloadStart = false;
         var1.setPosition(var15);
         this.bytesRead = 0;
      }

      while (var1.bytesLeft() > 0) {
         var5 = this.bytesRead;
         if (var5 < 3) {
            if (var5 == 0) {
               var5 = var1.readUnsignedByte();
               var1.setPosition(var1.getPosition() - 1);
               if (var5 == 255) {
                  this.waitingForPayloadStart = true;
                  return;
               }
            }

            var5 = Math.min(var1.bytesLeft(), 3 - this.bytesRead);
            var1.readBytes(this.sectionData.getData(), this.bytesRead, var5);
            var5 = this.bytesRead + var5;
            this.bytesRead = var5;
            if (var5 == 3) {
               this.sectionData.setPosition(0);
               this.sectionData.setLimit(3);
               this.sectionData.skipBytes(1);
               var15 = this.sectionData.readUnsignedByte();
               var5 = this.sectionData.readUnsignedByte();
               boolean var4;
               if ((var15 & 128) != 0) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               this.sectionSyntaxIndicator = var4;
               this.totalSectionLength = ((var15 & 15) << 8 | var5) + 3;
               var15 = this.sectionData.capacity();
               var5 = this.totalSectionLength;
               if (var15 < var5) {
                  var5 = Math.min(4098, Math.max(var5, this.sectionData.capacity() * 2));
                  this.sectionData.ensureCapacity(var5);
               }
            }
         } else {
            var5 = Math.min(var1.bytesLeft(), this.totalSectionLength - this.bytesRead);
            var1.readBytes(this.sectionData.getData(), this.bytesRead, var5);
            var15 = this.bytesRead + var5;
            this.bytesRead = var15;
            var5 = this.totalSectionLength;
            if (var15 == var5) {
               if (this.sectionSyntaxIndicator) {
                  if (Util.crc32(this.sectionData.getData(), 0, this.totalSectionLength, -1) != 0) {
                     this.waitingForPayloadStart = true;
                     return;
                  }

                  this.sectionData.setLimit(this.totalSectionLength - 4);
               } else {
                  this.sectionData.setLimit(var5);
               }

               this.sectionData.setPosition(0);
               this.reader.consume(this.sectionData);
               this.bytesRead = 0;
            }
         }
      }
   }

   @Override
   public void init(TimestampAdjuster var1, ExtractorOutput var2, TsPayloadReader.TrackIdGenerator var3) {
      this.reader.init(var1, var2, var3);
      this.waitingForPayloadStart = true;
   }

   @Override
   public void seek() {
      this.waitingForPayloadStart = true;
   }
}
