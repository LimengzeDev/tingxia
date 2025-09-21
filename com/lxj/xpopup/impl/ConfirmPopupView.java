package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.EditText;
import android.widget.TextView;
import com.lxj.xpopup.R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.interfaces.OnCancelListener;
import com.lxj.xpopup.interfaces.OnConfirmListener;

public class ConfirmPopupView extends CenterPopupView implements OnClickListener {
   OnCancelListener cancelListener;
   CharSequence cancelText;
   OnConfirmListener confirmListener;
   CharSequence confirmText;
   CharSequence content;
   View divider1;
   View divider2;
   EditText et_input;
   CharSequence hint;
   public boolean isHideCancel = false;
   CharSequence title;
   TextView tv_cancel;
   TextView tv_confirm;
   TextView tv_content;
   TextView tv_title;

   public ConfirmPopupView(Context var1, int var2) {
      super(var1);
      this.bindLayoutId = var2;
      this.addInnerContent();
   }

   protected void applyDarkTheme() {
      super.applyDarkTheme();
      this.tv_title.setTextColor(this.getResources().getColor(R.color._xpopup_white_color));
      this.tv_content.setTextColor(this.getResources().getColor(R.color._xpopup_white_color));
      this.tv_cancel.setTextColor(this.getResources().getColor(R.color._xpopup_white_color));
      this.tv_confirm.setTextColor(this.getResources().getColor(R.color._xpopup_white_color));
      View var1 = this.divider1;
      if (var1 != null) {
         var1.setBackgroundColor(this.getResources().getColor(R.color._xpopup_list_dark_divider));
      }

      var1 = this.divider2;
      if (var1 != null) {
         var1.setBackgroundColor(this.getResources().getColor(R.color._xpopup_list_dark_divider));
      }
   }

   protected void applyLightTheme() {
      super.applyLightTheme();
      this.tv_title.setTextColor(this.getResources().getColor(R.color._xpopup_content_color));
      this.tv_content.setTextColor(this.getResources().getColor(R.color._xpopup_content_color));
      this.tv_cancel.setTextColor(Color.parseColor("#666666"));
      this.tv_confirm.setTextColor(XPopup.getPrimaryColor());
      View var1 = this.divider1;
      if (var1 != null) {
         var1.setBackgroundColor(this.getResources().getColor(R.color._xpopup_list_divider));
      }

      var1 = this.divider2;
      if (var1 != null) {
         var1.setBackgroundColor(this.getResources().getColor(R.color._xpopup_list_divider));
      }
   }

   public TextView getCancelTextView() {
      return (TextView)this.findViewById(R.id.tv_cancel);
   }

   public TextView getConfirmTextView() {
      return (TextView)this.findViewById(R.id.tv_confirm);
   }

   public TextView getContentTextView() {
      return (TextView)this.findViewById(R.id.tv_content);
   }

   protected int getImplLayoutId() {
      int var1;
      if (this.bindLayoutId != 0) {
         var1 = this.bindLayoutId;
      } else {
         var1 = R.layout._xpopup_center_impl_confirm;
      }

      return var1;
   }

   public TextView getTitleTextView() {
      return (TextView)this.findViewById(R.id.tv_title);
   }

   public void onClick(View var1) {
      if (var1 == this.tv_cancel) {
         OnCancelListener var2 = this.cancelListener;
         if (var2 != null) {
            var2.onCancel();
         }

         this.dismiss();
      } else if (var1 == this.tv_confirm) {
         OnConfirmListener var3 = this.confirmListener;
         if (var3 != null) {
            var3.onConfirm();
         }

         if (this.popupInfo.autoDismiss) {
            this.dismiss();
         }
      }
   }

   protected void onCreate() {
      super.onCreate();
      this.tv_title = (TextView)this.findViewById(R.id.tv_title);
      this.tv_content = (TextView)this.findViewById(R.id.tv_content);
      this.tv_cancel = (TextView)this.findViewById(R.id.tv_cancel);
      this.tv_confirm = (TextView)this.findViewById(R.id.tv_confirm);
      this.tv_content.setMovementMethod(LinkMovementMethod.getInstance());
      this.et_input = (EditText)this.findViewById(R.id.et_input);
      this.divider1 = this.findViewById(R.id.xpopup_divider1);
      this.divider2 = this.findViewById(R.id.xpopup_divider2);
      this.tv_cancel.setOnClickListener(this);
      this.tv_confirm.setOnClickListener(this);
      if (!TextUtils.isEmpty(this.title)) {
         this.tv_title.setText(this.title);
      } else {
         this.tv_title.setVisibility(8);
      }

      if (!TextUtils.isEmpty(this.content)) {
         this.tv_content.setText(this.content);
      } else {
         this.tv_content.setVisibility(8);
      }

      if (!TextUtils.isEmpty(this.cancelText)) {
         this.tv_cancel.setText(this.cancelText);
      }

      if (!TextUtils.isEmpty(this.confirmText)) {
         this.tv_confirm.setText(this.confirmText);
      }

      if (this.isHideCancel) {
         this.tv_cancel.setVisibility(8);
         View var1 = this.divider2;
         if (var1 != null) {
            var1.setVisibility(8);
         }
      }

      this.applyTheme();
   }

   public ConfirmPopupView setCancelText(CharSequence var1) {
      this.cancelText = var1;
      return this;
   }

   public ConfirmPopupView setConfirmText(CharSequence var1) {
      this.confirmText = var1;
      return this;
   }

   public ConfirmPopupView setListener(OnConfirmListener var1, OnCancelListener var2) {
      this.cancelListener = var2;
      this.confirmListener = var1;
      return this;
   }

   public ConfirmPopupView setTitleContent(CharSequence var1, CharSequence var2, CharSequence var3) {
      this.title = var1;
      this.content = var2;
      this.hint = var3;
      return this;
   }
}
