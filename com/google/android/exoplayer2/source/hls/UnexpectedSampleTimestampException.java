package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

final class UnexpectedSampleTimestampException extends IOException {
   public final long lastAcceptedSampleTimeUs;
   public final MediaChunk mediaChunk;
   public final long rejectedSampleTimeUs;

   public UnexpectedSampleTimestampException(MediaChunk var1, long var2, long var4) {
      long var8 = Util.usToMs(var4);
      long var10 = var1.startTimeUs;
      long var6 = var1.endTimeUs;
      StringBuilder var12 = new StringBuilder(103);
      var12.append("Unexpected sample timestamp: ");
      var12.append(var8);
      var12.append(" in chunk [");
      var12.append(var10);
      var12.append(", ");
      var12.append(var6);
      var12.append("]");
      super(var12.toString());
      this.mediaChunk = var1;
      this.lastAcceptedSampleTimeUs = var2;
      this.rejectedSampleTimeUs = var4;
   }
}
