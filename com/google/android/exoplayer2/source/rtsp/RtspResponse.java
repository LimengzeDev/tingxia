package com.google.android.exoplayer2.source.rtsp;

final class RtspResponse {
   public final RtspHeaders headers;
   public final String messageBody;
   public final int status;

   public RtspResponse(int var1, RtspHeaders var2) {
      this(var1, var2, "");
   }

   public RtspResponse(int var1, RtspHeaders var2, String var3) {
      this.status = var1;
      this.headers = var2;
      this.messageBody = var3;
   }
}
