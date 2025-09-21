package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

final class BatchBuffer extends DecoderInputBuffer {
   public static final int DEFAULT_MAX_SAMPLE_COUNT = 32;
   static final int MAX_SIZE_BYTES = 3072000;
   private long lastSampleTimeUs;
   private int maxSampleCount = 32;
   private int sampleCount;

   public BatchBuffer() {
      super(2);
   }

   private boolean canAppendSampleBuffer(DecoderInputBuffer var1) {
      if (!this.hasSamples()) {
         return true;
      } else if (this.sampleCount >= this.maxSampleCount) {
         return false;
      } else if (var1.isDecodeOnly() != this.isDecodeOnly()) {
         return false;
      } else {
         ByteBuffer var2 = var1.data;
         return var2 == null || this.data == null || this.data.position() + var2.remaining() <= 3072000;
      }
   }

   public boolean append(DecoderInputBuffer var1) {
      Assertions.checkArgument(var1.isEncrypted() ^ true);
      Assertions.checkArgument(var1.hasSupplementalData() ^ true);
      Assertions.checkArgument(var1.isEndOfStream() ^ true);
      if (!this.canAppendSampleBuffer(var1)) {
         return false;
      } else {
         int var2 = this.sampleCount++;
         if (var2 == 0) {
            this.timeUs = var1.timeUs;
            if (var1.isKeyFrame()) {
               this.setFlags(1);
            }
         }

         if (var1.isDecodeOnly()) {
            this.setFlags(Integer.MIN_VALUE);
         }

         ByteBuffer var3 = var1.data;
         if (var3 != null) {
            this.ensureSpaceForWrite(var3.remaining());
            this.data.put(var3);
         }

         this.lastSampleTimeUs = var1.timeUs;
         return true;
      }
   }

   @Override
   public void clear() {
      super.clear();
      this.sampleCount = 0;
   }

   public long getFirstSampleTimeUs() {
      return this.timeUs;
   }

   public long getLastSampleTimeUs() {
      return this.lastSampleTimeUs;
   }

   public int getSampleCount() {
      return this.sampleCount;
   }

   public boolean hasSamples() {
      boolean var1;
      if (this.sampleCount > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void setMaxSampleCount(int var1) {
      boolean var2;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      this.maxSampleCount = var1;
   }
}
