package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Collections;
import java.util.List;

public final class DvbSubtitleReader implements ElementaryStreamReader {
   private int bytesToCheck;
   private final TrackOutput[] outputs;
   private int sampleBytesWritten;
   private long sampleTimeUs;
   private final List<TsPayloadReader.DvbSubtitleInfo> subtitleInfos;
   private boolean writingSample;

   public DvbSubtitleReader(List<TsPayloadReader.DvbSubtitleInfo> var1) {
      this.subtitleInfos = var1;
      this.outputs = new TrackOutput[var1.size()];
      this.sampleTimeUs = -9223372036854775807L;
   }

   private boolean checkNextByte(ParsableByteArray var1, int var2) {
      if (var1.bytesLeft() == 0) {
         return false;
      } else {
         if (var1.readUnsignedByte() != var2) {
            this.writingSample = false;
         }

         this.bytesToCheck--;
         return this.writingSample;
      }
   }

   @Override
   public void consume(ParsableByteArray var1) {
      if (this.writingSample) {
         if (this.bytesToCheck == 2 && !this.checkNextByte(var1, 32)) {
            return;
         }

         int var3 = this.bytesToCheck;
         int var2 = 0;
         if (var3 == 1 && !this.checkNextByte(var1, 0)) {
            return;
         }

         int var4 = var1.getPosition();
         var3 = var1.bytesLeft();
         TrackOutput[] var7 = this.outputs;

         for (int var5 = var7.length; var2 < var5; var2++) {
            TrackOutput var6 = var7[var2];
            var1.setPosition(var4);
            var6.sampleData(var1, var3);
         }

         this.sampleBytesWritten += var3;
      }
   }

   @Override
   public void createTracks(ExtractorOutput var1, TsPayloadReader.TrackIdGenerator var2) {
      for (int var3 = 0; var3 < this.outputs.length; var3++) {
         TsPayloadReader.DvbSubtitleInfo var5 = this.subtitleInfos.get(var3);
         var2.generateNewId();
         TrackOutput var4 = var1.track(var2.getTrackId(), 3);
         var4.format(
            new Format.Builder()
               .setId(var2.getFormatId())
               .setSampleMimeType("application/dvbsubs")
               .setInitializationData(Collections.singletonList(var5.initializationData))
               .setLanguage(var5.language)
               .build()
         );
         this.outputs[var3] = var4;
      }
   }

   @Override
   public void packetFinished() {
      if (this.writingSample) {
         if (this.sampleTimeUs != -9223372036854775807L) {
            TrackOutput[] var3 = this.outputs;
            int var2 = var3.length;

            for (int var1 = 0; var1 < var2; var1++) {
               var3[var1].sampleMetadata(this.sampleTimeUs, 1, this.sampleBytesWritten, 0, null);
            }
         }

         this.writingSample = false;
      }
   }

   @Override
   public void packetStarted(long var1, int var3) {
      if ((var3 & 4) != 0) {
         this.writingSample = true;
         if (var1 != -9223372036854775807L) {
            this.sampleTimeUs = var1;
         }

         this.sampleBytesWritten = 0;
         this.bytesToCheck = 2;
      }
   }

   @Override
   public void seek() {
      this.writingSample = false;
      this.sampleTimeUs = -9223372036854775807L;
   }
}
