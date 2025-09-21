package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaCodec.BufferInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.view.Surface;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.CryptoInfo;
import java.io.IOException;
import java.nio.ByteBuffer;

public interface MediaCodecAdapter {
   int dequeueInputBufferIndex();

   int dequeueOutputBufferIndex(BufferInfo var1);

   void flush();

   ByteBuffer getInputBuffer(int var1);

   PersistableBundle getMetrics();

   ByteBuffer getOutputBuffer(int var1);

   MediaFormat getOutputFormat();

   boolean needsReconfiguration();

   void queueInputBuffer(int var1, int var2, int var3, long var4, int var6);

   void queueSecureInputBuffer(int var1, int var2, CryptoInfo var3, long var4, int var6);

   void release();

   void releaseOutputBuffer(int var1, long var2);

   void releaseOutputBuffer(int var1, boolean var2);

   void setOnFrameRenderedListener(MediaCodecAdapter.OnFrameRenderedListener var1, Handler var2);

   void setOutputSurface(Surface var1);

   void setParameters(Bundle var1);

   void setVideoScalingMode(int var1);

   public static final class Configuration {
      public final MediaCodecInfo codecInfo;
      public final MediaCrypto crypto;
      public final int flags;
      public final Format format;
      public final MediaFormat mediaFormat;
      public final Surface surface;

      private Configuration(MediaCodecInfo var1, MediaFormat var2, Format var3, Surface var4, MediaCrypto var5, int var6) {
         this.codecInfo = var1;
         this.mediaFormat = var2;
         this.format = var3;
         this.surface = var4;
         this.crypto = var5;
         this.flags = var6;
      }

      public static MediaCodecAdapter.Configuration createForAudioDecoding(MediaCodecInfo var0, MediaFormat var1, Format var2, MediaCrypto var3) {
         return new MediaCodecAdapter.Configuration(var0, var1, var2, null, var3, 0);
      }

      public static MediaCodecAdapter.Configuration createForVideoDecoding(MediaCodecInfo var0, MediaFormat var1, Format var2, Surface var3, MediaCrypto var4) {
         return new MediaCodecAdapter.Configuration(var0, var1, var2, var3, var4, 0);
      }
   }

   public interface Factory {
      MediaCodecAdapter.Factory DEFAULT = new DefaultMediaCodecAdapterFactory();

      MediaCodecAdapter createAdapter(MediaCodecAdapter.Configuration var1) throws IOException;
   }

   public interface OnFrameRenderedListener {
      void onFrameRendered(MediaCodecAdapter var1, long var2, long var4);
   }
}
