package com.google.android.gms.common;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.app.AlertDialog.Builder;
import android.content.DialogInterface;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;

public class ErrorDialogFragment extends DialogFragment {
   private Dialog zaa;
   private OnCancelListener zab;
   private Dialog zac;

   public static ErrorDialogFragment newInstance(Dialog var0) {
      return newInstance(var0, null);
   }

   public static ErrorDialogFragment newInstance(Dialog var0, OnCancelListener var1) {
      ErrorDialogFragment var2 = new ErrorDialogFragment();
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
            this.zac = new Builder(Preconditions.checkNotNull(this.getActivity())).create();
         }

         var3 = this.zac;
      }

      return var3;
   }

   public void show(FragmentManager var1, String var2) {
      super.show(var1, var2);
   }
}
