package com.google.android.exoplayer2.text.cea;

import com.google.android.exoplayer2.decoder.DecoderOutputBuffer;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoder;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.SubtitleInputBuffer;
import com.google.android.exoplayer2.text.SubtitleOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

abstract class CeaDecoder implements SubtitleDecoder {
   private static final int NUM_INPUT_BUFFERS = 10;
   private static final int NUM_OUTPUT_BUFFERS = 2;
   private final ArrayDeque<CeaDecoder.CeaInputBuffer> availableInputBuffers = new ArrayDeque<>();
   private final ArrayDeque<SubtitleOutputBuffer> availableOutputBuffers;
   private CeaDecoder.CeaInputBuffer dequeuedInputBuffer;
   private long playbackPositionUs;
   private long queuedInputBufferCount;
   private final PriorityQueue<CeaDecoder.CeaInputBuffer> queuedInputBuffers;

   public CeaDecoder() {
      byte var2 = 0;

      for (int var1 = 0; var1 < 10; var1++) {
         this.availableInputBuffers.add(new CeaDecoder.CeaInputBuffer());
      }

      this.availableOutputBuffers = new ArrayDeque<>();

      for (int var3 = var2; var3 < 2; var3++) {
         this.availableOutputBuffers.add(new CeaDecoder.CeaOutputBuffer(new CeaDecoder$$ExternalSyntheticLambda0(this)));
      }

      this.queuedInputBuffers = new PriorityQueue<>();
   }

   private void releaseInputBuffer(CeaDecoder.CeaInputBuffer var1) {
      var1.clear();
      this.availableInputBuffers.add(var1);
   }

   protected abstract Subtitle createSubtitle();

   protected abstract void decode(SubtitleInputBuffer var1);

   public SubtitleInputBuffer dequeueInputBuffer() throws SubtitleDecoderException {
      boolean var1;
      if (this.dequeuedInputBuffer == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      Assertions.checkState(var1);
      if (this.availableInputBuffers.isEmpty()) {
         return null;
      } else {
         CeaDecoder.CeaInputBuffer var2 = this.availableInputBuffers.pollFirst();
         this.dequeuedInputBuffer = var2;
         return var2;
      }
   }

   public SubtitleOutputBuffer dequeueOutputBuffer() throws SubtitleDecoderException {
      if (this.availableOutputBuffers.isEmpty()) {
         return null;
      } else {
         while (
            !this.queuedInputBuffers.isEmpty()
               && ((CeaDecoder.CeaInputBuffer)Util.castNonNull(this.queuedInputBuffers.peek())).timeUs <= this.playbackPositionUs
         ) {
            CeaDecoder.CeaInputBuffer var1 = (CeaDecoder.CeaInputBuffer)Util.castNonNull(this.queuedInputBuffers.poll());
            if (var1.isEndOfStream()) {
               SubtitleOutputBuffer var4 = (SubtitleOutputBuffer)Util.castNonNull(this.availableOutputBuffers.pollFirst());
               var4.addFlag(4);
               this.releaseInputBuffer(var1);
               return var4;
            }

            this.decode(var1);
            if (this.isNewSubtitleDataAvailable()) {
               Subtitle var3 = this.createSubtitle();
               SubtitleOutputBuffer var2 = (SubtitleOutputBuffer)Util.castNonNull(this.availableOutputBuffers.pollFirst());
               var2.setContent(var1.timeUs, var3, Long.MAX_VALUE);
               this.releaseInputBuffer(var1);
               return var2;
            }

            this.releaseInputBuffer(var1);
         }

         return null;
      }
   }

   @Override
   public void flush() {
      this.queuedInputBufferCount = 0L;
      this.playbackPositionUs = 0L;

      while (!this.queuedInputBuffers.isEmpty()) {
         this.releaseInputBuffer((CeaDecoder.CeaInputBuffer)Util.castNonNull(this.queuedInputBuffers.poll()));
      }

      CeaDecoder.CeaInputBuffer var1 = this.dequeuedInputBuffer;
      if (var1 != null) {
         this.releaseInputBuffer(var1);
         this.dequeuedInputBuffer = null;
      }
   }

   protected final SubtitleOutputBuffer getAvailableOutputBuffer() {
      return this.availableOutputBuffers.pollFirst();
   }

   @Override
   public abstract String getName();

   protected final long getPositionUs() {
      return this.playbackPositionUs;
   }

   protected abstract boolean isNewSubtitleDataAvailable();

   public void queueInputBuffer(SubtitleInputBuffer var1) throws SubtitleDecoderException {
      boolean var2;
      if (var1 == this.dequeuedInputBuffer) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      CeaDecoder.CeaInputBuffer var5 = (CeaDecoder.CeaInputBuffer)var1;
      if (var5.isDecodeOnly()) {
         this.releaseInputBuffer(var5);
      } else {
         long var3 = (long)(this.queuedInputBufferCount++);
         var5.queuedInputBufferCount = var3;
         this.queuedInputBuffers.add(var5);
      }

      this.dequeuedInputBuffer = null;
   }

   @Override
   public void release() {
   }

   protected void releaseOutputBuffer(SubtitleOutputBuffer var1) {
      var1.clear();
      this.availableOutputBuffers.add(var1);
   }

   @Override
   public void setPositionUs(long var1) {
      this.playbackPositionUs = var1;
   }

   private static final class CeaInputBuffer extends SubtitleInputBuffer implements Comparable<CeaDecoder.CeaInputBuffer> {
      private long queuedInputBufferCount;

      private CeaInputBuffer() {
      }

      public int compareTo(CeaDecoder.CeaInputBuffer var1) {
         boolean var9 = this.isEndOfStream();
         boolean var8 = var1.isEndOfStream();
         byte var3 = 1;
         byte var2 = 1;
         if (var9 != var8) {
            if (!this.isEndOfStream()) {
               var2 = -1;
            }

            return var2;
         } else {
            long var6 = this.timeUs - var1.timeUs;
            long var4 = var6;
            if (var6 == 0L) {
               var6 = this.queuedInputBufferCount - var1.queuedInputBufferCount;
               var4 = var6;
               if (var6 == 0L) {
                  return 0;
               }
            }

            if (var4 > 0L) {
               var2 = var3;
            } else {
               var2 = -1;
            }

            return var2;
         }
      }
   }

   private static final class CeaOutputBuffer extends SubtitleOutputBuffer {
      private DecoderOutputBuffer.Owner<CeaDecoder.CeaOutputBuffer> owner;

      public CeaOutputBuffer(DecoderOutputBuffer.Owner<CeaDecoder.CeaOutputBuffer> var1) {
         this.owner = var1;
      }

      @Override
      public final void release() {
         this.owner.releaseOutputBuffer(this);
      }
   }
}
