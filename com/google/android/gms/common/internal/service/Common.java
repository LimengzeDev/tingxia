package com.google.android.gms.common.internal.service;

import com.google.android.gms.common.api.Api;

public final class Common {
   public static final Api<Api.ApiOptions.NoOptions> API;
   public static final Api.ClientKey<zah> CLIENT_KEY;
   public static final zae zaa = new zae();
   private static final Api.AbstractClientBuilder<zah, Api.ApiOptions.NoOptions> zab;

   static {
      Api.ClientKey var0 = new Api.ClientKey();
      CLIENT_KEY = var0;
      zab var1 = new zab();
      zab = var1;
      API = new Api<>("Common.API", var1, var0);
   }
}
