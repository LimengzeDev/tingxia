package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

final class OggPageHeader {
   private static final int CAPTURE_PATTERN = 1332176723;
   private static final int CAPTURE_PATTERN_SIZE = 4;
   public static final int EMPTY_PAGE_HEADER_SIZE = 27;
   public static final int MAX_PAGE_PAYLOAD = 65025;
   public static final int MAX_PAGE_SIZE = 65307;
   public static final int MAX_SEGMENT_COUNT = 255;
   public int bodySize;
   public long granulePosition;
   public int headerSize;
   public final int[] laces = new int[255];
   public long pageChecksum;
   public int pageSegmentCount;
   public long pageSequenceNumber;
   public int revision;
   private final ParsableByteArray scratch = new ParsableByteArray(255);
   public long streamSerialNumber;
   public int type;

   public boolean populate(ExtractorInput var1, boolean var2) throws IOException {
      this.reset();
      this.scratch.reset(27);
      byte[] var5 = this.scratch.getData();
      int var3 = 0;
      if (ExtractorUtil.peekFullyQuietly(var1, var5, 0, 27, var2) && this.scratch.readUnsignedInt() == 1332176723L) {
         int var4 = this.scratch.readUnsignedByte();
         this.revision = var4;
         if (var4 == 0) {
            this.type = this.scratch.readUnsignedByte();
            this.granulePosition = this.scratch.readLittleEndianLong();
            this.streamSerialNumber = this.scratch.readLittleEndianUnsignedInt();
            this.pageSequenceNumber = this.scratch.readLittleEndianUnsignedInt();
            this.pageChecksum = this.scratch.readLittleEndianUnsignedInt();
            var4 = this.scratch.readUnsignedByte();
            this.pageSegmentCount = var4;
            this.headerSize = var4 + 27;
            this.scratch.reset(var4);
            if (!ExtractorUtil.peekFullyQuietly(var1, this.scratch.getData(), 0, this.pageSegmentCount, var2)) {
               return false;
            } else {
               while (var3 < this.pageSegmentCount) {
                  this.laces[var3] = this.scratch.readUnsignedByte();
                  this.bodySize = this.bodySize + this.laces[var3];
                  var3++;
               }

               return true;
            }
         } else if (var2) {
            return false;
         } else {
            throw ParserException.createForUnsupportedContainerFeature("unsupported bit stream revision");
         }
      } else {
         return false;
      }
   }

   public void reset() {
      this.revision = 0;
      this.type = 0;
      this.granulePosition = 0L;
      this.streamSerialNumber = 0L;
      this.pageSequenceNumber = 0L;
      this.pageChecksum = 0L;
      this.pageSegmentCount = 0;
      this.headerSize = 0;
      this.bodySize = 0;
   }

   public boolean skipToNextPage(ExtractorInput var1) throws IOException {
      return this.skipToNextPage(var1, -1L);
   }

   public boolean skipToNextPage(ExtractorInput var1, long var2) throws IOException {
      boolean var5;
      if (var1.getPosition() == var1.getPeekPosition()) {
         var5 = true;
      } else {
         var5 = false;
      }

      Assertions.checkArgument(var5);
      this.scratch.reset(4);

      while (true) {
         long var6;
         int var4 = (var6 = var2 - -1L) == 0L ? 0 : (var6 < 0L ? -1 : 1);
         if (var4 && var1.getPosition() + 4L >= var2 || !ExtractorUtil.peekFullyQuietly(var1, this.scratch.getData(), 0, 4, true)) {
            while ((!var4 || var1.getPosition() < var2) && var1.skip(1) != -1) {
            }

            return false;
         }

         this.scratch.setPosition(0);
         if (this.scratch.readUnsignedInt() == 1332176723L) {
            var1.resetPeekPosition();
            return true;
         }

         var1.skipFully(1);
      }
   }
}
