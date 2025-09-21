package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public interface AudioProcessor {
   ByteBuffer EMPTY_BUFFER = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

   AudioProcessor.AudioFormat configure(AudioProcessor.AudioFormat var1) throws AudioProcessor.UnhandledAudioFormatException;

   void flush();

   ByteBuffer getOutput();

   boolean isActive();

   boolean isEnded();

   void queueEndOfStream();

   void queueInput(ByteBuffer var1);

   void reset();

   public static final class AudioFormat {
      public static final AudioProcessor.AudioFormat NOT_SET = new AudioProcessor.AudioFormat(-1, -1, -1);
      public final int bytesPerFrame;
      public final int channelCount;
      public final int encoding;
      public final int sampleRate;

      public AudioFormat(int var1, int var2, int var3) {
         this.sampleRate = var1;
         this.channelCount = var2;
         this.encoding = var3;
         if (Util.isEncodingLinearPcm(var3)) {
            var1 = Util.getPcmFrameSize(var3, var2);
         } else {
            var1 = -1;
         }

         this.bytesPerFrame = var1;
      }

      @Override
      public String toString() {
         int var3 = this.sampleRate;
         int var1 = this.channelCount;
         int var2 = this.encoding;
         StringBuilder var4 = new StringBuilder(83);
         var4.append("AudioFormat[sampleRate=");
         var4.append(var3);
         var4.append(", channelCount=");
         var4.append(var1);
         var4.append(", encoding=");
         var4.append(var2);
         var4.append(']');
         return var4.toString();
      }
   }

   public static final class UnhandledAudioFormatException extends Exception {
      public UnhandledAudioFormatException(AudioProcessor.AudioFormat var1) {
         String var2 = String.valueOf(var1);
         StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 18);
         var3.append("Unhandled format: ");
         var3.append(var2);
         super(var3.toString());
      }
   }
}
