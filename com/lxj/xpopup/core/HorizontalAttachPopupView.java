package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.animator.ScrollScaleAnimator;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.util.XPopupUtils;

public class HorizontalAttachPopupView extends AttachPopupView {
   public HorizontalAttachPopupView(Context var1) {
      super(var1);
   }

   private boolean isShowLeftToTarget() {
      boolean var1;
      if ((this.isShowLeft || this.popupInfo.popupPosition == PopupPosition.Left) && this.popupInfo.popupPosition != PopupPosition.Right) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public void doAttach() {
      boolean var8 = XPopupUtils.isLayoutRtl(this.getContext());
      int var4 = this.getPopupContentView().getMeasuredWidth();
      int var5 = this.getPopupContentView().getMeasuredHeight();
      PointF var9 = this.popupInfo.touchPoint;
      boolean var6 = true;
      boolean var7 = true;
      float var2;
      float var11;
      if (var9 != null) {
         if (XPopup.longClickPoint != null) {
            this.popupInfo.touchPoint = XPopup.longClickPoint;
         }

         if (this.popupInfo.touchPoint.x > (float)(XPopupUtils.getWindowWidth(this.getContext()) / 2)) {
            var6 = var7;
         } else {
            var6 = false;
         }

         this.isShowLeft = var6;
         if (var8) {
            if (this.isShowLeft) {
               var11 = (float)XPopupUtils.getWindowWidth(this.getContext()) - this.popupInfo.touchPoint.x + (float)this.defaultOffsetX;
            } else {
               var11 = (float)XPopupUtils.getWindowWidth(this.getContext())
                  - this.popupInfo.touchPoint.x
                  - (float)this.getPopupContentView().getMeasuredWidth()
                  - (float)this.defaultOffsetX;
            }

            var11 = -var11;
         } else if (this.isShowLeftToTarget()) {
            var11 = this.popupInfo.touchPoint.x - (float)var4 - (float)this.defaultOffsetX;
         } else {
            var11 = this.popupInfo.touchPoint.x + (float)this.defaultOffsetX;
         }

         float var3 = this.popupInfo.touchPoint.y - (float)var5 * 0.5F + (float)this.defaultOffsetY;
         var2 = var11;
         var11 = var3;
      } else {
         int[] var15 = new int[2];
         this.popupInfo.getAtView().getLocationOnScreen(var15);
         Rect var16 = new Rect(
            var15[0], var15[1], var15[0] + this.popupInfo.getAtView().getMeasuredWidth(), var15[1] + this.popupInfo.getAtView().getMeasuredHeight()
         );
         if ((var16.left + var16.right) / 2 <= XPopupUtils.getWindowWidth(this.getContext()) / 2) {
            var6 = false;
         }

         this.isShowLeft = var6;
         if (var8) {
            if (this.isShowLeft) {
               var4 = XPopupUtils.getWindowWidth(this.getContext()) - var16.left + this.defaultOffsetX;
            } else {
               var4 = XPopupUtils.getWindowWidth(this.getContext()) - var16.right - this.getPopupContentView().getMeasuredWidth() - this.defaultOffsetX;
            }

            var4 = -var4;
         } else if (this.isShowLeftToTarget()) {
            var4 = var16.left - var4 - this.defaultOffsetX;
         } else {
            var4 = var16.right + this.defaultOffsetX;
         }

         var2 = (float)var4;
         var11 = (float)(var16.top + (var16.height() - var5) / 2 + this.defaultOffsetY);
      }

      this.getPopupContentView().setTranslationX(var2);
      this.getPopupContentView().setTranslationY(var11);
      this.initAndStartAnimation();
   }

   @Override
   protected PopupAnimator getPopupAnimator() {
      ScrollScaleAnimator var1;
      if (this.isShowLeftToTarget()) {
         var1 = new ScrollScaleAnimator(this.getPopupContentView(), this.getAnimationDuration(), PopupAnimation.ScrollAlphaFromRight);
      } else {
         var1 = new ScrollScaleAnimator(this.getPopupContentView(), this.getAnimationDuration(), PopupAnimation.ScrollAlphaFromLeft);
      }

      var1.isOnlyScaleX = true;
      return var1;
   }

   @Override
   protected void initPopupContent() {
      super.initPopupContent();
      this.defaultOffsetY = this.popupInfo.offsetY;
      int var1;
      if (this.popupInfo.offsetX == 0) {
         var1 = XPopupUtils.dp2px(this.getContext(), 2.0F);
      } else {
         var1 = this.popupInfo.offsetX;
      }

      this.defaultOffsetX = var1;
   }
}
