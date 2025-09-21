package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.text.cea.Cea608Decoder;
import com.google.android.exoplayer2.text.cea.Cea708Decoder;
import com.google.android.exoplayer2.text.dvb.DvbDecoder;
import com.google.android.exoplayer2.text.pgs.PgsDecoder;
import com.google.android.exoplayer2.text.ssa.SsaDecoder;
import com.google.android.exoplayer2.text.subrip.SubripDecoder;
import com.google.android.exoplayer2.text.ttml.TtmlDecoder;
import com.google.android.exoplayer2.text.tx3g.Tx3gDecoder;
import com.google.android.exoplayer2.text.webvtt.Mp4WebvttDecoder;
import com.google.android.exoplayer2.text.webvtt.WebvttDecoder;

public interface SubtitleDecoderFactory {
   SubtitleDecoderFactory DEFAULT = new SubtitleDecoderFactory() {
      @Override
      public SubtitleDecoder createDecoder(Format var1) {
         String var3 = var1.sampleMimeType;
         if (var3 != null) {
            var3.hashCode();
            switch (var3) {
               case "application/dvbsubs":
                  return new DvbDecoder(var1.initializationData);
               case "application/pgs":
                  return new PgsDecoder();
               case "application/x-mp4-vtt":
                  return new Mp4WebvttDecoder();
               case "text/vtt":
                  return new WebvttDecoder();
               case "application/x-quicktime-tx3g":
                  return new Tx3gDecoder(var1.initializationData);
               case "text/x-ssa":
                  return new SsaDecoder(var1.initializationData);
               case "application/x-mp4-cea-608":
               case "application/cea-608":
                  return new Cea608Decoder(var3, var1.accessibilityChannel, 16000L);
               case "text/x-exoplayer-cues":
                  return new ExoplayerCuesDecoder();
               case "application/cea-708":
                  return new Cea708Decoder(var1.accessibilityChannel, var1.initializationData);
               case "application/x-subrip":
                  return new SubripDecoder();
               case "application/ttml+xml":
                  return new TtmlDecoder();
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
         if (!"text/vtt".equals(var3)
            && !"text/x-ssa".equals(var3)
            && !"application/ttml+xml".equals(var3)
            && !"application/x-mp4-vtt".equals(var3)
            && !"application/x-subrip".equals(var3)
            && !"application/x-quicktime-tx3g".equals(var3)
            && !"application/cea-608".equals(var3)
            && !"application/x-mp4-cea-608".equals(var3)
            && !"application/cea-708".equals(var3)
            && !"application/dvbsubs".equals(var3)
            && !"application/pgs".equals(var3)
            && !"text/x-exoplayer-cues".equals(var3)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }
   };

   SubtitleDecoder createDecoder(Format var1);

   boolean supportsFormat(Format var1);
}
