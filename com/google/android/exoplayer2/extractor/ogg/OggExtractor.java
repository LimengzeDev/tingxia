package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

public class OggExtractor implements Extractor {
   public static final ExtractorsFactory FACTORY = OggExtractor$$ExternalSyntheticLambda0.INSTANCE;
   private static final int MAX_VERIFICATION_BYTES = 8;
   private ExtractorOutput output;
   private StreamReader streamReader;
   private boolean streamReaderInitialized;

   private static ParsableByteArray resetPosition(ParsableByteArray var0) {
      var0.setPosition(0);
      return var0;
   }

   @EnsuresNonNullIf(
      expression = {"streamReader"},
      result = true
   )
   private boolean sniffInternal(ExtractorInput var1) throws IOException {
      OggPageHeader var3 = new OggPageHeader();
      if (var3.populate(var1, true) && (var3.type & 2) == 2) {
         int var2 = Math.min(var3.bodySize, 8);
         ParsableByteArray var4 = new ParsableByteArray(var2);
         var1.peekFully(var4.getData(), 0, var2);
         if (FlacReader.verifyBitstreamType(resetPosition(var4))) {
            this.streamReader = new FlacReader();
            return true;
         }

         if (VorbisReader.verifyBitstreamType(resetPosition(var4))) {
            this.streamReader = new VorbisReader();
            return true;
         }

         if (OpusReader.verifyBitstreamType(resetPosition(var4))) {
            this.streamReader = new OpusReader();
            return true;
         }
      }

      return false;
   }

   @Override
   public void init(ExtractorOutput var1) {
      this.output = var1;
   }

   @Override
   public int read(ExtractorInput var1, PositionHolder var2) throws IOException {
      Assertions.checkStateNotNull(this.output);
      if (this.streamReader == null) {
         if (!this.sniffInternal(var1)) {
            throw ParserException.createForMalformedContainer("Failed to determine bitstream type", null);
         }

         var1.resetPeekPosition();
      }

      if (!this.streamReaderInitialized) {
         TrackOutput var3 = this.output.track(0, 1);
         this.output.endTracks();
         this.streamReader.init(this.output, var3);
         this.streamReaderInitialized = true;
      }

      return this.streamReader.read(var1, var2);
   }

   @Override
   public void release() {
   }

   @Override
   public void seek(long var1, long var3) {
      StreamReader var5 = this.streamReader;
      if (var5 != null) {
         var5.seek(var1, var3);
      }
   }

   @Override
   public boolean sniff(ExtractorInput var1) throws IOException {
      try {
         return this.sniffInternal(var1);
      } catch (ParserException var3) {
         return false;
      }
   }
}
