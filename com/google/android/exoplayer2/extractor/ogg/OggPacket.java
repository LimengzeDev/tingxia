package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.Arrays;

final class OggPacket {
   private int currentSegmentIndex;
   private final ParsableByteArray packetArray;
   private final OggPageHeader pageHeader = new OggPageHeader();
   private boolean populated;
   private int segmentCount;

   OggPacket() {
      this.packetArray = new ParsableByteArray(new byte[65025], 0);
      this.currentSegmentIndex = -1;
   }

   private int calculatePacketSize(int var1) {
      int var2 = 0;
      this.segmentCount = 0;

      int var3;
      int var4;
      do {
         var3 = var2;
         if (this.segmentCount + var1 >= this.pageHeader.pageSegmentCount) {
            break;
         }

         int[] var5 = this.pageHeader.laces;
         int var6 = this.segmentCount++;
         var4 = var5[var6 + var1];
         var3 = var2 + var4;
         var2 = var3;
      } while (var4 == 255);

      return var3;
   }

   public OggPageHeader getPageHeader() {
      return this.pageHeader;
   }

   public ParsableByteArray getPayload() {
      return this.packetArray;
   }

   public boolean populate(ExtractorInput var1) throws IOException {
      boolean var4;
      if (var1 != null) {
         var4 = true;
      } else {
         var4 = false;
      }

      Assertions.checkState(var4);
      if (this.populated) {
         this.populated = false;
         this.packetArray.reset(0);
      }

      while (!this.populated) {
         if (this.currentSegmentIndex < 0) {
            if (!this.pageHeader.skipToNextPage(var1) || !this.pageHeader.populate(var1, true)) {
               return false;
            }

            int var3 = this.pageHeader.headerSize;
            int var2;
            if ((this.pageHeader.type & 1) == 1 && this.packetArray.limit() == 0) {
               var3 += this.calculatePacketSize(0);
               var2 = this.segmentCount + 0;
            } else {
               var2 = 0;
            }

            if (!ExtractorUtil.skipFullyQuietly(var1, var3)) {
               return false;
            }

            this.currentSegmentIndex = var2;
         }

         int var6 = this.calculatePacketSize(this.currentSegmentIndex);
         int var8 = this.currentSegmentIndex + this.segmentCount;
         if (var6 > 0) {
            ParsableByteArray var5 = this.packetArray;
            var5.ensureCapacity(var5.limit() + var6);
            if (!ExtractorUtil.readFullyQuietly(var1, this.packetArray.getData(), this.packetArray.limit(), var6)) {
               return false;
            }

            var5 = this.packetArray;
            var5.setLimit(var5.limit() + var6);
            if (this.pageHeader.laces[var8 - 1] != 255) {
               var4 = true;
            } else {
               var4 = false;
            }

            this.populated = var4;
         }

         var6 = var8;
         if (var8 == this.pageHeader.pageSegmentCount) {
            var6 = -1;
         }

         this.currentSegmentIndex = var6;
      }

      return true;
   }

   public void reset() {
      this.pageHeader.reset();
      this.packetArray.reset(0);
      this.currentSegmentIndex = -1;
      this.populated = false;
   }

   public void trimPayload() {
      if (this.packetArray.getData().length != 65025) {
         ParsableByteArray var1 = this.packetArray;
         var1.reset(Arrays.copyOf(var1.getData(), Math.max(65025, this.packetArray.limit())), this.packetArray.limit());
      }
   }
}
