package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.EOFException;
import java.io.IOException;

public final class Id3Peeker {
   private final ParsableByteArray scratch = new ParsableByteArray(10);

   public Metadata peekId3Data(ExtractorInput var1, Id3Decoder.FramePredicate var2) throws IOException {
      Metadata var6 = null;
      int var3 = 0;

      while (true) {
         try {
            var1.peekFully(this.scratch.getData(), 0, 10);
         } catch (EOFException var7) {
            break;
         }

         this.scratch.setPosition(0);
         if (this.scratch.readUnsignedInt24() != 4801587) {
            break;
         }

         this.scratch.skipBytes(3);
         int var4 = this.scratch.readSynchSafeInt();
         int var5 = var4 + 10;
         if (var6 == null) {
            byte[] var8 = new byte[var5];
            System.arraycopy(this.scratch.getData(), 0, var8, 0, 10);
            var1.peekFully(var8, 10, var4);
            var6 = new Id3Decoder(var2).decode(var8, var5);
         } else {
            var1.advancePeekPosition(var4);
         }

         var3 += var5;
      }

      var1.resetPeekPosition();
      var1.advancePeekPosition(var3);
      return var6;
   }
}
