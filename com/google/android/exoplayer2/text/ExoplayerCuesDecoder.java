package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public final class ExoplayerCuesDecoder implements SubtitleDecoder {
   private static final int INPUT_BUFFER_AVAILABLE = 0;
   private static final int INPUT_BUFFER_DEQUEUED = 1;
   private static final int INPUT_BUFFER_QUEUED = 2;
   private static final int OUTPUT_BUFFERS_COUNT = 2;
   private final Deque<SubtitleOutputBuffer> availableOutputBuffers;
   private final CueDecoder cueDecoder = new CueDecoder();
   private final SubtitleInputBuffer inputBuffer = new SubtitleInputBuffer();
   private int inputBufferState;
   private boolean released;

   public ExoplayerCuesDecoder() {
      this.availableOutputBuffers = new ArrayDeque<>();

      for (int var1 = 0; var1 < 2; var1++) {
         this.availableOutputBuffers.addFirst(new SubtitleOutputBuffer(this) {
            final ExoplayerCuesDecoder this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void release() {
               this.this$0.releaseOutputBuffer(this);
            }
         });
      }

      this.inputBufferState = 0;
   }

   private void releaseOutputBuffer(SubtitleOutputBuffer var1) {
      boolean var2;
      if (this.availableOutputBuffers.size() < 2) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkState(var2);
      Assertions.checkArgument(this.availableOutputBuffers.contains(var1) ^ true);
      var1.clear();
      this.availableOutputBuffers.addFirst(var1);
   }

   public SubtitleInputBuffer dequeueInputBuffer() throws SubtitleDecoderException {
      Assertions.checkState(this.released ^ true);
      if (this.inputBufferState != 0) {
         return null;
      } else {
         this.inputBufferState = 1;
         return this.inputBuffer;
      }
   }

   public SubtitleOutputBuffer dequeueOutputBuffer() throws SubtitleDecoderException {
      Assertions.checkState(this.released ^ true);
      if (this.inputBufferState == 2 && !this.availableOutputBuffers.isEmpty()) {
         SubtitleOutputBuffer var1 = this.availableOutputBuffers.removeFirst();
         if (this.inputBuffer.isEndOfStream()) {
            var1.addFlag(4);
         } else {
            ExoplayerCuesDecoder.SingleEventSubtitle var2 = new ExoplayerCuesDecoder.SingleEventSubtitle(
               this.inputBuffer.timeUs, this.cueDecoder.decode(((ByteBuffer)Assertions.checkNotNull(this.inputBuffer.data)).array())
            );
            var1.setContent(this.inputBuffer.timeUs, var2, 0L);
         }

         this.inputBuffer.clear();
         this.inputBufferState = 0;
         return var1;
      } else {
         return null;
      }
   }

   @Override
   public void flush() {
      Assertions.checkState(this.released ^ true);
      this.inputBuffer.clear();
      this.inputBufferState = 0;
   }

   @Override
   public String getName() {
      return "ExoplayerCuesDecoder";
   }

   public void queueInputBuffer(SubtitleInputBuffer var1) throws SubtitleDecoderException {
      boolean var2 = this.released;
      boolean var3 = true;
      Assertions.checkState(var2 ^ true);
      if (this.inputBufferState == 1) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkState(var2);
      if (this.inputBuffer == var1) {
         var2 = var3;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      this.inputBufferState = 2;
   }

   @Override
   public void release() {
      this.released = true;
   }

   @Override
   public void setPositionUs(long var1) {
   }

   private static final class SingleEventSubtitle implements Subtitle {
      private final ImmutableList<Cue> cues;
      private final long timeUs;

      public SingleEventSubtitle(long var1, ImmutableList<Cue> var3) {
         this.timeUs = var1;
         this.cues = var3;
      }

      @Override
      public List<Cue> getCues(long var1) {
         ImmutableList var3;
         if (var1 >= this.timeUs) {
            var3 = this.cues;
         } else {
            var3 = ImmutableList.of();
         }

         return var3;
      }

      @Override
      public long getEventTime(int var1) {
         boolean var2;
         if (var1 == 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         Assertions.checkArgument(var2);
         return this.timeUs;
      }

      @Override
      public int getEventTimeCount() {
         return 1;
      }

      @Override
      public int getNextEventTimeIndex(long var1) {
         byte var3;
         if (this.timeUs > var1) {
            var3 = 0;
         } else {
            var3 = -1;
         }

         return var3;
      }
   }
}
