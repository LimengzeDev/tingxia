package com.google.android.exoplayer2.source.rtsp;

import com.google.common.collect.ImmutableList;
import java.util.List;

final class RtspPlayResponse {
   public final RtspSessionTiming sessionTiming;
   public final int status;
   public final ImmutableList<RtspTrackTiming> trackTimingList;

   public RtspPlayResponse(int var1, RtspSessionTiming var2, List<RtspTrackTiming> var3) {
      this.status = var1;
      this.sessionTiming = var2;
      this.trackTimingList = ImmutableList.copyOf(var3);
   }
}
