package com.google.android.exoplayer2.metadata.scte35;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.SimpleMetadataDecoder;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.nio.ByteBuffer;

public final class SpliceInfoDecoder extends SimpleMetadataDecoder {
   private static final int TYPE_PRIVATE_COMMAND = 255;
   private static final int TYPE_SPLICE_INSERT = 5;
   private static final int TYPE_SPLICE_NULL = 0;
   private static final int TYPE_SPLICE_SCHEDULE = 4;
   private static final int TYPE_TIME_SIGNAL = 6;
   private final ParsableByteArray sectionData = new ParsableByteArray();
   private final ParsableBitArray sectionHeader = new ParsableBitArray();
   private TimestampAdjuster timestampAdjuster;

   @Override
   protected Metadata decode(MetadataInputBuffer var1, ByteBuffer var2) {
      if (this.timestampAdjuster == null || var1.subsampleOffsetUs != this.timestampAdjuster.getTimestampOffsetUs()) {
         TimestampAdjuster var7 = new TimestampAdjuster(var1.timeUs);
         this.timestampAdjuster = var7;
         var7.adjustSampleTimestamp(var1.timeUs - var1.subsampleOffsetUs);
      }

      byte[] var8 = var2.array();
      int var3 = var2.limit();
      this.sectionData.reset(var8, var3);
      this.sectionHeader.reset(var8, var3);
      this.sectionHeader.skipBits(39);
      long var5 = (long)this.sectionHeader.readBits(1) << 32 | (long)this.sectionHeader.readBits(32);
      this.sectionHeader.skipBits(20);
      var3 = this.sectionHeader.readBits(12);
      int var4 = this.sectionHeader.readBits(8);
      Metadata var9 = null;
      this.sectionData.skipBytes(14);
      if (var4 != 0) {
         if (var4 != 255) {
            if (var4 != 4) {
               if (var4 != 5) {
                  if (var4 == 6) {
                     var9 = TimeSignalCommand.parseFromSection(this.sectionData, var5, this.timestampAdjuster);
                  }
               } else {
                  var9 = SpliceInsertCommand.parseFromSection(this.sectionData, var5, this.timestampAdjuster);
               }
            } else {
               var9 = SpliceScheduleCommand.parseFromSection(this.sectionData);
            }
         } else {
            var9 = PrivateCommand.parseFromSection(this.sectionData, var3, var5);
         }
      } else {
         var9 = new SpliceNullCommand();
      }

      if (var9 == null) {
         var9 = new Metadata();
      } else {
         var9 = new Metadata(var9);
      }

      return var9;
   }
}
