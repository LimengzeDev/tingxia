package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.FlacFrameReader;
import com.google.android.exoplayer2.extractor.FlacMetadataReader;
import com.google.android.exoplayer2.extractor.FlacSeekTableSeekMap;
import com.google.android.exoplayer2.extractor.FlacStreamMetadata;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

final class FlacReader extends StreamReader {
   private static final byte AUDIO_PACKET_TYPE = -1;
   private static final int FRAME_HEADER_SAMPLE_NUMBER_OFFSET = 4;
   private FlacReader.FlacOggSeeker flacOggSeeker;
   private FlacStreamMetadata streamMetadata;

   private int getFlacFrameBlockSize(ParsableByteArray var1) {
      int var2 = (var1.getData()[2] & 255) >> 4;
      if (var2 == 6 || var2 == 7) {
         var1.skipBytes(4);
         var1.readUtf8EncodedLong();
      }

      var2 = FlacFrameReader.readFrameBlockSizeSamplesFromKey(var1, var2);
      var1.setPosition(0);
      return var2;
   }

   private static boolean isAudioPacket(byte[] var0) {
      boolean var1 = false;
      if (var0[0] == -1) {
         var1 = true;
      }

      return var1;
   }

   public static boolean verifyBitstreamType(ParsableByteArray var0) {
      boolean var1;
      if (var0.bytesLeft() >= 5 && var0.readUnsignedByte() == 127 && var0.readUnsignedInt() == 1179402563L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   protected long preparePayload(ParsableByteArray var1) {
      return !isAudioPacket(var1.getData()) ? -1L : (long)this.getFlacFrameBlockSize(var1);
   }

   @EnsuresNonNullIf(
      expression = {"#3.format"},
      result = false
   )
   @Override
   protected boolean readHeaders(ParsableByteArray var1, long var2, StreamReader.SetupData var4) {
      byte[] var5 = var1.getData();
      FlacStreamMetadata var6 = this.streamMetadata;
      if (var6 == null) {
         var6 = new FlacStreamMetadata(var5, 17);
         this.streamMetadata = var6;
         var4.format = var6.getFormat(Arrays.copyOfRange(var5, 9, var1.limit()), null);
         return true;
      } else if ((var5[0] & 127) == 3) {
         FlacStreamMetadata.SeekTable var8 = FlacMetadataReader.readSeekTableMetadataBlock(var1);
         FlacStreamMetadata var9 = var6.copyWithSeekTable(var8);
         this.streamMetadata = var9;
         this.flacOggSeeker = new FlacReader.FlacOggSeeker(var9, var8);
         return true;
      } else if (isAudioPacket(var5)) {
         FlacReader.FlacOggSeeker var7 = this.flacOggSeeker;
         if (var7 != null) {
            var7.setFirstFrameOffset(var2);
            var4.oggSeeker = this.flacOggSeeker;
         }

         Assertions.checkNotNull(var4.format);
         return false;
      } else {
         return true;
      }
   }

   @Override
   protected void reset(boolean var1) {
      super.reset(var1);
      if (var1) {
         this.streamMetadata = null;
         this.flacOggSeeker = null;
      }
   }

   private static final class FlacOggSeeker implements OggSeeker {
      private long firstFrameOffset;
      private long pendingSeekGranule;
      private FlacStreamMetadata.SeekTable seekTable;
      private FlacStreamMetadata streamMetadata;

      public FlacOggSeeker(FlacStreamMetadata var1, FlacStreamMetadata.SeekTable var2) {
         this.streamMetadata = var1;
         this.seekTable = var2;
         this.firstFrameOffset = -1L;
         this.pendingSeekGranule = -1L;
      }

      @Override
      public SeekMap createSeekMap() {
         boolean var1;
         if (this.firstFrameOffset != -1L) {
            var1 = true;
         } else {
            var1 = false;
         }

         Assertions.checkState(var1);
         return new FlacSeekTableSeekMap(this.streamMetadata, this.firstFrameOffset);
      }

      @Override
      public long read(ExtractorInput var1) {
         long var2 = this.pendingSeekGranule;
         if (var2 >= 0L) {
            var2 = -(var2 + 2L);
            this.pendingSeekGranule = -1L;
            return var2;
         } else {
            return -1L;
         }
      }

      public void setFirstFrameOffset(long var1) {
         this.firstFrameOffset = var1;
      }

      @Override
      public void startSeek(long var1) {
         long[] var3 = this.seekTable.pointSampleNumbers;
         this.pendingSeekGranule = var3[Util.binarySearchFloor(var3, var1, true, true)];
      }
   }
}
