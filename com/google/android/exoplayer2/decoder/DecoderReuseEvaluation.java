package com.google.android.exoplayer2.decoder;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public final class DecoderReuseEvaluation {
   public static final int DISCARD_REASON_APP_OVERRIDE = 4;
   public static final int DISCARD_REASON_AUDIO_CHANNEL_COUNT_CHANGED = 4096;
   public static final int DISCARD_REASON_AUDIO_ENCODING_CHANGED = 16384;
   public static final int DISCARD_REASON_AUDIO_SAMPLE_RATE_CHANGED = 8192;
   public static final int DISCARD_REASON_DRM_SESSION_CHANGED = 128;
   public static final int DISCARD_REASON_INITIALIZATION_DATA_CHANGED = 32;
   public static final int DISCARD_REASON_MAX_INPUT_SIZE_EXCEEDED = 64;
   public static final int DISCARD_REASON_MIME_TYPE_CHANGED = 8;
   public static final int DISCARD_REASON_OPERATING_RATE_CHANGED = 16;
   public static final int DISCARD_REASON_REUSE_NOT_IMPLEMENTED = 1;
   public static final int DISCARD_REASON_VIDEO_COLOR_INFO_CHANGED = 2048;
   public static final int DISCARD_REASON_VIDEO_MAX_RESOLUTION_EXCEEDED = 256;
   public static final int DISCARD_REASON_VIDEO_RESOLUTION_CHANGED = 512;
   public static final int DISCARD_REASON_VIDEO_ROTATION_CHANGED = 1024;
   public static final int DISCARD_REASON_WORKAROUND = 2;
   public static final int REUSE_RESULT_NO = 0;
   public static final int REUSE_RESULT_YES_WITHOUT_RECONFIGURATION = 3;
   public static final int REUSE_RESULT_YES_WITH_FLUSH = 1;
   public static final int REUSE_RESULT_YES_WITH_RECONFIGURATION = 2;
   public final String decoderName;
   public final int discardReasons;
   public final Format newFormat;
   public final Format oldFormat;
   public final int result;

   public DecoderReuseEvaluation(String var1, Format var2, Format var3, int var4, int var5) {
      boolean var6;
      if (var4 != 0 && var5 != 0) {
         var6 = false;
      } else {
         var6 = true;
      }

      Assertions.checkArgument(var6);
      this.decoderName = Assertions.checkNotEmpty(var1);
      this.oldFormat = (Format)Assertions.checkNotNull(var2);
      this.newFormat = (Format)Assertions.checkNotNull(var3);
      this.result = var4;
      this.discardReasons = var5;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.result != var1.result
            || this.discardReasons != var1.discardReasons
            || !this.decoderName.equals(var1.decoderName)
            || !this.oldFormat.equals(var1.oldFormat)
            || !this.newFormat.equals(var1.newFormat)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return ((((527 + this.result) * 31 + this.discardReasons) * 31 + this.decoderName.hashCode()) * 31 + this.oldFormat.hashCode()) * 31
         + this.newFormat.hashCode();
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface DecoderDiscardReasons {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface DecoderReuseResult {
   }
}
