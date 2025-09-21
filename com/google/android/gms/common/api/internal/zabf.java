package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;

public interface zabf {
   <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T zaa(T var1);

   <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T zab(T var1);

   void zad();

   void zae();

   void zag(Bundle var1);

   void zah(ConnectionResult var1, Api<?> var2, boolean var3);

   void zai(int var1);

   boolean zaj();
}
