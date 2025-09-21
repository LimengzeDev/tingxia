package com.luck.picture.lib.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.WindowManager.LayoutParams;
import com.luck.picture.lib.R;

public class PictureLoadingDialog extends Dialog {
   public PictureLoadingDialog(Context var1) {
      super(var1, R.style.Picture_Theme_AlertDialog);
      this.setCancelable(true);
      this.setCanceledOnTouchOutside(false);
   }

   private void setDialogSize() {
      LayoutParams var1 = this.getWindow().getAttributes();
      var1.width = -2;
      var1.height = -2;
      var1.gravity = 17;
      this.getWindow().setWindowAnimations(R.style.PictureThemeDialogWindowStyle);
      this.getWindow().setAttributes(var1);
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.setContentView(R.layout.ps_alert_dialog);
      this.setDialogSize();
   }
}
