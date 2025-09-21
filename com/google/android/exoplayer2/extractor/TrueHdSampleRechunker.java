package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

public final class TrueHdSampleRechunker {
   private int chunkFlags;
   private int chunkOffset;
   private int chunkSampleCount;
   private int chunkSize;
   private long chunkTimeUs;
   private boolean foundSyncframe;
   private final byte[] syncframePrefix = new byte[10];

   public void outputPendingSampleMetadata(TrackOutput var1, TrackOutput.CryptoData var2) {
      if (this.chunkSampleCount > 0) {
         var1.sampleMetadata(this.chunkTimeUs, this.chunkFlags, this.chunkSize, this.chunkOffset, var2);
         this.chunkSampleCount = 0;
      }
   }

   public void reset() {
      this.foundSyncframe = false;
      this.chunkSampleCount = 0;
   }

   public void sampleMetadata(TrackOutput var1, long var2, int var4, int var5, int var6, TrackOutput.CryptoData var7) {
      boolean var10;
      if (this.chunkOffset <= var5 + var6) {
         var10 = true;
      } else {
         var10 = false;
      }

      Assertions.checkState(var10, "TrueHD chunk samples must be contiguous in the sample queue.");
      if (this.foundSyncframe) {
         int var9 = this.chunkSampleCount;
         int var8 = var9 + 1;
         this.chunkSampleCount = var8;
         if (var9 == 0) {
            this.chunkTimeUs = var2;
            this.chunkFlags = var4;
            this.chunkSize = 0;
         }

         this.chunkSize += var5;
         this.chunkOffset = var6;
         if (var8 >= 16) {
            this.outputPendingSampleMetadata(var1, var7);
         }
      }
   }

   public void startSample(ExtractorInput var1) throws IOException {
      if (!this.foundSyncframe) {
         var1.peekFully(this.syncframePrefix, 0, 10);
         var1.resetPeekPosition();
         if (Ac3Util.parseTrueHdSyncframeAudioSampleCount(this.syncframePrefix) != 0) {
            this.foundSyncframe = true;
         }
      }
   }
}
