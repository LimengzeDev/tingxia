package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.extractor.VorbisUtil;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

final class OpusReader extends StreamReader {
   private static final byte[] OPUS_COMMENT_HEADER_SIGNATURE = new byte[]{79, 112, 117, 115, 84, 97, 103, 115};
   private static final byte[] OPUS_ID_HEADER_SIGNATURE = new byte[]{79, 112, 117, 115, 72, 101, 97, 100};

   private long getPacketDurationUs(byte[] var1) {
      int var4 = var1[0] & 255;
      int var5 = var4 & 3;
      int var2 = 2;
      int var3;
      if (var5 != 0) {
         var3 = var2;
         if (var5 != 1) {
            var3 = var2;
            if (var5 != 2) {
               var3 = var1[1] & 63;
            }
         }
      } else {
         var3 = 1;
      }

      var2 = var4 >> 3;
      var4 = var2 & 3;
      if (var2 >= 16) {
         var2 = 2500 << var4;
      } else if (var2 >= 12) {
         var2 = 10000 << (var4 & 1);
      } else if (var4 == 3) {
         var2 = 60000;
      } else {
         var2 = 10000 << var4;
      }

      return (long)var3 * (long)var2;
   }

   private static boolean peekPacketStartsWith(ParsableByteArray var0, byte[] var1) {
      if (var0.bytesLeft() < var1.length) {
         return false;
      } else {
         int var2 = var0.getPosition();
         byte[] var3 = new byte[var1.length];
         var0.readBytes(var3, 0, var1.length);
         var0.setPosition(var2);
         return Arrays.equals(var3, var1);
      }
   }

   public static boolean verifyBitstreamType(ParsableByteArray var0) {
      return peekPacketStartsWith(var0, OPUS_ID_HEADER_SIGNATURE);
   }

   @Override
   protected long preparePayload(ParsableByteArray var1) {
      return this.convertTimeToGranule(this.getPacketDurationUs(var1.getData()));
   }

   @EnsuresNonNullIf(
      expression = {"#3.format"},
      result = false
   )
   @Override
   protected boolean readHeaders(ParsableByteArray var1, long var2, StreamReader.SetupData var4) throws ParserException {
      boolean var7 = peekPacketStartsWith(var1, OPUS_ID_HEADER_SIGNATURE);
      boolean var6 = false;
      if (var7) {
         byte[] var10 = Arrays.copyOf(var1.getData(), var1.limit());
         int var5 = OpusUtil.getChannelCount(var10);
         List var11 = OpusUtil.buildInitializationData(var10);
         if (var4.format == null) {
            var6 = true;
         }

         Assertions.checkState(var6);
         var4.format = new Format.Builder().setSampleMimeType("audio/opus").setChannelCount(var5).setSampleRate(48000).setInitializationData(var11).build();
         return true;
      } else {
         byte[] var8 = OPUS_COMMENT_HEADER_SIGNATURE;
         if (peekPacketStartsWith(var1, var8)) {
            Assertions.checkStateNotNull(var4.format);
            var1.skipBytes(var8.length);
            Metadata var9 = VorbisUtil.parseVorbisComments(ImmutableList.copyOf(VorbisUtil.readVorbisCommentHeader(var1, false, false).comments));
            if (var9 == null) {
               return true;
            } else {
               var4.format = var4.format.buildUpon().setMetadata(var9.copyWithAppendedEntriesFrom(var4.format.metadata)).build();
               return true;
            }
         } else {
            Assertions.checkStateNotNull(var4.format);
            return false;
         }
      }
   }
}
