package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;

final class DefaultOggSeeker implements OggSeeker {
   private static final int DEFAULT_OFFSET = 30000;
   private static final int MATCH_BYTE_RANGE = 100000;
   private static final int MATCH_RANGE = 72000;
   private static final int STATE_IDLE = 4;
   private static final int STATE_READ_LAST_PAGE = 1;
   private static final int STATE_SEEK = 2;
   private static final int STATE_SEEK_TO_END = 0;
   private static final int STATE_SKIP = 3;
   private long end;
   private long endGranule;
   private final OggPageHeader pageHeader;
   private final long payloadEndPosition;
   private final long payloadStartPosition;
   private long positionBeforeSeekToEnd;
   private long start;
   private long startGranule;
   private int state;
   private final StreamReader streamReader;
   private long targetGranule;
   private long totalGranules;

   public DefaultOggSeeker(StreamReader var1, long var2, long var4, long var6, long var8, boolean var10) {
      boolean var11;
      if (var2 >= 0L && var4 > var2) {
         var11 = true;
      } else {
         var11 = false;
      }

      Assertions.checkArgument(var11);
      this.streamReader = var1;
      this.payloadStartPosition = var2;
      this.payloadEndPosition = var4;
      if (var6 != var4 - var2 && !var10) {
         this.state = 0;
      } else {
         this.totalGranules = var8;
         this.state = 4;
      }

      this.pageHeader = new OggPageHeader();
   }

   private long getNextSeekPosition(ExtractorInput var1) throws IOException {
      if (this.start == this.end) {
         return -1L;
      } else {
         long var4 = var1.getPosition();
         if (!this.pageHeader.skipToNextPage(var1, this.end)) {
            long var18 = this.start;
            if (var18 != var4) {
               return var18;
            } else {
               throw new IOException("No ogg page can be found.");
            }
         } else {
            this.pageHeader.populate(var1, false);
            var1.resetPeekPosition();
            long var6 = this.targetGranule - this.pageHeader.granulePosition;
            int var3 = this.pageHeader.headerSize + this.pageHeader.bodySize;
            if (0L <= var6 && var6 < 72000L) {
               return -1L;
            } else {
               long var20;
               int var2 = (var20 = var6 - 0L) == 0L ? 0 : (var20 < 0L ? -1 : 1);
               if (var2 < 0) {
                  this.end = var4;
                  this.endGranule = this.pageHeader.granulePosition;
               } else {
                  this.start = var1.getPosition() + (long)var3;
                  this.startGranule = this.pageHeader.granulePosition;
               }

               long var8 = this.end;
               var4 = this.start;
               if (var8 - var4 < 100000L) {
                  this.end = var4;
                  return var4;
               } else {
                  var8 = (long)var3;
                  if (var2 <= 0) {
                     var4 = 2L;
                  } else {
                     var4 = 1L;
                  }

                  long var10 = var1.getPosition();
                  long var14 = this.end;
                  long var12 = this.start;
                  return Util.constrainValue(var10 - var8 * var4 + var6 * (var14 - var12) / (this.endGranule - this.startGranule), var12, var14 - 1L);
               }
            }
         }
      }
   }

   private void skipToPageOfTargetGranule(ExtractorInput var1) throws IOException {
      while (true) {
         this.pageHeader.skipToNextPage(var1);
         this.pageHeader.populate(var1, false);
         if (this.pageHeader.granulePosition > this.targetGranule) {
            var1.resetPeekPosition();
            return;
         }

         var1.skipFully(this.pageHeader.headerSize + this.pageHeader.bodySize);
         this.start = var1.getPosition();
         this.startGranule = this.pageHeader.granulePosition;
      }
   }

   public DefaultOggSeeker.OggSeekMap createSeekMap() {
      long var1 = this.totalGranules;
      DefaultOggSeeker.OggSeekMap var3 = null;
      if (var1 != 0L) {
         var3 = new DefaultOggSeeker.OggSeekMap(this);
      }

      return var3;
   }

   @Override
   public long read(ExtractorInput var1) throws IOException {
      int var2 = this.state;
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 != 3) {
                  if (var2 == 4) {
                     return -1L;
                  }

                  throw new IllegalStateException();
               }
            } else {
               long var3 = this.getNextSeekPosition(var1);
               if (var3 != -1L) {
                  return var3;
               }

               this.state = 3;
            }

            this.skipToPageOfTargetGranule(var1);
            this.state = 4;
            return -(this.startGranule + 2L);
         }
      } else {
         long var7 = var1.getPosition();
         this.positionBeforeSeekToEnd = var7;
         this.state = 1;
         long var5 = this.payloadEndPosition - 65307L;
         if (var5 > var7) {
            return var5;
         }
      }

      this.totalGranules = this.readGranuleOfLastPage(var1);
      this.state = 4;
      return this.positionBeforeSeekToEnd;
   }

   long readGranuleOfLastPage(ExtractorInput var1) throws IOException {
      this.pageHeader.reset();
      if (!this.pageHeader.skipToNextPage(var1)) {
         throw new EOFException();
      } else {
         this.pageHeader.populate(var1, false);
         var1.skipFully(this.pageHeader.headerSize + this.pageHeader.bodySize);
         long var2 = this.pageHeader.granulePosition;

         while (
            (this.pageHeader.type & 4) != 4
               && this.pageHeader.skipToNextPage(var1)
               && var1.getPosition() < this.payloadEndPosition
               && this.pageHeader.populate(var1, true)
               && ExtractorUtil.skipFullyQuietly(var1, this.pageHeader.headerSize + this.pageHeader.bodySize)
         ) {
            var2 = this.pageHeader.granulePosition;
         }

         return var2;
      }
   }

   @Override
   public void startSeek(long var1) {
      this.targetGranule = Util.constrainValue(var1, 0L, this.totalGranules - 1L);
      this.state = 2;
      this.start = this.payloadStartPosition;
      this.end = this.payloadEndPosition;
      this.startGranule = 0L;
      this.endGranule = this.totalGranules;
   }

   private final class OggSeekMap implements SeekMap {
      final DefaultOggSeeker this$0;

      private OggSeekMap(DefaultOggSeeker var1) {
         this.this$0 = var1;
      }

      @Override
      public long getDurationUs() {
         return this.this$0.streamReader.convertGranuleToTime(this.this$0.totalGranules);
      }

      @Override
      public SeekMap.SeekPoints getSeekPoints(long var1) {
         long var3 = this.this$0.streamReader.convertTimeToGranule(var1);
         return new SeekMap.SeekPoints(
            new SeekPoint(
               var1,
               Util.constrainValue(
                  this.this$0.payloadStartPosition
                     + var3 * (this.this$0.payloadEndPosition - this.this$0.payloadStartPosition) / this.this$0.totalGranules
                     - 30000L,
                  this.this$0.payloadStartPosition,
                  this.this$0.payloadEndPosition - 1L
               )
            )
         );
      }

      @Override
      public boolean isSeekable() {
         return true;
      }
   }
}
