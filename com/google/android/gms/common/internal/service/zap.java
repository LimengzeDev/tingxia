package com.google.android.gms.common.internal.service;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;
import com.google.android.gms.common.internal.TelemetryLoggingOptions;

public final class zap extends GmsClient<zai> {
   private final TelemetryLoggingOptions zaa;

   public zap(Context var1, Looper var2, ClientSettings var3, TelemetryLoggingOptions var4, ConnectionCallbacks var5, OnConnectionFailedListener var6) {
      super(var1, var2, 270, var3, var5, var6);
      this.zaa = var4;
   }

   @Override
   public final Feature[] getApiFeatures() {
      return com.google.android.gms.internal.base.zad.zab;
   }

   @Override
   protected final Bundle getGetServiceRequestExtraArgs() {
      return this.zaa.zaa();
   }

   @Override
   public final int getMinApkVersion() {
      return 203400000;
   }

   @Override
   protected final String getServiceDescriptor() {
      return "com.google.android.gms.common.internal.service.IClientTelemetryService";
   }

   @Override
   protected final String getStartServiceAction() {
      return "com.google.android.gms.common.telemetry.service.START";
   }

   @Override
   protected final boolean getUseDynamicLookup() {
      return true;
   }
}
