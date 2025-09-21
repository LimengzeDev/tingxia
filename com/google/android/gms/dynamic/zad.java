package com.google.android.gms.dynamic;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;

final class zad implements zah {
   final FrameLayout zaa;
   final LayoutInflater zab;
   final ViewGroup zac;
   final Bundle zad;
   final DeferredLifecycleHelper zae;

   zad(DeferredLifecycleHelper var1, FrameLayout var2, LayoutInflater var3, ViewGroup var4, Bundle var5) {
      this.zae = var1;
      this.zaa = var2;
      this.zab = var3;
      this.zac = var4;
      this.zad = var5;
   }

   @Override
   public final int zaa() {
      return 2;
   }

   @Override
   public final void zab(LifecycleDelegate var1) {
      this.zaa.removeAllViews();
      this.zaa.addView(DeferredLifecycleHelper.zaa(this.zae).onCreateView(this.zab, this.zac, this.zad));
   }
}
