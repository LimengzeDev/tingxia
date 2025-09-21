package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Collections;

final class AudioTagPayloadReader extends TagPayloadReader {
   private static final int AAC_PACKET_TYPE_AAC_RAW = 1;
   private static final int AAC_PACKET_TYPE_SEQUENCE_HEADER = 0;
   private static final int AUDIO_FORMAT_AAC = 10;
   private static final int AUDIO_FORMAT_ALAW = 7;
   private static final int AUDIO_FORMAT_MP3 = 2;
   private static final int AUDIO_FORMAT_ULAW = 8;
   private static final int[] AUDIO_SAMPLING_RATE_TABLE = new int[]{5512, 11025, 22050, 44100};
   private int audioFormat;
   private boolean hasOutputFormat;
   private boolean hasParsedAudioDataHeader;

   public AudioTagPayloadReader(TrackOutput var1) {
      super(var1);
   }

   @Override
   protected boolean parseHeader(ParsableByteArray var1) throws TagPayloadReader.UnsupportedFormatException {
      if (!this.hasParsedAudioDataHeader) {
         int var2 = var1.readUnsignedByte();
         int var3 = var2 >> 4 & 15;
         this.audioFormat = var3;
         if (var3 == 2) {
            var2 = AUDIO_SAMPLING_RATE_TABLE[var2 >> 2 & 3];
            Format var7 = new Format.Builder().setSampleMimeType("audio/mpeg").setChannelCount(1).setSampleRate(var2).build();
            this.output.format(var7);
            this.hasOutputFormat = true;
         } else if (var3 != 7 && var3 != 8) {
            if (var3 != 10) {
               var2 = this.audioFormat;
               StringBuilder var6 = new StringBuilder(39);
               var6.append("Audio format not supported: ");
               var6.append(var2);
               throw new TagPayloadReader.UnsupportedFormatException(var6.toString());
            }
         } else {
            String var4;
            if (var3 == 7) {
               var4 = "audio/g711-alaw";
            } else {
               var4 = "audio/g711-mlaw";
            }

            Format var5 = new Format.Builder().setSampleMimeType(var4).setChannelCount(1).setSampleRate(8000).build();
            this.output.format(var5);
            this.hasOutputFormat = true;
         }

         this.hasParsedAudioDataHeader = true;
      } else {
         var1.skipBytes(1);
      }

      return true;
   }

   @Override
   protected boolean parsePayload(ParsableByteArray var1, long var2) throws ParserException {
      if (this.audioFormat == 2) {
         int var10 = var1.bytesLeft();
         this.output.sampleData(var1, var10);
         this.output.sampleMetadata(var2, 1, var10, 0, null);
         return true;
      } else {
         int var4 = var1.readUnsignedByte();
         if (var4 == 0 && !this.hasOutputFormat) {
            var4 = var1.bytesLeft();
            byte[] var5 = new byte[var4];
            var1.readBytes(var5, 0, var4);
            AacUtil.Config var6 = AacUtil.parseAudioSpecificConfig(var5);
            Format var7 = new Format.Builder()
               .setSampleMimeType("audio/mp4a-latm")
               .setCodecs(var6.codecs)
               .setChannelCount(var6.channelCount)
               .setSampleRate(var6.sampleRateHz)
               .setInitializationData(Collections.singletonList(var5))
               .build();
            this.output.format(var7);
            this.hasOutputFormat = true;
            return false;
         } else if (this.audioFormat == 10 && var4 != 1) {
            return false;
         } else {
            var4 = var1.bytesLeft();
            this.output.sampleData(var1, var4);
            this.output.sampleMetadata(var2, 1, var4, 0, null);
            return true;
         }
      }
   }

   @Override
   public void seek() {
   }
}
