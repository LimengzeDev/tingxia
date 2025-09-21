package com.luck.picture.lib.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.WindowManager.LayoutParams;
import android.widget.Button;
import android.widget.TextView;
import com.luck.picture.lib.R;

public class PictureCommonDialog extends Dialog implements OnClickListener {
   private PictureCommonDialog.OnDialogEventListener eventListener;

   public PictureCommonDialog(Context var1, String var2, String var3) {
      super(var1, R.style.Picture_Theme_Dialog);
      this.setContentView(R.layout.ps_common_dialog);
      Button var5 = (Button)this.findViewById(R.id.btn_cancel);
      Button var6 = (Button)this.findViewById(R.id.btn_commit);
      TextView var7 = (TextView)this.findViewById(R.id.tvTitle);
      TextView var4 = (TextView)this.findViewById(R.id.tv_content);
      var7.setText(var2);
      var4.setText(var3);
      var5.setOnClickListener(this);
      var6.setOnClickListener(this);
      this.setDialogSize();
   }

   private void setDialogSize() {
      LayoutParams var1 = this.getWindow().getAttributes();
      var1.width = -2;
      var1.height = -2;
      var1.gravity = 17;
      this.getWindow().setWindowAnimations(R.style.PictureThemeDialogWindowStyle);
      this.getWindow().setAttributes(var1);
   }

   public static PictureCommonDialog showDialog(Context var0, String var1, String var2) {
      PictureCommonDialog var3 = new PictureCommonDialog(var0, var1, var2);
      var3.show();
      return var3;
   }

   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == R.id.btn_cancel) {
         this.dismiss();
      } else if (var2 == R.id.btn_commit) {
         this.dismiss();
         PictureCommonDialog.OnDialogEventListener var3 = this.eventListener;
         if (var3 != null) {
            var3.onConfirm();
         }
      }
   }

   public void setOnDialogEventListener(PictureCommonDialog.OnDialogEventListener var1) {
      this.eventListener = var1;
   }

   public interface OnDialogEventListener {
      void onConfirm();
   }
}
