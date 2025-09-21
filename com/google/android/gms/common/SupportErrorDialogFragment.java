package com.google.android.gms.common;

import android.app.Dialog;
import android.app.AlertDialog.Builder;
import android.content.DialogInterface;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.Preconditions;

public class SupportErrorDialogFragment extends DialogFragment {
   private Dialog zaa;
   private OnCancelListener zab;
   private Dialog zac;

   public static SupportErrorDialogFragment newInstance(Dialog var0) {
      return newInstance(var0, null);
   }

   public static SupportErrorDialogFragment newInstance(Dialog var0, OnCancelListener var1) {
      SupportErrorDialogFragment var2 = new SupportErrorDialogFragment();
      var0 = Preconditions.checkNotNull(var0, "Cannot display null dialog");
      var0.setOnCancelListener(null);
      var0.setOnDismissListener(null);
      var2.zaa = var0;
      if (var1 != null) {
         var2.zab = var1;
      }

      return var2;
   }

   public void onCancel(DialogInterface var1) {
      OnCancelListener var2 = this.zab;
      if (var2 != null) {
         var2.onCancel(var1);
      }
   }

   public Dialog onCreateDialog(Bundle var1) {
      Dialog var2 = this.zaa;
      Dialog var3 = var2;
      if (var2 == null) {
         this.setShowsDialog(false);
         if (this.zac == null) {
            this.zac = new Builder(Preconditions.checkNotNull(this.getContext())).create();
         }

         var3 = this.zac;
      }

      return var3;
   }

   public void show(FragmentManager var1, String var2) {
      super.show(var1, var2);
   }
}
