package com.google.android.exoplayer2.analytics;

import android.media.metrics.LogSessionId;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

public final class PlayerId {
   public static final PlayerId UNSET;
   private final PlayerId.LogSessionIdApi31 logSessionIdApi31;

   static {
      PlayerId var0;
      if (Util.SDK_INT < 31) {
         var0 = new PlayerId();
      } else {
         var0 = new PlayerId(PlayerId.LogSessionIdApi31.UNSET);
      }

      UNSET = var0;
   }

   public PlayerId() {
      this((PlayerId.LogSessionIdApi31)null);
      boolean var1;
      if (Util.SDK_INT < 31) {
         var1 = true;
      } else {
         var1 = false;
      }

      Assertions.checkState(var1);
   }

   public PlayerId(LogSessionId var1) {
      this(new PlayerId.LogSessionIdApi31(var1));
   }

   private PlayerId(PlayerId.LogSessionIdApi31 var1) {
      this.logSessionIdApi31 = var1;
   }

   public LogSessionId getLogSessionId() {
      return ((PlayerId.LogSessionIdApi31)Assertions.checkNotNull(this.logSessionIdApi31)).logSessionId;
   }

   private static final class LogSessionIdApi31 {
      public static final PlayerId.LogSessionIdApi31 UNSET = new PlayerId.LogSessionIdApi31(LogSessionId.LOG_SESSION_ID_NONE);
      public final LogSessionId logSessionId;

      public LogSessionIdApi31(LogSessionId var1) {
         this.logSessionId = var1;
      }
   }
}
