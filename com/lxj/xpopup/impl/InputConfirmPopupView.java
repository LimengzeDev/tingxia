package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.EditText;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.interfaces.OnCancelListener;
import com.lxj.xpopup.interfaces.OnInputConfirmListener;
import com.lxj.xpopup.util.XPopupUtils;

public class InputConfirmPopupView extends ConfirmPopupView implements OnClickListener {
   OnCancelListener cancelListener;
   OnInputConfirmListener inputConfirmListener;
   public CharSequence inputContent;

   public InputConfirmPopupView(Context var1, int var2) {
      super(var1, var2);
   }

   @Override
   protected void applyDarkTheme() {
      super.applyDarkTheme();
      this.et_input.setHintTextColor(Color.parseColor("#888888"));
      this.et_input.setTextColor(Color.parseColor("#dddddd"));
   }

   @Override
   protected void applyLightTheme() {
      super.applyLightTheme();
      this.et_input.setHintTextColor(Color.parseColor("#888888"));
      this.et_input.setTextColor(Color.parseColor("#333333"));
   }

   public EditText getEditText() {
      return this.et_input;
   }

   @Override
   public void onClick(View var1) {
      if (var1 == this.tv_cancel) {
         OnCancelListener var2 = this.cancelListener;
         if (var2 != null) {
            var2.onCancel();
         }

         this.dismiss();
      } else if (var1 == this.tv_confirm) {
         OnInputConfirmListener var3 = this.inputConfirmListener;
         if (var3 != null) {
            var3.onConfirm(this.et_input.getText().toString().trim());
         }

         if (this.popupInfo.autoDismiss) {
            this.dismiss();
         }
      }
   }

   @Override
   protected void onCreate() {
      super.onCreate();
      this.et_input.setVisibility(0);
      if (!TextUtils.isEmpty(this.hint)) {
         this.et_input.setHint(this.hint);
      }

      if (!TextUtils.isEmpty(this.inputContent)) {
         this.et_input.setText(this.inputContent);
         this.et_input.setSelection(this.inputContent.length());
      }

      XPopupUtils.setCursorDrawableColor(this.et_input, XPopup.getPrimaryColor());
      this.et_input
         .post(
            new Runnable(this) {
               final InputConfirmPopupView this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void run() {
                  BitmapDrawable var1 = XPopupUtils.createBitmapDrawable(
                     this.this$0.getResources(), this.this$0.et_input.getMeasuredWidth(), Color.parseColor("#888888")
                  );
                  BitmapDrawable var2 = XPopupUtils.createBitmapDrawable(
                     this.this$0.getResources(), this.this$0.et_input.getMeasuredWidth(), XPopup.getPrimaryColor()
                  );
                  this.this$0.et_input.setBackgroundDrawable(XPopupUtils.createSelector(var1, var2));
               }
            }
         );
   }

   public void setListener(OnInputConfirmListener var1, OnCancelListener var2) {
      this.cancelListener = var2;
      this.inputConfirmListener = var1;
   }
}
