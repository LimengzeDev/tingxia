package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnLongClickListener;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.FrameLayout.LayoutParams;
import com.lxj.xpopup.R;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.animator.TranslateAnimator;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.interfaces.OnClickOutsideListener;
import com.lxj.xpopup.util.XPopupUtils;
import com.lxj.xpopup.widget.PartShadowContainer;

public abstract class PartShadowPopupView extends BasePopupView {
   protected PartShadowContainer attachPopupContainer = (PartShadowContainer)this.findViewById(R.id.attachPopupContainer);
   public boolean isShowUp;

   public PartShadowPopupView(Context var1) {
      super(var1);
   }

   private void initAndStartAnimation() {
      this.initAnimator();
      this.doShowAnimation();
      this.doAfterShow();
   }

   protected void addInnerContent() {
      View var1 = LayoutInflater.from(this.getContext()).inflate(this.getImplLayoutId(), this.attachPopupContainer, false);
      this.attachPopupContainer.addView(var1);
   }

   public void doAttach() {
      if (this.popupInfo.getAtView() == null) {
         throw new IllegalArgumentException("atView must not be null for PartShadowPopupView！");
      } else {
         MarginLayoutParams var3 = (MarginLayoutParams)this.getPopupContentView().getLayoutParams();
         var3.width = this.getMeasuredWidth();
         int[] var4 = new int[2];
         this.popupInfo.getAtView().getLocationOnScreen(var4);
         Rect var11 = new Rect(
            var4[0], var4[1], var4[0] + this.popupInfo.getAtView().getMeasuredWidth(), var4[1] + this.popupInfo.getAtView().getMeasuredHeight()
         );
         if (this.popupInfo.isCenterHorizontal && this.getPopupImplView() != null) {
            int var9 = (var11.left + var11.right) / 2;
            int var7 = this.getPopupImplView().getMeasuredWidth() / 2;
            this.getPopupImplView().setTranslationX((float)(var9 - var7));
         } else {
            int var2 = var11.left + this.popupInfo.offsetX;
            int var1 = var2;
            if (this.getPopupImplView().getMeasuredWidth() + var2 > XPopupUtils.getWindowWidth(this.getContext())) {
               var1 = var2 - (this.getPopupImplView().getMeasuredWidth() + var2 - XPopupUtils.getWindowWidth(this.getContext()));
            }

            this.getPopupImplView().setTranslationX((float)var1);
         }

         int var8 = var11.top;
         int var10 = var11.height() / 2;
         View var5 = ((ViewGroup)this.getPopupContentView()).getChildAt(0);
         LayoutParams var6 = (LayoutParams)var5.getLayoutParams();
         if ((var8 + var10 > this.getMeasuredHeight() / 2 || this.popupInfo.popupPosition == PopupPosition.Top)
            && this.popupInfo.popupPosition != PopupPosition.Bottom) {
            var3.height = var11.top;
            this.isShowUp = true;
            var6.gravity = 80;
            if (this.getMaxHeight() != 0) {
               var6.height = Math.min(var5.getMeasuredHeight(), this.getMaxHeight());
            }
         } else {
            var3.height = this.getMeasuredHeight() - var11.bottom;
            this.isShowUp = false;
            var3.topMargin = var11.bottom;
            var6.gravity = 48;
            if (this.getMaxHeight() != 0) {
               var6.height = Math.min(var5.getMeasuredHeight(), this.getMaxHeight());
            }

            var5.setLayoutParams(var6);
         }

         this.getPopupContentView().setLayoutParams(var3);
         var5.setLayoutParams(var6);
         this.getPopupContentView().post(new Runnable(this) {
            final PartShadowPopupView this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void run() {
               this.this$0.initAndStartAnimation();
               this.this$0.getPopupImplView().setVisibility(0);
            }
         });
         this.attachPopupContainer.setOnLongClickListener(new OnLongClickListener(this) {
            final PartShadowPopupView this$0;

            {
               this.this$0 = var1;
            }

            public boolean onLongClick(View var1) {
               if (this.this$0.popupInfo.isDismissOnTouchOutside) {
                  this.this$0.dismiss();
               }

               return false;
            }
         });
         this.attachPopupContainer.setOnClickOutsideListener(new OnClickOutsideListener(this) {
            final PartShadowPopupView this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void onClickOutside() {
               if (this.this$0.popupInfo.isDismissOnTouchOutside) {
                  this.this$0.dismiss();
               }
            }
         });
      }
   }

   protected int getInnerLayoutId() {
      return R.layout._xpopup_partshadow_popup_view;
   }

   protected PopupAnimator getPopupAnimator() {
      View var3 = this.getPopupImplView();
      int var1 = this.getAnimationDuration();
      PopupAnimation var2;
      if (this.isShowUp) {
         var2 = PopupAnimation.TranslateFromBottom;
      } else {
         var2 = PopupAnimation.TranslateFromTop;
      }

      return new TranslateAnimator(var3, var1, var2);
   }

   protected void initPopupContent() {
      if (this.attachPopupContainer.getChildCount() == 0) {
         this.addInnerContent();
      }

      if (this.popupInfo.hasShadowBg) {
         this.shadowBgAnimator.targetView = this.getPopupContentView();
      }

      this.getPopupContentView().setTranslationY((float)this.popupInfo.offsetY);
      this.getPopupImplView().setTranslationX((float)this.popupInfo.offsetX);
      this.getPopupImplView().setTranslationY(0.0F);
      this.getPopupImplView().setVisibility(4);
      XPopupUtils.applyPopupSize(
         (ViewGroup)this.getPopupContentView(), this.getMaxWidth(), this.getMaxHeight(), this.getPopupWidth(), this.getPopupHeight(), new Runnable(this) {
            final PartShadowPopupView this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void run() {
               this.this$0.doAttach();
            }
         }
      );
   }
}
