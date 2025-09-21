package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;

public final class DefaultRtpPayloadReaderFactory implements RtpPayloadReader.Factory {
   @Override
   public RtpPayloadReader createPayloadReader(RtpPayloadFormat var1) {
      String var4 = (String)Assertions.checkNotNull(var1.format.sampleMimeType);
      var4.hashCode();
      int var3 = var4.hashCode();
      byte var2 = -1;
      switch (var3) {
         case -53558318:
            if (var4.equals("audio/mp4a-latm")) {
               var2 = 0;
            }
            break;
         case 187078296:
            if (var4.equals("audio/ac3")) {
               var2 = 1;
            }
            break;
         case 1331836730:
            if (var4.equals("video/avc")) {
               var2 = 2;
            }
      }

      switch (var2) {
         case 0:
            return new RtpAacReader(var1);
         case 1:
            return new RtpAc3Reader(var1);
         case 2:
            return new RtpH264Reader(var1);
         default:
            return null;
      }
   }
}
