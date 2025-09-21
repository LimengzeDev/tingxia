package com.google.android.exoplayer2.video;

import android.view.Surface;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;

public class MediaCodecVideoDecoderException extends MediaCodecDecoderException {
   public final boolean isSurfaceValid;
   public final int surfaceIdentityHashCode;

   public MediaCodecVideoDecoderException(Throwable var1, MediaCodecInfo var2, Surface var3) {
      super(var1, var2);
      this.surfaceIdentityHashCode = System.identityHashCode(var3);
      boolean var4;
      if (var3 != null && !var3.isValid()) {
         var4 = false;
      } else {
         var4 = true;
      }

      this.isSurfaceValid = var4;
   }
}
