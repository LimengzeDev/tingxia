package com.google.android.gms.dynamic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.FrameLayout.LayoutParams;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.LinkedList;

public abstract class DeferredLifecycleHelper<T extends LifecycleDelegate> {
   private T zaa;
   private Bundle zab;
   private LinkedList<zah> zac;
   private final OnDelegateCreatedListener<T> zad = new zaa(this);

   public static void showGooglePlayUnavailableMessage(FrameLayout var0) {
      GoogleApiAvailability var6 = GoogleApiAvailability.getInstance();
      Context var4 = var0.getContext();
      int var1 = var6.isGooglePlayServicesAvailable(var4);
      String var5 = com.google.android.gms.common.internal.zac.zad(var4, var1);
      String var2 = com.google.android.gms.common.internal.zac.zac(var4, var1);
      LinearLayout var3 = new LinearLayout(var0.getContext());
      var3.setOrientation(1);
      var3.setLayoutParams(new LayoutParams(-2, -2));
      var0.addView(var3);
      TextView var7 = new TextView(var0.getContext());
      var7.setLayoutParams(new LayoutParams(-2, -2));
      var7.setText(var5);
      var3.addView(var7);
      Intent var9 = var6.getErrorResolutionIntent(var4, var1, null);
      if (var9 != null) {
         Button var8 = new Button(var4);
         var8.setId(16908313);
         var8.setLayoutParams(new LayoutParams(-2, -2));
         var8.setText(var2);
         var3.addView(var8);
         var8.setOnClickListener(new zae(var4, var9));
      }
   }

   private final void zae(int var1) {
      while (!this.zac.isEmpty() && this.zac.getLast().zaa() >= var1) {
         this.zac.removeLast();
      }
   }

   private final void zaf(Bundle var1, zah var2) {
      LifecycleDelegate var3 = this.zaa;
      if (var3 != null) {
         var2.zab(var3);
      } else {
         if (this.zac == null) {
            this.zac = new LinkedList<>();
         }

         this.zac.add(var2);
         if (var1 != null) {
            Bundle var4 = this.zab;
            if (var4 == null) {
               this.zab = (Bundle)var1.clone();
            } else {
               var4.putAll(var1);
            }
         }

         this.createDelegate(this.zad);
      }
   }

   protected abstract void createDelegate(OnDelegateCreatedListener<T> var1);

   public T getDelegate() {
      return this.zaa;
   }

   protected void handleGooglePlayUnavailable(FrameLayout var1) {
      showGooglePlayUnavailableMessage(var1);
   }

   public void onCreate(Bundle var1) {
      this.zaf(var1, new zac(this, var1));
   }

   public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
      FrameLayout var4 = new FrameLayout(var1.getContext());
      this.zaf(var3, new zad(this, var4, var1, var2, var3));
      if (this.zaa == null) {
         this.handleGooglePlayUnavailable(var4);
      }

      return var4;
   }

   public void onDestroy() {
      LifecycleDelegate var1 = this.zaa;
      if (var1 != null) {
         var1.onDestroy();
      } else {
         this.zae(1);
      }
   }

   public void onDestroyView() {
      LifecycleDelegate var1 = this.zaa;
      if (var1 != null) {
         var1.onDestroyView();
      } else {
         this.zae(2);
      }
   }

   public void onInflate(Activity var1, Bundle var2, Bundle var3) {
      this.zaf(var3, new zab(this, var1, var2, var3));
   }

   public void onLowMemory() {
      LifecycleDelegate var1 = this.zaa;
      if (var1 != null) {
         var1.onLowMemory();
      }
   }

   public void onPause() {
      LifecycleDelegate var1 = this.zaa;
      if (var1 != null) {
         var1.onPause();
      } else {
         this.zae(5);
      }
   }

   public void onResume() {
      this.zaf(null, new zag(this));
   }

   public void onSaveInstanceState(Bundle var1) {
      LifecycleDelegate var2 = this.zaa;
      if (var2 != null) {
         var2.onSaveInstanceState(var1);
      } else {
         Bundle var3 = this.zab;
         if (var3 != null) {
            var1.putAll(var3);
         }
      }
   }

   public void onStart() {
      this.zaf(null, new zaf(this));
   }

   public void onStop() {
      LifecycleDelegate var1 = this.zaa;
      if (var1 != null) {
         var1.onStop();
      } else {
         this.zae(4);
      }
   }
}
