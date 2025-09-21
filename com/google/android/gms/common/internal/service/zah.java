package com.google.android.gms.common.internal.service;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;

public final class zah extends GmsClient<zal> {
   public zah(Context var1, Looper var2, ClientSettings var3, GoogleApiClient.ConnectionCallbacks var4, GoogleApiClient.OnConnectionFailedListener var5) {
      super(var1, var2, 39, var3, var4, var5);
   }

   @Override
   protected final String getServiceDescriptor() {
      return "com.google.android.gms.common.internal.service.ICommonService";
   }

   @Override
   public final String getStartServiceAction() {
      return "com.google.android.gms.common.service.START";
   }
}
