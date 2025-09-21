package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.internal.Preconditions;

public final class SupportFragmentWrapper extends IFragmentWrapper.Stub {
   private Fragment zza;

   private SupportFragmentWrapper(Fragment var1) {
      this.zza = var1;
   }

   public static SupportFragmentWrapper wrap(Fragment var0) {
      return var0 != null ? new SupportFragmentWrapper(var0) : null;
   }

   @Override
   public final boolean zzA() {
      return this.zza.isVisible();
   }

   @Override
   public final int zzb() {
      return this.zza.getId();
   }

   @Override
   public final int zzc() {
      return this.zza.getTargetRequestCode();
   }

   @Override
   public final Bundle zzd() {
      return this.zza.getArguments();
   }

   @Override
   public final IFragmentWrapper zze() {
      return wrap(this.zza.getParentFragment());
   }

   @Override
   public final IFragmentWrapper zzf() {
      return wrap(this.zza.getTargetFragment());
   }

   @Override
   public final IObjectWrapper zzg() {
      return ObjectWrapper.wrap(this.zza.getActivity());
   }

   @Override
   public final IObjectWrapper zzh() {
      return ObjectWrapper.wrap(this.zza.getResources());
   }

   @Override
   public final IObjectWrapper zzi() {
      return ObjectWrapper.wrap(this.zza.getView());
   }

   @Override
   public final String zzj() {
      return this.zza.getTag();
   }

   @Override
   public final void zzk(IObjectWrapper var1) {
      View var2 = ObjectWrapper.unwrap(var1);
      Fragment var3 = this.zza;
      Preconditions.checkNotNull(var2);
      var3.registerForContextMenu(var2);
   }

   @Override
   public final void zzl(boolean var1) {
      this.zza.setHasOptionsMenu(var1);
   }

   @Override
   public final void zzm(boolean var1) {
      this.zza.setMenuVisibility(var1);
   }

   @Override
   public final void zzn(boolean var1) {
      this.zza.setRetainInstance(var1);
   }

   @Override
   public final void zzo(boolean var1) {
      this.zza.setUserVisibleHint(var1);
   }

   @Override
   public final void zzp(Intent var1) {
      this.zza.startActivity(var1);
   }

   @Override
   public final void zzq(Intent var1, int var2) {
      this.zza.startActivityForResult(var1, var2);
   }

   @Override
   public final void zzr(IObjectWrapper var1) {
      View var3 = ObjectWrapper.unwrap(var1);
      Fragment var2 = this.zza;
      Preconditions.checkNotNull(var3);
      var2.unregisterForContextMenu(var3);
   }

   @Override
   public final boolean zzs() {
      return this.zza.getRetainInstance();
   }

   @Override
   public final boolean zzt() {
      return this.zza.getUserVisibleHint();
   }

   @Override
   public final boolean zzu() {
      return this.zza.isAdded();
   }

   @Override
   public final boolean zzv() {
      return this.zza.isDetached();
   }

   @Override
   public final boolean zzw() {
      return this.zza.isHidden();
   }

   @Override
   public final boolean zzx() {
      return this.zza.isInLayout();
   }

   @Override
   public final boolean zzy() {
      return this.zza.isRemoving();
   }

   @Override
   public final boolean zzz() {
      return this.zza.isResumed();
   }
}
