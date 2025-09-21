package com.drake.net.interfaces

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import androidx.fragment.app.FragmentActivity
import com.drake.net.R

fun interface NetDialogFactory {
   @JvmStatic
   NetDialogFactory.DEFAULT DEFAULT = NetDialogFactory.DEFAULT.$$INSTANCE;

   public abstract fun onCreate(activity: FragmentActivity): Dialog {
   }

   companion object DEFAULT private constructor() : NetDialogFactory {
      @JvmStatic
      NetDialogFactory.DEFAULT $$INSTANCE = new NetDialogFactory.DEFAULT();


      public override fun onCreate(activity: FragmentActivity): Dialog {
         var var2: ProgressDialog = new ProgressDialog(var1 as Context);
         var2.setMessage(var1.getString(R.string.net_dialog_msg));
         return var2 as Dialog;
      }
   }
}
