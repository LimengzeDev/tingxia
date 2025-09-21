package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.CeaUtil;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.List;

public final class SeiReader {
   private final List<Format> closedCaptionFormats;
   private final TrackOutput[] outputs;

   public SeiReader(List<Format> var1) {
      this.closedCaptionFormats = var1;
      this.outputs = new TrackOutput[var1.size()];
   }

   public void consume(long var1, ParsableByteArray var3) {
      CeaUtil.consume(var1, var3, this.outputs);
   }

   public void createTracks(ExtractorOutput var1, TsPayloadReader.TrackIdGenerator var2) {
      for (int var3 = 0; var3 < this.outputs.length; var3++) {
         var2.generateNewId();
         TrackOutput var7 = var1.track(var2.getTrackId(), 3);
         Format var8 = this.closedCaptionFormats.get(var3);
         String var6 = var8.sampleMimeType;
         boolean var4;
         if (!"application/cea-608".equals(var6) && !"application/cea-708".equals(var6)) {
            var4 = false;
         } else {
            var4 = true;
         }

         String var5 = String.valueOf(var6);
         if (var5.length() != 0) {
            var5 = "Invalid closed caption mime type provided: ".concat(var5);
         } else {
            var5 = new String("Invalid closed caption mime type provided: ");
         }

         Assertions.checkArgument(var4, var5);
         if (var8.id != null) {
            var5 = var8.id;
         } else {
            var5 = var2.getFormatId();
         }

         var7.format(
            new Format.Builder()
               .setId(var5)
               .setSampleMimeType(var6)
               .setSelectionFlags(var8.selectionFlags)
               .setLanguage(var8.language)
               .setAccessibilityChannel(var8.accessibilityChannel)
               .setInitializationData(var8.initializationData)
               .build()
         );
         this.outputs[var3] = var7;
      }
   }
}
