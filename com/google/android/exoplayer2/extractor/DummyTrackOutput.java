package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.EOFException;
import java.io.IOException;

public final class DummyTrackOutput implements TrackOutput {
   private final byte[] readBuffer = new byte[4096];

   @Override
   public void format(Format var1) {
   }

   @Override
   public int sampleData(DataReader var1, int var2, boolean var3, int var4) throws IOException {
      var2 = Math.min(this.readBuffer.length, var2);
      var2 = var1.read(this.readBuffer, 0, var2);
      if (var2 == -1) {
         if (var3) {
            return -1;
         } else {
            throw new EOFException();
         }
      } else {
         return var2;
      }
   }

   @Override
   public void sampleData(ParsableByteArray var1, int var2, int var3) {
      var1.skipBytes(var2);
   }

   @Override
   public void sampleMetadata(long var1, int var3, int var4, int var5, TrackOutput.CryptoData var6) {
   }
}
