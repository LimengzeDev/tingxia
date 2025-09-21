package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.Format;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public final class RtpPayloadFormat {
   private static final String RTP_MEDIA_AC3 = "AC3";
   private static final String RTP_MEDIA_H264 = "H264";
   private static final String RTP_MEDIA_MPEG4_GENERIC = "MPEG4-GENERIC";
   public final int clockRate;
   public final ImmutableMap<String, String> fmtpParameters;
   public final Format format;
   public final int rtpPayloadType;

   public RtpPayloadFormat(Format var1, int var2, int var3, Map<String, String> var4) {
      this.rtpPayloadType = var2;
      this.clockRate = var3;
      this.format = var1;
      this.fmtpParameters = ImmutableMap.copyOf(var4);
   }

   public static String getMimeTypeFromRtpMediaType(String var0) {
      String var3 = Ascii.toUpperCase(var0);
      var3.hashCode();
      int var2 = var3.hashCode();
      byte var1 = -1;
      switch (var2) {
         case -1922091719:
            if (var3.equals("MPEG4-GENERIC")) {
               var1 = 0;
            }
            break;
         case 64593:
            if (var3.equals("AC3")) {
               var1 = 1;
            }
            break;
         case 2194728:
            if (var3.equals("H264")) {
               var1 = 2;
            }
      }

      switch (var1) {
         case 0:
            return "audio/mp4a-latm";
         case 1:
            return "audio/ac3";
         case 2:
            return "video/avc";
         default:
            throw new IllegalArgumentException(var0);
      }
   }

   public static boolean isFormatSupported(MediaDescription var0) {
      String var3 = Ascii.toUpperCase(var0.rtpMapAttribute.mediaEncoding);
      var3.hashCode();
      int var2 = var3.hashCode();
      byte var1 = -1;
      switch (var2) {
         case -1922091719:
            if (var3.equals("MPEG4-GENERIC")) {
               var1 = 0;
            }
            break;
         case 64593:
            if (var3.equals("AC3")) {
               var1 = 1;
            }
            break;
         case 2194728:
            if (var3.equals("H264")) {
               var1 = 2;
            }
      }

      switch (var1) {
         case 0:
         case 1:
         case 2:
            return true;
         default:
            return false;
      }
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.rtpPayloadType != var1.rtpPayloadType
            || this.clockRate != var1.clockRate
            || !this.format.equals(var1.format)
            || !this.fmtpParameters.equals(var1.fmtpParameters)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return (((217 + this.rtpPayloadType) * 31 + this.clockRate) * 31 + this.format.hashCode()) * 31 + this.fmtpParameters.hashCode();
   }
}
