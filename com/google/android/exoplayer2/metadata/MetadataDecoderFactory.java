package com.google.android.exoplayer2.metadata;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.dvbsi.AppInfoTableDecoder;
import com.google.android.exoplayer2.metadata.emsg.EventMessageDecoder;
import com.google.android.exoplayer2.metadata.icy.IcyDecoder;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.metadata.scte35.SpliceInfoDecoder;

public interface MetadataDecoderFactory {
   MetadataDecoderFactory DEFAULT = new MetadataDecoderFactory() {
      @Override
      public MetadataDecoder createDecoder(Format var1) {
         String var3 = var1.sampleMimeType;
         if (var3 != null) {
            var3.hashCode();
            switch (var3) {
               case "application/vnd.dvb.ait":
                  return new AppInfoTableDecoder();
               case "application/x-icy":
                  return new IcyDecoder();
               case "application/id3":
                  return new Id3Decoder();
               case "application/x-emsg":
                  return new EventMessageDecoder();
               case "application/x-scte35":
                  return new SpliceInfoDecoder();
            }
         }

         String var4 = String.valueOf(var3);
         String var5;
         if (var4.length() != 0) {
            var5 = "Attempted to create decoder for unsupported MIME type: ".concat(var4);
         } else {
            var5 = new String("Attempted to create decoder for unsupported MIME type: ");
         }

         throw new IllegalArgumentException(var5);
      }

      @Override
      public boolean supportsFormat(Format var1) {
         String var3 = var1.sampleMimeType;
         boolean var2;
         if (!"application/id3".equals(var3)
            && !"application/x-emsg".equals(var3)
            && !"application/x-scte35".equals(var3)
            && !"application/x-icy".equals(var3)
            && !"application/vnd.dvb.ait".equals(var3)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }
   };

   MetadataDecoder createDecoder(Format var1);

   boolean supportsFormat(Format var1);
}
