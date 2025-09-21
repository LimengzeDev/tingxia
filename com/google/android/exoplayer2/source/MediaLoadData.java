package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Format;

public final class MediaLoadData {
   public final int dataType;
   public final long mediaEndTimeMs;
   public final long mediaStartTimeMs;
   public final Format trackFormat;
   public final Object trackSelectionData;
   public final int trackSelectionReason;
   public final int trackType;

   public MediaLoadData(int var1) {
      this(var1, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
   }

   public MediaLoadData(int var1, int var2, Format var3, int var4, Object var5, long var6, long var8) {
      this.dataType = var1;
      this.trackType = var2;
      this.trackFormat = var3;
      this.trackSelectionReason = var4;
      this.trackSelectionData = var5;
      this.mediaStartTimeMs = var6;
      this.mediaEndTimeMs = var8;
   }
}
