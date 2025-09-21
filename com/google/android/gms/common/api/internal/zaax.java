package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import java.util.Collections;
import java.util.Iterator;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

public final class zaax implements zabf {
   @NotOnlyInitialized
   private final zabi zaa;

   public zaax(zabi var1) {
      this.zaa = var1;
   }

   @Override
   public final <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T zaa(T var1) {
      this.zaa.zag.zaa.add(var1);
      return (T)var1;
   }

   @Override
   public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T zab(T var1) {
      throw new IllegalStateException("GoogleApiClient is not connected yet.");
   }

   @Override
   public final void zad() {
      Iterator var1 = this.zaa.zaa.values().iterator();

      while (var1.hasNext()) {
         ((Api.Client)var1.next()).disconnect();
      }

      this.zaa.zag.zad = Collections.emptySet();
   }

   @Override
   public final void zae() {
      this.zaa.zaj();
   }

   @Override
   public final void zag(Bundle var1) {
   }

   @Override
   public final void zah(ConnectionResult var1, Api<?> var2, boolean var3) {
   }

   @Override
   public final void zai(int var1) {
   }

   @Override
   public final boolean zaj() {
      return true;
   }
}
