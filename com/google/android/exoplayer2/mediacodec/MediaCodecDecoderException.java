package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec.CodecException;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.util.Util;

public class MediaCodecDecoderException extends DecoderException {
   public final MediaCodecInfo codecInfo;
   public final String diagnosticInfo;

   public MediaCodecDecoderException(Throwable var1, MediaCodecInfo var2) {
      Object var4 = null;
      String var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.name;
      }

      var3 = String.valueOf(var3);
      if (var3.length() != 0) {
         var3 = "Decoder failed: ".concat(var3);
      } else {
         var3 = new String("Decoder failed: ");
      }

      super(var3, var1);
      this.codecInfo = var2;
      String var5 = (String)var4;
      if (Util.SDK_INT >= 21) {
         var5 = getDiagnosticInfoV21(var1);
      }

      this.diagnosticInfo = var5;
   }

   private static String getDiagnosticInfoV21(Throwable var0) {
      return var0 instanceof CodecException ? ((CodecException)var0).getDiagnosticInfo() : null;
   }
}
