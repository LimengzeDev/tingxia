package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class TeeAudioProcessor extends BaseAudioProcessor {
   private final TeeAudioProcessor.AudioBufferSink audioBufferSink;

   public TeeAudioProcessor(TeeAudioProcessor.AudioBufferSink var1) {
      this.audioBufferSink = (TeeAudioProcessor.AudioBufferSink)Assertions.checkNotNull(var1);
   }

   private void flushSinkIfActive() {
      if (this.isActive()) {
         this.audioBufferSink.flush(this.inputAudioFormat.sampleRate, this.inputAudioFormat.channelCount, this.inputAudioFormat.encoding);
      }
   }

   @Override
   public AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat var1) {
      return var1;
   }

   @Override
   protected void onFlush() {
      this.flushSinkIfActive();
   }

   @Override
   protected void onQueueEndOfStream() {
      this.flushSinkIfActive();
   }

   @Override
   protected void onReset() {
      this.flushSinkIfActive();
   }

   @Override
   public void queueInput(ByteBuffer var1) {
      int var2 = var1.remaining();
      if (var2 != 0) {
         this.audioBufferSink.handleBuffer(var1.asReadOnlyBuffer());
         ((Buffer)this.replaceOutputBuffer(var2).put(var1)).flip();
      }
   }

   public interface AudioBufferSink {
      void flush(int var1, int var2, int var3);

      void handleBuffer(ByteBuffer var1);
   }

   public static final class WavFileAudioBufferSink implements TeeAudioProcessor.AudioBufferSink {
      private static final int FILE_SIZE_MINUS_44_OFFSET = 40;
      private static final int FILE_SIZE_MINUS_8_OFFSET = 4;
      private static final int HEADER_LENGTH = 44;
      private static final String TAG = "WaveFileAudioBufferSink";
      private int bytesWritten;
      private int channelCount;
      private int counter;
      private int encoding;
      private final String outputFileNamePrefix;
      private RandomAccessFile randomAccessFile;
      private int sampleRateHz;
      private final byte[] scratchBuffer;
      private final ByteBuffer scratchByteBuffer;

      public WavFileAudioBufferSink(String var1) {
         this.outputFileNamePrefix = var1;
         byte[] var2 = new byte[1024];
         this.scratchBuffer = var2;
         this.scratchByteBuffer = ByteBuffer.wrap(var2).order(ByteOrder.LITTLE_ENDIAN);
      }

      private String getNextOutputFileName() {
         String var2 = this.outputFileNamePrefix;
         int var1 = this.counter++;
         return Util.formatInvariant("%s-%04d.wav", new Object[]{var2, var1});
      }

      private void maybePrepareFile() throws IOException {
         if (this.randomAccessFile == null) {
            RandomAccessFile var1 = new RandomAccessFile(this.getNextOutputFileName(), "rw");
            this.writeFileHeader(var1);
            this.randomAccessFile = var1;
            this.bytesWritten = 44;
         }
      }

      private void reset() throws IOException {
         RandomAccessFile var2 = this.randomAccessFile;
         if (var2 != null) {
            try {
               ((Buffer)this.scratchByteBuffer).clear();
               this.scratchByteBuffer.putInt(this.bytesWritten - 8);
               var2.seek(4L);
               var2.write(this.scratchBuffer, 0, 4);
               ((Buffer)this.scratchByteBuffer).clear();
               this.scratchByteBuffer.putInt(this.bytesWritten - 44);
               var2.seek(40L);
               var2.write(this.scratchBuffer, 0, 4);
            } catch (IOException var6) {
               Log.w("WaveFileAudioBufferSink", "Error updating file size", var6);
            }

            try {
               var2.close();
            } finally {
               this.randomAccessFile = null;
            }
         }
      }

      private void writeBuffer(ByteBuffer var1) throws IOException {
         RandomAccessFile var3 = (RandomAccessFile)Assertions.checkNotNull(this.randomAccessFile);

         while (var1.hasRemaining()) {
            int var2 = Math.min(var1.remaining(), this.scratchBuffer.length);
            var1.get(this.scratchBuffer, 0, var2);
            var3.write(this.scratchBuffer, 0, var2);
            this.bytesWritten += var2;
         }
      }

      private void writeFileHeader(RandomAccessFile var1) throws IOException {
         var1.writeInt(1380533830);
         var1.writeInt(-1);
         var1.writeInt(1463899717);
         var1.writeInt(1718449184);
         ((Buffer)this.scratchByteBuffer).clear();
         this.scratchByteBuffer.putInt(16);
         this.scratchByteBuffer.putShort((short)WavUtil.getTypeForPcmEncoding(this.encoding));
         this.scratchByteBuffer.putShort((short)this.channelCount);
         this.scratchByteBuffer.putInt(this.sampleRateHz);
         int var2 = Util.getPcmFrameSize(this.encoding, this.channelCount);
         this.scratchByteBuffer.putInt(this.sampleRateHz * var2);
         this.scratchByteBuffer.putShort((short)var2);
         this.scratchByteBuffer.putShort((short)(var2 * 8 / this.channelCount));
         var1.write(this.scratchBuffer, 0, this.scratchByteBuffer.position());
         var1.writeInt(1684108385);
         var1.writeInt(-1);
      }

      @Override
      public void flush(int var1, int var2, int var3) {
         try {
            this.reset();
         } catch (IOException var5) {
            Log.e("WaveFileAudioBufferSink", "Error resetting", var5);
         }

         this.sampleRateHz = var1;
         this.channelCount = var2;
         this.encoding = var3;
      }

      @Override
      public void handleBuffer(ByteBuffer var1) {
         try {
            this.maybePrepareFile();
            this.writeBuffer(var1);
         } catch (IOException var2) {
            Log.e("WaveFileAudioBufferSink", "Error writing data", var2);
         }
      }
   }
}
