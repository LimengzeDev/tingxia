package com.google.android.gms.common.internal;

import android.content.Context;

public class TelemetryLogging {
   private TelemetryLogging() {
   }

   public static TelemetryLoggingClient getClient(Context var0) {
      return getClient(var0, TelemetryLoggingOptions.zaa);
   }

   public static TelemetryLoggingClient getClient(Context var0, TelemetryLoggingOptions var1) {
      return new com.google.android.gms.common.internal.service.zao(var0, var1);
   }
}
