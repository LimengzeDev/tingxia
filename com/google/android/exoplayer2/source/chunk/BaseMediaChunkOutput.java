package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.util.Log;

public final class BaseMediaChunkOutput implements ChunkExtractor.TrackOutputProvider {
   private static final String TAG = "BaseMediaChunkOutput";
   private final SampleQueue[] sampleQueues;
   private final int[] trackTypes;

   public BaseMediaChunkOutput(int[] var1, SampleQueue[] var2) {
      this.trackTypes = var1;
      this.sampleQueues = var2;
   }

   public int[] getWriteIndices() {
      int[] var3 = new int[this.sampleQueues.length];
      int var1 = 0;

      while (true) {
         SampleQueue[] var2 = this.sampleQueues;
         if (var1 >= var2.length) {
            return var3;
         }

         var3[var1] = var2[var1].getWriteIndex();
         var1++;
      }
   }

   public void setSampleOffsetUs(long var1) {
      SampleQueue[] var5 = this.sampleQueues;
      int var4 = var5.length;

      for (int var3 = 0; var3 < var4; var3++) {
         var5[var3].setSampleOffsetUs(var1);
      }
   }

   @Override
   public TrackOutput track(int var1, int var2) {
      var1 = 0;

      while (true) {
         int[] var3 = this.trackTypes;
         if (var1 >= var3.length) {
            StringBuilder var5 = new StringBuilder(36);
            var5.append("Unmatched track of type: ");
            var5.append(var2);
            Log.e("BaseMediaChunkOutput", var5.toString());
            return new DummyTrackOutput();
         }

         if (var2 == var3[var1]) {
            return this.sampleQueues[var1];
         }

         var1++;
      }
   }
}
