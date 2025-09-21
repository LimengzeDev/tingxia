package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.CeaUtil;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.List;

final class UserDataReader {
   private static final int USER_DATA_START_CODE = 434;
   private final List<Format> closedCaptionFormats;
   private final TrackOutput[] outputs;

   public UserDataReader(List<Format> var1) {
      this.closedCaptionFormats = var1;
      this.outputs = new TrackOutput[var1.size()];
   }

   public void consume(long var1, ParsableByteArray var3) {
      if (var3.bytesLeft() >= 9) {
         int var5 = var3.readInt();
         int var4 = var3.readInt();
         int var6 = var3.readUnsignedByte();
         if (var5 == 434 && var4 == 1195456820 && var6 == 3) {
            CeaUtil.consumeCcData(var1, var3, this.outputs);
         }
      }
   }

   public void createTracks(ExtractorOutput var1, TsPayloadReader.TrackIdGenerator var2) {
      for (int var3 = 0; var3 < this.outputs.length; var3++) {
         var2.generateNewId();
         TrackOutput var6 = var1.track(var2.getTrackId(), 3);
         Format var7 = this.closedCaptionFormats.get(var3);
         String var8 = var7.sampleMimeType;
         boolean var4;
         if (!"application/cea-608".equals(var8) && !"application/cea-708".equals(var8)) {
            var4 = false;
         } else {
            var4 = true;
         }

         String var5 = String.valueOf(var8);
         if (var5.length() != 0) {
            var5 = "Invalid closed caption mime type provided: ".concat(var5);
         } else {
            var5 = new String("Invalid closed caption mime type provided: ");
         }

         Assertions.checkArgument(var4, var5);
         var6.format(
            new Format.Builder()
               .setId(var2.getFormatId())
               .setSampleMimeType(var8)
               .setSelectionFlags(var7.selectionFlags)
               .setLanguage(var7.language)
               .setAccessibilityChannel(var7.accessibilityChannel)
               .setInitializationData(var7.initializationData)
               .build()
         );
         this.outputs[var3] = var6;
      }
   }
}
