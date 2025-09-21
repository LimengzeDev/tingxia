package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

// $VF: synthetic class
public final class TrackOutput$-CC {
   public static int $default$sampleData(TrackOutput var0, DataReader var1, int var2, boolean var3) throws IOException {
      return var0.sampleData(var1, var2, var3, 0);
   }

   public static void $default$sampleData(TrackOutput var0, ParsableByteArray var1, int var2) {
      var0.sampleData(var1, var2, 0);
   }
}
