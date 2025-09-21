package com.google.android.exoplayer2.source.rtsp;

import com.google.common.collect.ImmutableList;
import java.util.List;

final class RtspOptionsResponse {
   public final int status;
   public final ImmutableList<Integer> supportedMethods;

   public RtspOptionsResponse(int var1, List<Integer> var2) {
      this.status = var1;
      this.supportedMethods = ImmutableList.copyOf(var2);
   }
}
