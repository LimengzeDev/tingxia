package com.google.android.exoplayer2.video.spherical;

import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.RendererCapabilities.-CC;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;

public final class CameraMotionRenderer extends BaseRenderer {
   private static final int SAMPLE_WINDOW_DURATION_US = 100000;
   private static final String TAG = "CameraMotionRenderer";
   private final DecoderInputBuffer buffer = new DecoderInputBuffer(1);
   private long lastTimestampUs;
   private CameraMotionListener listener;
   private long offsetUs;
   private final ParsableByteArray scratch = new ParsableByteArray();

   public CameraMotionRenderer() {
      super(6);
   }

   private float[] parseMetadata(ByteBuffer var1) {
      if (var1.remaining() != 16) {
         return null;
      } else {
         this.scratch.reset(var1.array(), var1.limit());
         this.scratch.setPosition(var1.arrayOffset() + 4);
         float[] var3 = new float[3];

         for (int var2 = 0; var2 < 3; var2++) {
            var3[var2] = Float.intBitsToFloat(this.scratch.readLittleEndianInt());
         }

         return var3;
      }
   }

   private void resetListener() {
      CameraMotionListener var1 = this.listener;
      if (var1 != null) {
         var1.onCameraMotionReset();
      }
   }

   public String getName() {
      return "CameraMotionRenderer";
   }

   public void handleMessage(int var1, Object var2) throws ExoPlaybackException {
      if (var1 == 8) {
         this.listener = (CameraMotionListener)var2;
      } else {
         super.handleMessage(var1, var2);
      }
   }

   public boolean isEnded() {
      return this.hasReadStreamToEnd();
   }

   public boolean isReady() {
      return true;
   }

   protected void onDisabled() {
      this.resetListener();
   }

   protected void onPositionReset(long var1, boolean var3) {
      this.lastTimestampUs = Long.MIN_VALUE;
      this.resetListener();
   }

   protected void onStreamChanged(Format[] var1, long var2, long var4) {
      this.offsetUs = var4;
   }

   public void render(long var1, long var3) {
      while (!this.hasReadStreamToEnd() && this.lastTimestampUs < 100000L + var1) {
         this.buffer.clear();
         if (this.readSource(this.getFormatHolder(), this.buffer, 0) == -4 && !this.buffer.isEndOfStream()) {
            this.lastTimestampUs = this.buffer.timeUs;
            if (this.listener == null || this.buffer.isDecodeOnly()) {
               continue;
            }

            this.buffer.flip();
            float[] var5 = this.parseMetadata(Util.castNonNull(this.buffer.data));
            if (var5 != null) {
               Util.castNonNull(this.listener).onCameraMotion(this.lastTimestampUs - this.offsetUs, var5);
            }
            continue;
         }
         break;
      }
   }

   public int supportsFormat(Format var1) {
      int var2;
      if ("application/x-camera-motion".equals(var1.sampleMimeType)) {
         var2 = -CC.create(4);
      } else {
         var2 = -CC.create(0);
      }

      return var2;
   }
}
