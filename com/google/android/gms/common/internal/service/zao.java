package com.google.android.gms.common.internal.service;

import android.content.Context;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.common.internal.TelemetryLoggingOptions;
import com.google.android.gms.tasks.Task;

public final class zao extends GoogleApi<TelemetryLoggingOptions> implements TelemetryLoggingClient {
   public static final int zab = 0;
   private static final Api.ClientKey<zap> zac;
   private static final Api.AbstractClientBuilder<zap, TelemetryLoggingOptions> zad;
   private static final Api<TelemetryLoggingOptions> zae;

   static {
      Api.ClientKey var0 = new Api.ClientKey();
      zac = var0;
      zan var1 = new zan();
      zad = var1;
      zae = new Api<>("ClientTelemetry.API", var1, var0);
   }

   public zao(Context var1, TelemetryLoggingOptions var2) {
      super(var1, zae, var2, GoogleApi.Settings.DEFAULT_SETTINGS);
   }

   @Override
   public final Task<Void> log(TelemetryData var1) {
      TaskApiCall.Builder var2 = TaskApiCall.builder();
      var2.setFeatures(com.google.android.gms.internal.base.zad.zaa);
      var2.setAutoResolveMissingFeatures(false);
      var2.run(new zam(var1));
      return this.doBestEffortWrite(var2.build());
   }
}
