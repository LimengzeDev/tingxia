package com.google.android.gms.signin;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.signin.internal.SignInClientImpl;

public final class zad {
   public static final Api.ClientKey<SignInClientImpl> zaa;
   public static final Api.ClientKey<SignInClientImpl> zab;
   public static final Api.AbstractClientBuilder<SignInClientImpl, SignInOptions> zac;
   static final Api.AbstractClientBuilder<SignInClientImpl, zac> zad;
   public static final Scope zae = new Scope("profile");
   public static final Scope zaf = new Scope("email");
   public static final Api<SignInOptions> zag;
   public static final Api<zac> zah;

   static {
      Api.ClientKey var1 = new Api.ClientKey();
      zaa = var1;
      Api.ClientKey var0 = new Api.ClientKey();
      zab = var0;
      zaa var2 = new zaa();
      zac = var2;
      zab var3 = new zab();
      zad = var3;
      zag = new Api<>("SignIn.API", var2, var1);
      zah = new Api<>("SignIn.INTERNAL_API", var3, var0);
   }
}
