package com.google.android.exoplayer2.decoder;

import com.google.android.exoplayer2.util.Util;

public final class DecoderCounters {
   public int decoderInitCount;
   public int decoderReleaseCount;
   public int droppedBufferCount;
   public int droppedInputBufferCount;
   public int droppedToKeyframeCount;
   public int maxConsecutiveDroppedBufferCount;
   public int queuedInputBufferCount;
   public int renderedOutputBufferCount;
   public int skippedInputBufferCount;
   public int skippedOutputBufferCount;
   public long totalVideoFrameProcessingOffsetUs;
   public int videoFrameProcessingOffsetCount;

   private void addVideoFrameProcessingOffsets(long var1, int var3) {
      this.totalVideoFrameProcessingOffsetUs += var1;
      this.videoFrameProcessingOffsetCount += var3;
   }

   public void addVideoFrameProcessingOffset(long var1) {
      this.addVideoFrameProcessingOffsets(var1, 1);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void ensureUpdated() {
      synchronized (this){} // $VF: monitorenter 
      // $VF: monitorexit
   }

   public void merge(DecoderCounters var1) {
      this.decoderInitCount = this.decoderInitCount + var1.decoderInitCount;
      this.decoderReleaseCount = this.decoderReleaseCount + var1.decoderReleaseCount;
      this.queuedInputBufferCount = this.queuedInputBufferCount + var1.queuedInputBufferCount;
      this.skippedInputBufferCount = this.skippedInputBufferCount + var1.skippedInputBufferCount;
      this.renderedOutputBufferCount = this.renderedOutputBufferCount + var1.renderedOutputBufferCount;
      this.skippedOutputBufferCount = this.skippedOutputBufferCount + var1.skippedOutputBufferCount;
      this.droppedBufferCount = this.droppedBufferCount + var1.droppedBufferCount;
      this.droppedInputBufferCount = this.droppedInputBufferCount + var1.droppedInputBufferCount;
      this.maxConsecutiveDroppedBufferCount = Math.max(this.maxConsecutiveDroppedBufferCount, var1.maxConsecutiveDroppedBufferCount);
      this.droppedToKeyframeCount = this.droppedToKeyframeCount + var1.droppedToKeyframeCount;
      this.addVideoFrameProcessingOffsets(var1.totalVideoFrameProcessingOffsetUs, var1.videoFrameProcessingOffsetCount);
   }

   @Override
   public String toString() {
      return Util.formatInvariant(
         "DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}",
         new Object[]{
            this.decoderInitCount,
            this.decoderReleaseCount,
            this.queuedInputBufferCount,
            this.skippedInputBufferCount,
            this.renderedOutputBufferCount,
            this.skippedOutputBufferCount,
            this.droppedBufferCount,
            this.droppedInputBufferCount,
            this.maxConsecutiveDroppedBufferCount,
            this.droppedToKeyframeCount,
            this.totalVideoFrameProcessingOffsetUs,
            this.videoFrameProcessingOffsetCount
         }
      );
   }
}
