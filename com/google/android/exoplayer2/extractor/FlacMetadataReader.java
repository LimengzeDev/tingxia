package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public final class FlacMetadataReader {
   private static final int SEEK_POINT_SIZE = 18;
   private static final int STREAM_MARKER = 1716281667;
   private static final int SYNC_CODE = 16382;

   private FlacMetadataReader() {
   }

   public static boolean checkAndPeekStreamMarker(ExtractorInput var0) throws IOException {
      ParsableByteArray var2 = new ParsableByteArray(4);
      byte[] var3 = var2.getData();
      boolean var1 = false;
      var0.peekFully(var3, 0, 4);
      if (var2.readUnsignedInt() == 1716281667L) {
         var1 = true;
      }

      return var1;
   }

   public static int getFrameStartMarker(ExtractorInput var0) throws IOException {
      var0.resetPeekPosition();
      ParsableByteArray var2 = new ParsableByteArray(2);
      var0.peekFully(var2.getData(), 0, 2);
      int var1 = var2.readUnsignedShort();
      if (var1 >> 2 == 16382) {
         var0.resetPeekPosition();
         return var1;
      } else {
         var0.resetPeekPosition();
         throw ParserException.createForMalformedContainer("First frame does not start with sync code.", null);
      }
   }

   public static Metadata peekId3Metadata(ExtractorInput var0, boolean var1) throws IOException {
      Object var3 = null;
      Id3Decoder.FramePredicate var2;
      if (var1) {
         var2 = null;
      } else {
         var2 = Id3Decoder.NO_FRAMES_PREDICATE;
      }

      Metadata var5 = new Id3Peeker().peekId3Data(var0, var2);
      Metadata var4 = (Metadata)var3;
      if (var5 != null) {
         if (var5.length() == 0) {
            var4 = (Metadata)var3;
         } else {
            var4 = var5;
         }
      }

      return var4;
   }

   public static Metadata readId3Metadata(ExtractorInput var0, boolean var1) throws IOException {
      var0.resetPeekPosition();
      long var2 = var0.getPeekPosition();
      Metadata var4 = peekId3Metadata(var0, var1);
      var0.skipFully((int)(var0.getPeekPosition() - var2));
      return var4;
   }

   public static boolean readMetadataBlock(ExtractorInput var0, FlacMetadataReader.FlacStreamMetadataHolder var1) throws IOException {
      var0.resetPeekPosition();
      ParsableBitArray var5 = new ParsableBitArray(new byte[4]);
      var0.peekFully(var5.data, 0, 4);
      boolean var4 = var5.readBit();
      int var3 = var5.readBits(7);
      int var2 = var5.readBits(24) + 4;
      if (var3 == 0) {
         var1.flacStreamMetadata = readStreamInfoBlock(var0);
      } else {
         FlacStreamMetadata var7 = var1.flacStreamMetadata;
         if (var7 == null) {
            throw new IllegalArgumentException();
         }

         if (var3 == 3) {
            var1.flacStreamMetadata = var7.copyWithSeekTable(readSeekTableMetadataBlock(var0, var2));
         } else if (var3 == 4) {
            var1.flacStreamMetadata = var7.copyWithVorbisComments(readVorbisCommentMetadataBlock(var0, var2));
         } else if (var3 == 6) {
            ParsableByteArray var6 = new ParsableByteArray(var2);
            var0.readFully(var6.getData(), 0, var2);
            var6.skipBytes(4);
            var1.flacStreamMetadata = var7.copyWithPictureFrames(ImmutableList.of(PictureFrame.fromPictureBlock(var6)));
         } else {
            var0.skipFully(var2);
         }
      }

      return var4;
   }

   private static FlacStreamMetadata.SeekTable readSeekTableMetadataBlock(ExtractorInput var0, int var1) throws IOException {
      ParsableByteArray var2 = new ParsableByteArray(var1);
      var0.readFully(var2.getData(), 0, var1);
      return readSeekTableMetadataBlock(var2);
   }

   public static FlacStreamMetadata.SeekTable readSeekTableMetadataBlock(ParsableByteArray var0) {
      var0.skipBytes(1);
      int var1 = var0.readUnsignedInt24();
      long var7 = (long)var0.getPosition();
      long var3 = (long)var1;
      int var2 = var1 / 18;
      long[] var12 = new long[var2];
      long[] var11 = new long[var2];
      var1 = 0;

      long[] var9;
      long[] var10;
      while (true) {
         var9 = var12;
         var10 = var11;
         if (var1 >= var2) {
            break;
         }

         long var5 = var0.readLong();
         if (var5 == -1L) {
            var9 = Arrays.copyOf(var12, var1);
            var10 = Arrays.copyOf(var11, var1);
            break;
         }

         var12[var1] = var5;
         var11[var1] = var0.readLong();
         var0.skipBytes(2);
         var1++;
      }

      var0.skipBytes((int)(var7 + var3 - (long)var0.getPosition()));
      return new FlacStreamMetadata.SeekTable(var9, var10);
   }

   private static FlacStreamMetadata readStreamInfoBlock(ExtractorInput var0) throws IOException {
      byte[] var1 = new byte[38];
      var0.readFully(var1, 0, 38);
      return new FlacStreamMetadata(var1, 4);
   }

   public static void readStreamMarker(ExtractorInput var0) throws IOException {
      ParsableByteArray var1 = new ParsableByteArray(4);
      var0.readFully(var1.getData(), 0, 4);
      if (var1.readUnsignedInt() != 1716281667L) {
         throw ParserException.createForMalformedContainer("Failed to read FLAC stream marker.", null);
      }
   }

   private static List<String> readVorbisCommentMetadataBlock(ExtractorInput var0, int var1) throws IOException {
      ParsableByteArray var2 = new ParsableByteArray(var1);
      var0.readFully(var2.getData(), 0, var1);
      var2.skipBytes(4);
      return Arrays.asList(VorbisUtil.readVorbisCommentHeader(var2, false, false).comments);
   }

   public static final class FlacStreamMetadataHolder {
      public FlacStreamMetadata flacStreamMetadata;

      public FlacStreamMetadataHolder(FlacStreamMetadata var1) {
         this.flacStreamMetadata = var1;
      }
   }
}
