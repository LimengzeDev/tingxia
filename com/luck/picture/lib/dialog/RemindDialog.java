package com.luck.picture.lib.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.WindowManager.LayoutParams;
import android.widget.TextView;
import com.luck.picture.lib.R;

public class RemindDialog extends Dialog implements OnClickListener {
   private final TextView btnOk;
   private RemindDialog.OnDialogClickListener listener;
   private final TextView tvContent;

   public RemindDialog(Context var1, String var2) {
      super(var1, R.style.Picture_Theme_Dialog);
      this.setContentView(R.layout.ps_remind_dialog);
      TextView var3 = (TextView)this.findViewById(R.id.btnOk);
      this.btnOk = var3;
      TextView var4 = (TextView)this.findViewById(R.id.tv_content);
      this.tvContent = var4;
      var4.setText(var2);
      var3.setOnClickListener(this);
      this.setDialogSize();
   }

   public static RemindDialog buildDialog(Context var0, String var1) {
      return new RemindDialog(var0, var1);
   }

   private void setDialogSize() {
      LayoutParams var1 = this.getWindow().getAttributes();
      var1.width = -2;
      var1.height = -2;
      var1.gravity = 17;
      this.getWindow().setWindowAnimations(R.style.PictureThemeDialogWindowStyle);
      this.getWindow().setAttributes(var1);
   }

   @Deprecated
   public static Dialog showTipsDialog(Context var0, String var1) {
      return new RemindDialog(var0, var1);
   }

   public void onClick(View var1) {
      if (var1.getId() == R.id.btnOk) {
         RemindDialog.OnDialogClickListener var2 = this.listener;
         if (var2 != null) {
            var2.onClick(var1);
         } else {
            this.dismiss();
         }
      }
   }

   public void setButtonText(String var1) {
      this.btnOk.setText(var1);
   }

   public void setButtonTextColor(int var1) {
      this.btnOk.setTextColor(var1);
   }

   public void setContent(String var1) {
      this.tvContent.setText(var1);
   }

   public void setContentTextColor(int var1) {
      this.tvContent.setTextColor(var1);
   }

   public void setOnDialogClickListener(RemindDialog.OnDialogClickListener var1) {
      this.listener = var1;
   }

   public interface OnDialogClickListener {
      void onClick(View var1);
   }
}
