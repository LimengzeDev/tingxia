package com.gyf.immersionbar;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

public final class SupportRequestBarManagerFragment extends Fragment {
   private ImmersionDelegate mDelegate;

   public ImmersionBar get(Activity var1, Dialog var2) {
      if (this.mDelegate == null) {
         this.mDelegate = new ImmersionDelegate(var1, var2);
      }

      return this.mDelegate.get();
   }

   public ImmersionBar get(Object var1) {
      if (this.mDelegate == null) {
         this.mDelegate = new ImmersionDelegate(var1);
      }

      return this.mDelegate.get();
   }

   public void onActivityCreated(Bundle var1) {
      super.onActivityCreated(var1);
      ImmersionDelegate var2 = this.mDelegate;
      if (var2 != null) {
         var2.onActivityCreated(this.getResources().getConfiguration());
      }
   }

   public void onConfigurationChanged(Configuration var1) {
      super.onConfigurationChanged(var1);
      ImmersionDelegate var2 = this.mDelegate;
      if (var2 != null) {
         var2.onConfigurationChanged(var1);
      }
   }

   public void onDestroyView() {
      super.onDestroyView();
      ImmersionDelegate var1 = this.mDelegate;
      if (var1 != null) {
         var1.onDestroy();
         this.mDelegate = null;
      }
   }

   public void onResume() {
      super.onResume();
      ImmersionDelegate var1 = this.mDelegate;
      if (var1 != null) {
         var1.onResume();
      }
   }
}
