package com.google.android.exoplayer2.extractor.wav;

import android.util.Pair;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

final class WavHeaderReader {
   private static final String TAG = "WavHeaderReader";

   private WavHeaderReader() {
   }

   public static boolean checkFileType(ExtractorInput var0) throws IOException {
      ParsableByteArray var2 = new ParsableByteArray(8);
      WavHeaderReader.ChunkHeader var3 = WavHeaderReader.ChunkHeader.peek(var0, var2);
      if (var3.id != 1380533830 && var3.id != 1380333108) {
         return false;
      } else {
         var0.peekFully(var2.getData(), 0, 4);
         var2.setPosition(0);
         int var1 = var2.readInt();
         if (var1 != 1463899717) {
            StringBuilder var4 = new StringBuilder(34);
            var4.append("Unsupported form type: ");
            var4.append(var1);
            Log.e("WavHeaderReader", var4.toString());
            return false;
         } else {
            return true;
         }
      }
   }

   public static WavFormat readFormat(ExtractorInput var0) throws IOException {
      ParsableByteArray var9 = new ParsableByteArray(16);
      WavHeaderReader.ChunkHeader var10 = skipToChunk(1718449184, var0, var9);
      boolean var8;
      if (var10.size >= 16L) {
         var8 = true;
      } else {
         var8 = false;
      }

      Assertions.checkState(var8);
      var0.peekFully(var9.getData(), 0, 16);
      var9.setPosition(0);
      int var1 = var9.readLittleEndianUnsignedShort();
      int var3 = var9.readLittleEndianUnsignedShort();
      int var6 = var9.readLittleEndianUnsignedIntToInt();
      int var7 = var9.readLittleEndianUnsignedIntToInt();
      int var4 = var9.readLittleEndianUnsignedShort();
      int var2 = var9.readLittleEndianUnsignedShort();
      int var5 = (int)var10.size - 16;
      byte[] var11;
      if (var5 > 0) {
         var11 = new byte[var5];
         var0.peekFully(var11, 0, var5);
      } else {
         var11 = Util.EMPTY_BYTE_ARRAY;
      }

      var0.skipFully((int)(var0.getPeekPosition() - var0.getPosition()));
      return new WavFormat(var1, var3, var6, var7, var4, var2, var11);
   }

   public static long readRf64SampleDataSize(ExtractorInput var0) throws IOException {
      ParsableByteArray var3 = new ParsableByteArray(8);
      WavHeaderReader.ChunkHeader var4 = WavHeaderReader.ChunkHeader.peek(var0, var3);
      if (var4.id != 1685272116) {
         var0.resetPeekPosition();
         return -1L;
      } else {
         var0.advancePeekPosition(8);
         var3.setPosition(0);
         var0.peekFully(var3.getData(), 0, 8);
         long var1 = var3.readLittleEndianLong();
         var0.skipFully((int)var4.size + 8);
         return var1;
      }
   }

   private static WavHeaderReader.ChunkHeader skipToChunk(int var0, ExtractorInput var1, ParsableByteArray var2) throws IOException {
      WavHeaderReader.ChunkHeader var6;
      for (var6 = WavHeaderReader.ChunkHeader.peek(var1, var2); var6.id != var0; var6 = WavHeaderReader.ChunkHeader.peek(var1, var2)) {
         int var3 = var6.id;
         StringBuilder var7 = new StringBuilder(39);
         var7.append("Ignoring unknown WAV chunk: ");
         var7.append(var3);
         Log.w("WavHeaderReader", var7.toString());
         long var4 = var6.size + 8L;
         if (var4 > 2147483647L) {
            var0 = var6.id;
            StringBuilder var9 = new StringBuilder(51);
            var9.append("Chunk is too large (~2GB+) to skip; id: ");
            var9.append(var0);
            throw ParserException.createForUnsupportedContainerFeature(var9.toString());
         }

         var1.skipFully((int)var4);
      }

      return var6;
   }

   public static Pair<Long, Long> skipToSampleData(ExtractorInput var0) throws IOException {
      var0.resetPeekPosition();
      WavHeaderReader.ChunkHeader var1 = skipToChunk(1684108385, var0, new ParsableByteArray(8));
      var0.skipFully(8);
      return Pair.create(var0.getPosition(), var1.size);
   }

   private static final class ChunkHeader {
      public static final int SIZE_IN_BYTES = 8;
      public final int id;
      public final long size;

      private ChunkHeader(int var1, long var2) {
         this.id = var1;
         this.size = var2;
      }

      public static WavHeaderReader.ChunkHeader peek(ExtractorInput var0, ParsableByteArray var1) throws IOException {
         var0.peekFully(var1.getData(), 0, 8);
         var1.setPosition(0);
         return new WavHeaderReader.ChunkHeader(var1.readInt(), var1.readLittleEndianUnsignedInt());
      }
   }
}
