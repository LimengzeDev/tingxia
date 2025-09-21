package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.ts.Ac3Extractor;
import com.google.android.exoplayer2.extractor.ts.Ac4Extractor;
import com.google.android.exoplayer2.extractor.ts.AdtsExtractor;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.io.IOException;

public final class BundledHlsMediaChunkExtractor implements HlsMediaChunkExtractor {
   private static final PositionHolder POSITION_HOLDER = new PositionHolder();
   final Extractor extractor;
   private final Format multivariantPlaylistFormat;
   private final TimestampAdjuster timestampAdjuster;

   public BundledHlsMediaChunkExtractor(Extractor var1, Format var2, TimestampAdjuster var3) {
      this.extractor = var1;
      this.multivariantPlaylistFormat = var2;
      this.timestampAdjuster = var3;
   }

   @Override
   public void init(ExtractorOutput var1) {
      this.extractor.init(var1);
   }

   @Override
   public boolean isPackedAudioExtractor() {
      Extractor var2 = this.extractor;
      boolean var1;
      if (!(var2 instanceof AdtsExtractor) && !(var2 instanceof Ac3Extractor) && !(var2 instanceof Ac4Extractor) && !(var2 instanceof Mp3Extractor)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public boolean isReusable() {
      Extractor var2 = this.extractor;
      boolean var1;
      if (!(var2 instanceof TsExtractor) && !(var2 instanceof FragmentedMp4Extractor)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public void onTruncatedSegmentParsed() {
      this.extractor.seek(0L, 0L);
   }

   @Override
   public boolean read(ExtractorInput var1) throws IOException {
      boolean var2;
      if (this.extractor.read(var1, POSITION_HOLDER) == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public HlsMediaChunkExtractor recreate() {
      Assertions.checkState(this.isReusable() ^ true);
      Extractor var1 = this.extractor;
      if (var1 instanceof WebvttExtractor) {
         var1 = new WebvttExtractor(this.multivariantPlaylistFormat.language, this.timestampAdjuster);
      } else if (var1 instanceof AdtsExtractor) {
         var1 = new AdtsExtractor();
      } else if (var1 instanceof Ac3Extractor) {
         var1 = new Ac3Extractor();
      } else if (var1 instanceof Ac4Extractor) {
         var1 = new Ac4Extractor();
      } else {
         if (!(var1 instanceof Mp3Extractor)) {
            String var3 = String.valueOf(this.extractor.getClass().getSimpleName());
            String var4;
            if (var3.length() != 0) {
               var4 = "Unexpected extractor type for recreation: ".concat(var3);
            } else {
               var4 = new String("Unexpected extractor type for recreation: ");
            }

            throw new IllegalStateException(var4);
         }

         var1 = new Mp3Extractor();
      }

      return new BundledHlsMediaChunkExtractor(var1, this.multivariantPlaylistFormat, this.timestampAdjuster);
   }
}
