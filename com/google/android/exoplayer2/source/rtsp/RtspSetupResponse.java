package com.google.android.exoplayer2.source.rtsp;

final class RtspSetupResponse {
   public final RtspMessageUtil.RtspSessionHeader sessionHeader;
   public final int status;
   public final String transport;

   public RtspSetupResponse(int var1, RtspMessageUtil.RtspSessionHeader var2, String var3) {
      this.status = var1;
      this.sessionHeader = var2;
      this.transport = var3;
   }
}
