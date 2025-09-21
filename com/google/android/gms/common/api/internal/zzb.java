package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.collection.ArrayMap;
import com.google.android.gms.internal.common.zzi;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.Map.Entry;

public final class zzb extends Fragment implements LifecycleFragment {
   private static final WeakHashMap<Activity, WeakReference<zzb>> zza = new WeakHashMap<>();
   private final Map<String, LifecycleCallback> zzb = Collections.synchronizedMap(new ArrayMap());
   private int zzc = 0;
   private Bundle zzd;

   public static zzb zzc(Activity var0) {
      WeakHashMap var3 = zza;
      WeakReference var1 = (WeakReference)var3.get(var0);
      if (var1 != null) {
         zzb var5 = (zzb)var1.get();
         if (var5 != null) {
            return var5;
         }
      }

      zzb var2;
      try {
         var2 = (zzb)var0.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
      } catch (ClassCastException var4) {
         throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", var4);
      }

      label21: {
         if (var2 != null) {
            var6 = var2;
            if (!var2.isRemoving()) {
               break label21;
            }
         }

         var6 = new zzb();
         var0.getFragmentManager().beginTransaction().add(var6, "LifecycleFragmentImpl").commitAllowingStateLoss();
      }

      var3.put(var0, new WeakReference<>(var6));
      return var6;
   }

   @Override
   public final void addCallback(String var1, LifecycleCallback var2) {
      if (!this.zzb.containsKey(var1)) {
         this.zzb.put(var1, var2);
         if (this.zzc > 0) {
            new zzi(Looper.getMainLooper()).post(new zza(this, var2, var1));
         }
      } else {
         StringBuilder var3 = new StringBuilder(String.valueOf(var1).length() + 59);
         var3.append("LifecycleCallback with tag ");
         var3.append(var1);
         var3.append(" already added to this fragment.");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public final void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
      super.dump(var1, var2, var3, var4);
      Iterator var5 = this.zzb.values().iterator();

      while (var5.hasNext()) {
         ((LifecycleCallback)var5.next()).dump(var1, var2, var3, var4);
      }
   }

   @Override
   public final <T extends LifecycleCallback> T getCallbackOrNull(String var1, Class<T> var2) {
      return (T)var2.cast(this.zzb.get(var1));
   }

   @Override
   public final Activity getLifecycleActivity() {
      return this.getActivity();
   }

   @Override
   public final boolean isCreated() {
      return this.zzc > 0;
   }

   @Override
   public final boolean isStarted() {
      return this.zzc >= 2;
   }

   public final void onActivityResult(int var1, int var2, Intent var3) {
      super.onActivityResult(var1, var2, var3);
      Iterator var4 = this.zzb.values().iterator();

      while (var4.hasNext()) {
         ((LifecycleCallback)var4.next()).onActivityResult(var1, var2, var3);
      }
   }

   public final void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.zzc = 1;
      this.zzd = var1;

      for (Entry var2 : this.zzb.entrySet()) {
         LifecycleCallback var4 = (LifecycleCallback)var2.getValue();
         Bundle var5;
         if (var1 != null) {
            var5 = var1.getBundle((String)var2.getKey());
         } else {
            var5 = null;
         }

         var4.onCreate(var5);
      }
   }

   public final void onDestroy() {
      super.onDestroy();
      this.zzc = 5;
      Iterator var1 = this.zzb.values().iterator();

      while (var1.hasNext()) {
         ((LifecycleCallback)var1.next()).onDestroy();
      }
   }

   public final void onResume() {
      super.onResume();
      this.zzc = 3;
      Iterator var1 = this.zzb.values().iterator();

      while (var1.hasNext()) {
         ((LifecycleCallback)var1.next()).onResume();
      }
   }

   public final void onSaveInstanceState(Bundle var1) {
      super.onSaveInstanceState(var1);
      if (var1 != null) {
         for (Entry var3 : this.zzb.entrySet()) {
            Bundle var4 = new Bundle();
            ((LifecycleCallback)var3.getValue()).onSaveInstanceState(var4);
            var1.putBundle((String)var3.getKey(), var4);
         }
      }
   }

   public final void onStart() {
      super.onStart();
      this.zzc = 2;
      Iterator var1 = this.zzb.values().iterator();

      while (var1.hasNext()) {
         ((LifecycleCallback)var1.next()).onStart();
      }
   }

   public final void onStop() {
      super.onStop();
      this.zzc = 4;
      Iterator var1 = this.zzb.values().iterator();

      while (var1.hasNext()) {
         ((LifecycleCallback)var1.next()).onStop();
      }
   }
}
