package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.lxj.xpopup.R;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.animator.ScaleAlphaAnimator;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.util.XPopupUtils;

public class PositionPopupView extends BasePopupView {
   FrameLayout positionPopupContainer = (FrameLayout)this.findViewById(R.id.positionPopupContainer);

   public PositionPopupView(Context var1) {
      super(var1);
      View var2 = LayoutInflater.from(this.getContext()).inflate(this.getImplLayoutId(), this.positionPopupContainer, false);
      this.positionPopupContainer.addView(var2);
   }

   protected int getInnerLayoutId() {
      return R.layout._xpopup_position_popup_view;
   }

   protected PopupAnimator getPopupAnimator() {
      return new ScaleAlphaAnimator(this.getPopupContentView(), this.getAnimationDuration(), PopupAnimation.ScaleAlphaFromCenter);
   }

   protected void initAndStartAnimation() {
      this.initAnimator();
      this.doShowAnimation();
      this.doAfterShow();
   }

   protected void initPopupContent() {
      super.initPopupContent();
      XPopupUtils.applyPopupSize(
         (ViewGroup)this.getPopupContentView(), this.getMaxWidth(), this.getMaxHeight(), this.getPopupWidth(), this.getPopupHeight(), new Runnable(this) {
            final PositionPopupView this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void run() {
               if (this.this$0.popupInfo != null) {
                  if (this.this$0.popupInfo.isCenterHorizontal) {
                     int var2;
                     if (!XPopupUtils.isLayoutRtl(this.this$0.getContext())) {
                        var2 = XPopupUtils.getWindowWidth(this.this$0.getContext()) - this.this$0.positionPopupContainer.getMeasuredWidth();
                     } else {
                        var2 = -(XPopupUtils.getWindowWidth(this.this$0.getContext()) - this.this$0.positionPopupContainer.getMeasuredWidth());
                     }

                     float var1 = (float)var2 / 2.0F;
                     this.this$0.positionPopupContainer.setTranslationX(var1);
                  } else {
                     this.this$0.positionPopupContainer.setTranslationX((float)this.this$0.popupInfo.offsetX);
                  }

                  this.this$0.positionPopupContainer.setTranslationY((float)this.this$0.popupInfo.offsetY);
                  this.this$0.initAndStartAnimation();
               }
            }
         }
      );
   }
}
