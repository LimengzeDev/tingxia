package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.VorbisUtil;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

final class VorbisReader extends StreamReader {
   private VorbisUtil.CommentHeader commentHeader;
   private int previousPacketBlockSize;
   private boolean seenFirstAudioPacket;
   private VorbisUtil.VorbisIdHeader vorbisIdHeader;
   private VorbisReader.VorbisSetup vorbisSetup;

   static void appendNumberOfSamples(ParsableByteArray var0, long var1) {
      if (var0.capacity() < var0.limit() + 4) {
         var0.reset(Arrays.copyOf(var0.getData(), var0.limit() + 4));
      } else {
         var0.setLimit(var0.limit() + 4);
      }

      byte[] var3 = var0.getData();
      var3[var0.limit() - 4] = (byte)((int)(var1 & 255L));
      var3[var0.limit() - 3] = (byte)((int)(var1 >>> 8 & 255L));
      var3[var0.limit() - 2] = (byte)((int)(var1 >>> 16 & 255L));
      var3[var0.limit() - 1] = (byte)((int)(var1 >>> 24 & 255L));
   }

   private static int decodeBlockSize(byte var0, VorbisReader.VorbisSetup var1) {
      int var2 = readBits(var0, var1.iLogModes, 1);
      if (!var1.modes[var2].blockFlag) {
         var2 = var1.idHeader.blockSize0;
      } else {
         var2 = var1.idHeader.blockSize1;
      }

      return var2;
   }

   static int readBits(byte var0, int var1, int var2) {
      return var0 >> var2 & 255 >>> 8 - var1;
   }

   public static boolean verifyBitstreamType(ParsableByteArray var0) {
      try {
         return VorbisUtil.verifyVorbisHeaderCapturePattern(1, var0, true);
      } catch (ParserException var2) {
         return false;
      }
   }

   @Override
   protected void onSeekEnd(long var1) {
      super.onSeekEnd(var1);
      int var3 = 0;
      boolean var4;
      if (var1 != 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.seenFirstAudioPacket = var4;
      VorbisUtil.VorbisIdHeader var5 = this.vorbisIdHeader;
      if (var5 != null) {
         var3 = var5.blockSize0;
      }

      this.previousPacketBlockSize = var3;
   }

   @Override
   protected long preparePayload(ParsableByteArray var1) {
      byte[] var6 = var1.getData();
      int var2 = 0;
      if ((var6[0] & 1) == 1) {
         return -1L;
      } else {
         int var3 = decodeBlockSize(var1.getData()[0], (VorbisReader.VorbisSetup)Assertions.checkStateNotNull(this.vorbisSetup));
         if (this.seenFirstAudioPacket) {
            var2 = (this.previousPacketBlockSize + var3) / 4;
         }

         long var4 = (long)var2;
         appendNumberOfSamples(var1, var4);
         this.seenFirstAudioPacket = true;
         this.previousPacketBlockSize = var3;
         return var4;
      }
   }

   @EnsuresNonNullIf(
      expression = {"#3.format"},
      result = false
   )
   @Override
   protected boolean readHeaders(ParsableByteArray var1, long var2, StreamReader.SetupData var4) throws IOException {
      if (this.vorbisSetup != null) {
         Assertions.checkNotNull(var4.format);
         return false;
      } else {
         VorbisReader.VorbisSetup var6 = this.readSetupHeaders(var1);
         this.vorbisSetup = var6;
         if (var6 == null) {
            return true;
         } else {
            VorbisUtil.VorbisIdHeader var7 = var6.idHeader;
            ArrayList var5 = new ArrayList();
            var5.add(var7.data);
            var5.add(var6.setupHeaderData);
            Metadata var8 = VorbisUtil.parseVorbisComments(ImmutableList.copyOf(var6.commentHeader.comments));
            var4.format = new Format.Builder()
               .setSampleMimeType("audio/vorbis")
               .setAverageBitrate(var7.bitrateNominal)
               .setPeakBitrate(var7.bitrateMaximum)
               .setChannelCount(var7.channels)
               .setSampleRate(var7.sampleRate)
               .setInitializationData(var5)
               .setMetadata(var8)
               .build();
            return true;
         }
      }
   }

   VorbisReader.VorbisSetup readSetupHeaders(ParsableByteArray var1) throws IOException {
      VorbisUtil.VorbisIdHeader var3 = this.vorbisIdHeader;
      if (var3 == null) {
         this.vorbisIdHeader = VorbisUtil.readVorbisIdentificationHeader(var1);
         return null;
      } else {
         VorbisUtil.CommentHeader var4 = this.commentHeader;
         if (var4 == null) {
            this.commentHeader = VorbisUtil.readVorbisCommentHeader(var1);
            return null;
         } else {
            byte[] var2 = new byte[var1.limit()];
            System.arraycopy(var1.getData(), 0, var2, 0, var1.limit());
            VorbisUtil.Mode[] var5 = VorbisUtil.readVorbisModes(var1, var3.channels);
            return new VorbisReader.VorbisSetup(var3, var4, var2, var5, VorbisUtil.iLog(var5.length - 1));
         }
      }
   }

   @Override
   protected void reset(boolean var1) {
      super.reset(var1);
      if (var1) {
         this.vorbisSetup = null;
         this.vorbisIdHeader = null;
         this.commentHeader = null;
      }

      this.previousPacketBlockSize = 0;
      this.seenFirstAudioPacket = false;
   }

   static final class VorbisSetup {
      public final VorbisUtil.CommentHeader commentHeader;
      public final int iLogModes;
      public final VorbisUtil.VorbisIdHeader idHeader;
      public final VorbisUtil.Mode[] modes;
      public final byte[] setupHeaderData;

      public VorbisSetup(VorbisUtil.VorbisIdHeader var1, VorbisUtil.CommentHeader var2, byte[] var3, VorbisUtil.Mode[] var4, int var5) {
         this.idHeader = var1;
         this.commentHeader = var2;
         this.setupHeaderData = var3;
         this.modes = var4;
         this.iLogModes = var5;
      }
   }
}
