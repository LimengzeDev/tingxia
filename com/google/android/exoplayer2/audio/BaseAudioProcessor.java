package com.google.android.exoplayer2.audio;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public abstract class BaseAudioProcessor implements AudioProcessor {
   private ByteBuffer buffer = EMPTY_BUFFER;
   protected AudioProcessor.AudioFormat inputAudioFormat;
   private boolean inputEnded;
   protected AudioProcessor.AudioFormat outputAudioFormat;
   private ByteBuffer outputBuffer = EMPTY_BUFFER;
   private AudioProcessor.AudioFormat pendingInputAudioFormat = AudioProcessor.AudioFormat.NOT_SET;
   private AudioProcessor.AudioFormat pendingOutputAudioFormat = AudioProcessor.AudioFormat.NOT_SET;

   public BaseAudioProcessor() {
      this.inputAudioFormat = AudioProcessor.AudioFormat.NOT_SET;
      this.outputAudioFormat = AudioProcessor.AudioFormat.NOT_SET;
   }

   @Override
   public final AudioProcessor.AudioFormat configure(AudioProcessor.AudioFormat var1) throws AudioProcessor.UnhandledAudioFormatException {
      this.pendingInputAudioFormat = var1;
      this.pendingOutputAudioFormat = this.onConfigure(var1);
      if (this.isActive()) {
         var1 = this.pendingOutputAudioFormat;
      } else {
         var1 = AudioProcessor.AudioFormat.NOT_SET;
      }

      return var1;
   }

   @Override
   public final void flush() {
      this.outputBuffer = EMPTY_BUFFER;
      this.inputEnded = false;
      this.inputAudioFormat = this.pendingInputAudioFormat;
      this.outputAudioFormat = this.pendingOutputAudioFormat;
      this.onFlush();
   }

   @Override
   public ByteBuffer getOutput() {
      ByteBuffer var1 = this.outputBuffer;
      this.outputBuffer = EMPTY_BUFFER;
      return var1;
   }

   protected final boolean hasPendingOutput() {
      return this.outputBuffer.hasRemaining();
   }

   @Override
   public boolean isActive() {
      boolean var1;
      if (this.pendingOutputAudioFormat != AudioProcessor.AudioFormat.NOT_SET) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean isEnded() {
      boolean var1;
      if (this.inputEnded && this.outputBuffer == EMPTY_BUFFER) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat var1) throws AudioProcessor.UnhandledAudioFormatException {
      return AudioProcessor.AudioFormat.NOT_SET;
   }

   protected void onFlush() {
   }

   protected void onQueueEndOfStream() {
   }

   protected void onReset() {
   }

   @Override
   public final void queueEndOfStream() {
      this.inputEnded = true;
      this.onQueueEndOfStream();
   }

   protected final ByteBuffer replaceOutputBuffer(int var1) {
      if (this.buffer.capacity() < var1) {
         this.buffer = ByteBuffer.allocateDirect(var1).order(ByteOrder.nativeOrder());
      } else {
         ((Buffer)this.buffer).clear();
      }

      ByteBuffer var2 = this.buffer;
      this.outputBuffer = var2;
      return var2;
   }

   @Override
   public final void reset() {
      this.flush();
      this.buffer = EMPTY_BUFFER;
      this.pendingInputAudioFormat = AudioProcessor.AudioFormat.NOT_SET;
      this.pendingOutputAudioFormat = AudioProcessor.AudioFormat.NOT_SET;
      this.inputAudioFormat = AudioProcessor.AudioFormat.NOT_SET;
      this.outputAudioFormat = AudioProcessor.AudioFormat.NOT_SET;
      this.onReset();
   }
}
