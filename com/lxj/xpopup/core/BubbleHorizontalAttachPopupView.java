package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.util.XPopupUtils;
import com.lxj.xpopup.widget.BubbleLayout;

public class BubbleHorizontalAttachPopupView extends BubbleAttachPopupView {
   public BubbleHorizontalAttachPopupView(Context var1) {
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
      boolean var7 = false;
      boolean var6 = false;
      float var2;
      float var11;
      if (var9 != null) {
         if (XPopup.longClickPoint != null) {
            this.popupInfo.touchPoint = XPopup.longClickPoint;
         }

         if (this.popupInfo.touchPoint.x > (float)(XPopupUtils.getWindowWidth(this.getContext()) / 2)) {
            var6 = true;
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

         float var3 = this.popupInfo.touchPoint.y - (float)var5 * 0.5F;
         var4 = this.defaultOffsetY;
         var2 = var11;
         var11 = var3;
      } else {
         int[] var17 = new int[2];
         this.popupInfo.getAtView().getLocationOnScreen(var17);
         Rect var18 = new Rect(
            var17[0], var17[1], var17[0] + this.popupInfo.getAtView().getMeasuredWidth(), var17[1] + this.popupInfo.getAtView().getMeasuredHeight()
         );
         var6 = var7;
         if ((var18.left + var18.right) / 2 > XPopupUtils.getWindowWidth(this.getContext()) / 2) {
            var6 = true;
         }

         this.isShowLeft = var6;
         if (var8) {
            if (this.isShowLeft) {
               var4 = XPopupUtils.getWindowWidth(this.getContext()) - var18.left + this.defaultOffsetX;
            } else {
               var4 = XPopupUtils.getWindowWidth(this.getContext()) - var18.right - this.getPopupContentView().getMeasuredWidth() - this.defaultOffsetX;
            }

            var4 = -var4;
         } else if (this.isShowLeftToTarget()) {
            var4 = var18.left - var4 - this.defaultOffsetX;
         } else {
            var4 = var18.right + this.defaultOffsetX;
         }

         var2 = (float)var4;
         var11 = (float)var18.top + (float)(var18.height() - var5) / 2.0F;
         var4 = this.defaultOffsetY;
      }

      float var12 = (float)var4;
      if (this.isShowLeftToTarget()) {
         this.bubbleContainer.setLook(BubbleLayout.Look.RIGHT);
      } else {
         this.bubbleContainer.setLook(BubbleLayout.Look.LEFT);
      }

      this.bubbleContainer.setLookPositionCenter(true);
      this.bubbleContainer.invalidate();
      this.getPopupContentView().setTranslationX(var2);
      this.getPopupContentView().setTranslationY(var11 + var12);
      this.initAndStartAnimation();
   }

   @Override
   protected void initPopupContent() {
      this.bubbleContainer.setLook(BubbleLayout.Look.LEFT);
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
