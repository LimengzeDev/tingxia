package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.video.AvcConfig;

final class VideoTagPayloadReader extends TagPayloadReader {
   private static final int AVC_PACKET_TYPE_AVC_NALU = 1;
   private static final int AVC_PACKET_TYPE_SEQUENCE_HEADER = 0;
   private static final int VIDEO_CODEC_AVC = 7;
   private static final int VIDEO_FRAME_KEYFRAME = 1;
   private static final int VIDEO_FRAME_VIDEO_INFO = 5;
   private int frameType;
   private boolean hasOutputFormat;
   private boolean hasOutputKeyframe;
   private final ParsableByteArray nalLength;
   private final ParsableByteArray nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
   private int nalUnitLengthFieldLength;

   public VideoTagPayloadReader(TrackOutput var1) {
      super(var1);
      this.nalLength = new ParsableByteArray(4);
   }

   @Override
   protected boolean parseHeader(ParsableByteArray var1) throws TagPayloadReader.UnsupportedFormatException {
      int var3 = var1.readUnsignedByte();
      int var2 = var3 >> 4 & 15;
      var3 &= 15;
      if (var3 == 7) {
         this.frameType = var2;
         boolean var4;
         if (var2 != 5) {
            var4 = true;
         } else {
            var4 = false;
         }

         return var4;
      } else {
         StringBuilder var5 = new StringBuilder(39);
         var5.append("Video format not supported: ");
         var5.append(var3);
         throw new TagPayloadReader.UnsupportedFormatException(var5.toString());
      }
   }

   @Override
   protected boolean parsePayload(ParsableByteArray var1, long var2) throws ParserException {
      int var4 = var1.readUnsignedByte();
      long var8 = (long)var1.readInt24();
      if (var4 == 0 && !this.hasOutputFormat) {
         ParsableByteArray var14 = new ParsableByteArray(new byte[var1.bytesLeft()]);
         var1.readBytes(var14.getData(), 0, var1.bytesLeft());
         AvcConfig var11 = AvcConfig.parse(var14);
         this.nalUnitLengthFieldLength = var11.nalUnitLengthFieldLength;
         Format var12 = new Format.Builder()
            .setSampleMimeType("video/avc")
            .setCodecs(var11.codecs)
            .setWidth(var11.width)
            .setHeight(var11.height)
            .setPixelWidthHeightRatio(var11.pixelWidthHeightRatio)
            .setInitializationData(var11.initializationData)
            .build();
         this.output.format(var12);
         this.hasOutputFormat = true;
         return false;
      } else if (var4 == 1 && this.hasOutputFormat) {
         byte var13;
         if (this.frameType == 1) {
            var13 = 1;
         } else {
            var13 = 0;
         }

         if (!this.hasOutputKeyframe && var13 == 0) {
            return false;
         } else {
            byte[] var10 = this.nalLength.getData();
            var10[0] = 0;
            var10[1] = 0;
            var10[2] = 0;
            int var6 = this.nalUnitLengthFieldLength;
            int var5 = 0;

            while (var1.bytesLeft() > 0) {
               var1.readBytes(this.nalLength.getData(), 4 - var6, this.nalUnitLengthFieldLength);
               this.nalLength.setPosition(0);
               int var7 = this.nalLength.readUnsignedIntToInt();
               this.nalStartCode.setPosition(0);
               this.output.sampleData(this.nalStartCode, 4);
               this.output.sampleData(var1, var7);
               var5 = var5 + 4 + var7;
            }

            this.output.sampleMetadata(var2 + var8 * 1000L, var13, var5, 0, null);
            this.hasOutputKeyframe = true;
            return true;
         }
      } else {
         return false;
      }
   }

   @Override
   public void seek() {
      this.hasOutputKeyframe = false;
   }
}
