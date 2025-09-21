package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.base.Splitter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

final class SefReader {
   private static final Splitter ASTERISK_SPLITTER = Splitter.on('*');
   private static final Splitter COLON_SPLITTER = Splitter.on(':');
   private static final int LENGTH_OF_ONE_SDR = 12;
   private static final int SAMSUNG_TAIL_SIGNATURE = 1397048916;
   private static final int STATE_CHECKING_FOR_SEF = 1;
   private static final int STATE_READING_SDRS = 2;
   private static final int STATE_READING_SEF_DATA = 3;
   private static final int STATE_SHOULD_CHECK_FOR_SEF = 0;
   private static final String TAG = "SefReader";
   private static final int TAIL_FOOTER_LENGTH = 8;
   private static final int TAIL_HEADER_LENGTH = 12;
   private static final int TYPE_SLOW_MOTION_DATA = 2192;
   private static final int TYPE_SUPER_SLOW_DEFLICKERING_ON = 2820;
   private static final int TYPE_SUPER_SLOW_MOTION_BGM = 2817;
   private static final int TYPE_SUPER_SLOW_MOTION_DATA = 2816;
   private static final int TYPE_SUPER_SLOW_MOTION_EDIT_DATA = 2819;
   private final List<SefReader.DataReference> dataReferences = new ArrayList<>();
   private int readerState = 0;
   private int tailLength;

   public SefReader() {
   }

   private void checkForSefData(ExtractorInput var1, PositionHolder var2) throws IOException {
      ParsableByteArray var3 = new ParsableByteArray(8);
      var1.readFully(var3.getData(), 0, 8);
      this.tailLength = var3.readLittleEndianInt() + 8;
      if (var3.readInt() != 1397048916) {
         var2.position = 0L;
      } else {
         var2.position = var1.getPosition() - (long)(this.tailLength - 12);
         this.readerState = 2;
      }
   }

   private static int nameToDataType(String var0) throws ParserException {
      var0.hashCode();
      int var2 = var0.hashCode();
      byte var1 = -1;
      switch (var2) {
         case -1711564334:
            if (var0.equals("SlowMotion_Data")) {
               var1 = 0;
            }
            break;
         case -1332107749:
            if (var0.equals("Super_SlowMotion_Edit_Data")) {
               var1 = 1;
            }
            break;
         case -1251387154:
            if (var0.equals("Super_SlowMotion_Data")) {
               var1 = 2;
            }
            break;
         case -830665521:
            if (var0.equals("Super_SlowMotion_Deflickering_On")) {
               var1 = 3;
            }
            break;
         case 1760745220:
            if (var0.equals("Super_SlowMotion_BGM")) {
               var1 = 4;
            }
      }

      switch (var1) {
         case 0:
            return 2192;
         case 1:
            return 2819;
         case 2:
            return 2816;
         case 3:
            return 2820;
         case 4:
            return 2817;
         default:
            throw ParserException.createForMalformedContainer("Invalid SEF name", null);
      }
   }

   private void readSdrs(ExtractorInput var1, PositionHolder var2) throws IOException {
      long var11 = var1.getLength();
      int var4 = this.tailLength - 12 - 8;
      ParsableByteArray var13 = new ParsableByteArray(var4);
      var1.readFully(var13.getData(), 0, var4);

      for (int var3 = 0; var3 < var4 / 12; var3++) {
         var13.skipBytes(2);
         short var5 = var13.readLittleEndianShort();
         if (var5 != 2192 && var5 != 2816 && var5 != 2817 && var5 != 2819 && var5 != 2820) {
            var13.skipBytes(8);
         } else {
            long var9 = (long)this.tailLength;
            long var7 = (long)var13.readLittleEndianInt();
            int var6 = var13.readLittleEndianInt();
            this.dataReferences.add(new SefReader.DataReference(var5, var11 - var9 - var7, var6));
         }
      }

      if (this.dataReferences.isEmpty()) {
         var2.position = 0L;
      } else {
         this.readerState = 3;
         var2.position = this.dataReferences.get(0).startOffset;
      }
   }

   private void readSefData(ExtractorInput var1, List<Metadata.Entry> var2) throws IOException {
      long var7 = var1.getPosition();
      int var4 = (int)(var1.getLength() - var1.getPosition() - (long)this.tailLength);
      ParsableByteArray var9 = new ParsableByteArray(var4);
      byte[] var10 = var9.getData();
      int var3 = 0;
      var1.readFully(var10, 0, var4);

      for (; var3 < this.dataReferences.size(); var3++) {
         SefReader.DataReference var11 = this.dataReferences.get(var3);
         var9.setPosition((int)(var11.startOffset - var7));
         var9.skipBytes(4);
         int var5 = var9.readLittleEndianInt();
         int var6 = nameToDataType(var9.readString(var5));
         var4 = var11.size;
         if (var6 != 2192) {
            if (var6 != 2816 && var6 != 2817 && var6 != 2819 && var6 != 2820) {
               throw new IllegalStateException();
            }
         } else {
            var2.add(readSlowMotionData(var9, var4 - (var5 + 8)));
         }
      }
   }

   private static SlowMotionData readSlowMotionData(ParsableByteArray var0, int var1) throws ParserException {
      ArrayList var7 = new ArrayList();
      String var10 = var0.readString(var1);
      List var11 = ASTERISK_SPLITTER.splitToList(var10);

      for (int var12 = 0; var12 < var11.size(); var12++) {
         List var8 = COLON_SPLITTER.splitToList((CharSequence)var11.get(var12));
         if (var8.size() != 3) {
            throw ParserException.createForMalformedContainer(null, null);
         }

         try {
            long var5 = Long.parseLong((String)var8.get(0));
            long var3 = Long.parseLong((String)var8.get(1));
            int var2 = Integer.parseInt((String)var8.get(2));
            SlowMotionData.Segment var13 = new SlowMotionData.Segment(var5, var3, 1 << var2 - 1);
            var7.add(var13);
         } catch (NumberFormatException var9) {
            throw ParserException.createForMalformedContainer(null, var9);
         }
      }

      return new SlowMotionData(var7);
   }

   public int read(ExtractorInput var1, PositionHolder var2, List<Metadata.Entry> var3) throws IOException {
      int var4 = this.readerState;
      long var7 = 0L;
      if (var4 != 0) {
         if (var4 != 1) {
            if (var4 != 2) {
               if (var4 != 3) {
                  throw new IllegalStateException();
               }

               this.readSefData(var1, var3);
               var2.position = 0L;
            } else {
               this.readSdrs(var1, var2);
            }
         } else {
            this.checkForSefData(var1, var2);
         }
      } else {
         long var9 = var1.getLength();
         long var5 = var7;
         if (var9 != -1L) {
            if (var9 < 8L) {
               var5 = var7;
            } else {
               var5 = var9 - 8L;
            }
         }

         var2.position = var5;
         this.readerState = 1;
      }

      return 1;
   }

   public void reset() {
      this.dataReferences.clear();
      this.readerState = 0;
   }

   private static final class DataReference {
      public final int dataType;
      public final int size;
      public final long startOffset;

      public DataReference(int var1, long var2, int var4) {
         this.dataType = var1;
         this.startOffset = var2;
         this.size = var4;
      }
   }
}
