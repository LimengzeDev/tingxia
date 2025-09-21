package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Color;
import android.os.Build.VERSION;
import android.widget.TextView;
import androidx.transition.ChangeBounds;
import androidx.transition.Fade;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.lxj.xpopup.R;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.XPopupUtils;

public class LoadingPopupView extends CenterPopupView {
   private CharSequence title;
   private TextView tv_title;

   public LoadingPopupView(Context var1, int var2) {
      super(var1);
      this.bindLayoutId = var2;
      this.addInnerContent();
   }

   protected int getImplLayoutId() {
      int var1;
      if (this.bindLayoutId != 0) {
         var1 = this.bindLayoutId;
      } else {
         var1 = R.layout._xpopup_center_impl_loading;
      }

      return var1;
   }

   protected void onCreate() {
      super.onCreate();
      this.tv_title = (TextView)this.findViewById(R.id.tv_title);
      if (VERSION.SDK_INT >= 21) {
         this.getPopupImplView().setElevation(10.0F);
      }

      if (this.bindLayoutId == 0) {
         this.getPopupImplView().setBackground(XPopupUtils.createDrawable(Color.parseColor("#CF000000"), this.popupInfo.borderRadius));
      }

      this.setup();
   }

   protected void onDismiss() {
      super.onDismiss();
      TextView var1 = this.tv_title;
      if (var1 != null) {
         var1.setText("");
         this.tv_title.setVisibility(8);
      }
   }

   public LoadingPopupView setTitle(CharSequence var1) {
      this.title = var1;
      this.setup();
      return this;
   }

   protected void setup() {
      if (this.tv_title != null) {
         this.post(
            new Runnable(this) {
               final LoadingPopupView this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void run() {
                  TransitionManager.beginDelayedTransition(
                     this.this$0.centerPopupContainer,
                     new TransitionSet().setDuration((long)this.this$0.getAnimationDuration()).addTransition(new Fade()).addTransition(new ChangeBounds())
                  );
                  if (this.this$0.title != null && this.this$0.title.length() != 0) {
                     this.this$0.tv_title.setVisibility(0);
                     this.this$0.tv_title.setText(this.this$0.title);
                  } else {
                     this.this$0.tv_title.setVisibility(8);
                  }
               }
            }
         );
      }
   }
}
