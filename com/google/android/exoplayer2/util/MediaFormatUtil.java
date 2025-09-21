package com.google.android.exoplayer2.util;

import android.media.MediaFormat;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.video.ColorInfo;
import java.nio.ByteBuffer;
import java.util.List;

public final class MediaFormatUtil {
   public static final String KEY_PCM_ENCODING_EXTENDED = "exo-pcm-encoding-int";
   public static final String KEY_PIXEL_WIDTH_HEIGHT_RATIO_FLOAT = "exo-pixel-width-height-ratio-float";
   private static final int MAX_POWER_OF_TWO_INT = 1073741824;

   private MediaFormatUtil() {
   }

   public static MediaFormat createMediaFormatFromFormat(Format var0) {
      MediaFormat var2 = new MediaFormat();
      maybeSetInteger(var2, "bitrate", var0.bitrate);
      maybeSetInteger(var2, "channel-count", var0.channelCount);
      maybeSetColorInfo(var2, var0.colorInfo);
      maybeSetString(var2, "mime", var0.sampleMimeType);
      maybeSetString(var2, "codecs-string", var0.codecs);
      maybeSetFloat(var2, "frame-rate", var0.frameRate);
      maybeSetInteger(var2, "width", var0.width);
      maybeSetInteger(var2, "height", var0.height);
      setCsdBuffers(var2, var0.initializationData);
      maybeSetPcmEncoding(var2, var0.pcmEncoding);
      maybeSetString(var2, "language", var0.language);
      maybeSetInteger(var2, "max-input-size", var0.maxInputSize);
      maybeSetInteger(var2, "sample-rate", var0.sampleRate);
      maybeSetInteger(var2, "caption-service-number", var0.accessibilityChannel);
      var2.setInteger("rotation-degrees", var0.rotationDegrees);
      int var1 = var0.selectionFlags;
      setBooleanAsInt(var2, "is-autoselect", var1 & 4);
      setBooleanAsInt(var2, "is-default", var1 & 1);
      setBooleanAsInt(var2, "is-forced-subtitle", var1 & 2);
      var2.setInteger("encoder-delay", var0.encoderDelay);
      var2.setInteger("encoder-padding", var0.encoderPadding);
      maybeSetPixelAspectRatio(var2, var0.pixelWidthHeightRatio);
      return var2;
   }

   public static void maybeSetByteBuffer(MediaFormat var0, String var1, byte[] var2) {
      if (var2 != null) {
         var0.setByteBuffer(var1, ByteBuffer.wrap(var2));
      }
   }

   public static void maybeSetColorInfo(MediaFormat var0, ColorInfo var1) {
      if (var1 != null) {
         maybeSetInteger(var0, "color-transfer", var1.colorTransfer);
         maybeSetInteger(var0, "color-standard", var1.colorSpace);
         maybeSetInteger(var0, "color-range", var1.colorRange);
         maybeSetByteBuffer(var0, "hdr-static-info", var1.hdrStaticInfo);
      }
   }

   public static void maybeSetFloat(MediaFormat var0, String var1, float var2) {
      if (var2 != -1.0F) {
         var0.setFloat(var1, var2);
      }
   }

   public static void maybeSetInteger(MediaFormat var0, String var1, int var2) {
      if (var2 != -1) {
         var0.setInteger(var1, var2);
      }
   }

   private static void maybeSetPcmEncoding(MediaFormat var0, int var1) {
      if (var1 != -1) {
         maybeSetInteger(var0, "exo-pcm-encoding-int", var1);
         byte var2 = 4;
         if (var1 != 0) {
            if (var1 != 536870912) {
               if (var1 != 805306368) {
                  if (var1 != 2) {
                     if (var1 != 3) {
                        if (var1 != 4) {
                           return;
                        }
                     } else {
                        var2 = 3;
                     }
                  } else {
                     var2 = 2;
                  }
               } else {
                  var2 = 22;
               }
            } else {
               var2 = 21;
            }
         } else {
            var2 = 0;
         }

         var0.setInteger("pcm-encoding", var2);
      }
   }

   private static void maybeSetPixelAspectRatio(MediaFormat var0, float var1) {
      var0.setFloat("exo-pixel-width-height-ratio-float", var1);
      int var2 = 1073741824;
      int var3;
      if (var1 < 1.0F) {
         var2 = (int)(var1 * (float)1073741824);
         var3 = 1073741824;
      } else if (var1 > 1.0F) {
         var3 = (int)((float)1073741824 / var1);
      } else {
         var3 = 1;
         var2 = 1;
      }

      var0.setInteger("sar-width", var2);
      var0.setInteger("sar-height", var3);
   }

   public static void maybeSetString(MediaFormat var0, String var1, String var2) {
      if (var2 != null) {
         var0.setString(var1, var2);
      }
   }

   private static void setBooleanAsInt(MediaFormat var0, String var1, int var2) {
      byte var3;
      if (var2 != 0) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      var0.setInteger(var1, var3);
   }

   public static void setCsdBuffers(MediaFormat var0, List<byte[]> var1) {
      for (int var2 = 0; var2 < var1.size(); var2++) {
         StringBuilder var3 = new StringBuilder(15);
         var3.append("csd-");
         var3.append(var2);
         var0.setByteBuffer(var3.toString(), ByteBuffer.wrap((byte[])var1.get(var2)));
      }
   }
}
