package com.google.android.exoplayer2.source.rtsp;

final class RtspDescribeResponse {
   public final SessionDescription sessionDescription;
   public final int status;

   public RtspDescribeResponse(int var1, SessionDescription var2) {
      this.status = var1;
      this.sessionDescription = var2;
   }
}
