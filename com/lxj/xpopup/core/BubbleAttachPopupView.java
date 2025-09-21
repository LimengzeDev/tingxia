package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import com.lxj.xpopup.R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.animator.ScaleAlphaAnimator;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.util.XPopupUtils;
import com.lxj.xpopup.widget.BubbleLayout;

public abstract class BubbleAttachPopupView extends BasePopupView {
   protected BubbleLayout bubbleContainer;
   float centerY;
   protected int defaultOffsetX;
   protected int defaultOffsetY = 0;
   public boolean isShowLeft;
   public boolean isShowUp;
   float maxY;
   int overflow;
   float translationX;
   float translationY;

   public BubbleAttachPopupView(Context var1) {
      super(var1);
      this.defaultOffsetX = 0;
      this.translationX = 0.0F;
      this.translationY = 0.0F;
      this.maxY = (float)XPopupUtils.getAppHeight(this.getContext());
      this.overflow = XPopupUtils.dp2px(this.getContext(), 10.0F);
      this.centerY = 0.0F;
      this.bubbleContainer = (BubbleLayout)this.findViewById(R.id.bubbleContainer);
   }

   protected void addInnerContent() {
      View var1 = LayoutInflater.from(this.getContext()).inflate(this.getImplLayoutId(), this.bubbleContainer, false);
      this.bubbleContainer.addView(var1);
   }

   public void doAttach() {
      this.maxY = (float)(XPopupUtils.getAppHeight(this.getContext()) - this.overflow);
      boolean var6 = XPopupUtils.isLayoutRtl(this.getContext());
      PointF var7 = this.popupInfo.touchPoint;
      boolean var4 = true;
      boolean var5 = true;
      if (var7 != null) {
         if (XPopup.longClickPoint != null) {
            this.popupInfo.touchPoint = XPopup.longClickPoint;
         }

         this.centerY = this.popupInfo.touchPoint.y;
         boolean var2;
         if (this.popupInfo.touchPoint.y + (float)this.getPopupContentView().getMeasuredHeight() > this.maxY) {
            var2 = 1;
         } else {
            var2 = 0;
         }

         if (var2) {
            if (this.popupInfo.touchPoint.y > (float)(XPopupUtils.getScreenHeight(this.getContext()) / 2)) {
               var4 = true;
            } else {
               var4 = false;
            }

            this.isShowUp = var4;
         } else {
            this.isShowUp = false;
         }

         if (this.popupInfo.touchPoint.x < (float)(XPopupUtils.getWindowWidth(this.getContext()) / 2)) {
            var4 = var5;
         } else {
            var4 = false;
         }

         this.isShowLeft = var4;
         LayoutParams var21 = this.getPopupContentView().getLayoutParams();
         float var1;
         if (this.isShowUpToTarget()) {
            var1 = this.popupInfo.touchPoint.y - (float)XPopupUtils.getStatusBarHeight();
            var2 = this.overflow;
         } else {
            var1 = (float)XPopupUtils.getScreenHeight(this.getContext()) - this.popupInfo.touchPoint.y;
            var2 = this.overflow;
         }

         int var3 = (int)(var1 - (float)var2);
         if (this.isShowLeft) {
            var1 = (float)XPopupUtils.getWindowWidth(this.getContext()) - this.popupInfo.touchPoint.x;
         } else {
            var1 = this.popupInfo.touchPoint.x;
         }

         var2 = (int)(var1 - (float)this.overflow);
         if (this.getPopupContentView().getMeasuredHeight() > var3) {
            var21.height = var3;
         }

         if (this.getPopupContentView().getMeasuredWidth() > var2) {
            var21.width = var2;
         }

         this.getPopupContentView().setLayoutParams(var21);
         this.getPopupContentView()
            .post(
               new Runnable(this, var6) {
                  final BubbleAttachPopupView this$0;
                  final boolean val$isRTL;

                  {
                     this.this$0 = var1;
                     this.val$isRTL = var2;
                  }

                  @Override
                  public void run() {
                     if (this.val$isRTL) {
                        BubbleAttachPopupView var2 = this.this$0;
                        float var1;
                        if (var2.isShowLeft) {
                           var1 = (float)XPopupUtils.getWindowWidth(this.this$0.getContext())
                              - this.this$0.popupInfo.touchPoint.x
                              - (float)this.this$0.getPopupContentView().getMeasuredWidth()
                              - (float)this.this$0.defaultOffsetX;
                        } else {
                           var1 = (float)XPopupUtils.getWindowWidth(this.this$0.getContext())
                              - this.this$0.popupInfo.touchPoint.x
                              + (float)this.this$0.defaultOffsetX;
                        }

                        var2.translationX = -var1;
                     } else {
                        BubbleAttachPopupView var4 = this.this$0;
                        float var3;
                        if (var4.isShowLeft) {
                           var3 = this.this$0.popupInfo.touchPoint.x + (float)this.this$0.defaultOffsetX;
                        } else {
                           var3 = this.this$0.popupInfo.touchPoint.x
                              - (float)this.this$0.getPopupContentView().getMeasuredWidth()
                              - (float)this.this$0.defaultOffsetX;
                        }

                        var4.translationX = var3;
                     }

                     if (this.this$0.popupInfo.isCenterHorizontal) {
                        if (this.this$0.isShowLeft) {
                           if (this.val$isRTL) {
                              BubbleAttachPopupView var5 = this.this$0;
                              var5.translationX = var5.translationX + (float)this.this$0.getPopupContentView().getMeasuredWidth() / 2.0F;
                           } else {
                              BubbleAttachPopupView var6 = this.this$0;
                              var6.translationX = var6.translationX - (float)this.this$0.getPopupContentView().getMeasuredWidth() / 2.0F;
                           }
                        } else if (this.val$isRTL) {
                           BubbleAttachPopupView var7 = this.this$0;
                           var7.translationX = var7.translationX - (float)this.this$0.getPopupContentView().getMeasuredWidth() / 2.0F;
                        } else {
                           BubbleAttachPopupView var8 = this.this$0;
                           var8.translationX = var8.translationX + (float)this.this$0.getPopupContentView().getMeasuredWidth() / 2.0F;
                        }
                     }

                     if (this.this$0.isShowUpToTarget()) {
                        BubbleAttachPopupView var9 = this.this$0;
                        var9.translationY = var9.popupInfo.touchPoint.y
                           - (float)this.this$0.getPopupContentView().getMeasuredHeight()
                           - (float)this.this$0.defaultOffsetY;
                     } else {
                        BubbleAttachPopupView var10 = this.this$0;
                        var10.translationY = var10.popupInfo.touchPoint.y + (float)this.this$0.defaultOffsetY;
                     }

                     if (this.this$0.isShowUpToTarget()) {
                        this.this$0.bubbleContainer.setLook(BubbleLayout.Look.BOTTOM);
                     } else {
                        this.this$0.bubbleContainer.setLook(BubbleLayout.Look.TOP);
                     }

                     if (this.this$0.popupInfo.isCenterHorizontal) {
                        this.this$0.bubbleContainer.setLookPositionCenter(true);
                     } else if (this.this$0.isShowLeft) {
                        this.this$0.bubbleContainer.setLookPosition(XPopupUtils.dp2px(this.this$0.getContext(), 1.0F));
                     } else {
                        this.this$0
                           .bubbleContainer
                           .setLookPosition(this.this$0.bubbleContainer.getMeasuredWidth() - XPopupUtils.dp2px(this.this$0.getContext(), 1.0F));
                     }

                     this.this$0.bubbleContainer.invalidate();
                     this.this$0.getPopupContentView().setTranslationX(this.this$0.translationX);
                     this.this$0.getPopupContentView().setTranslationY(this.this$0.translationY);
                     this.this$0.initAndStartAnimation();
                  }
               }
            );
      } else {
         int[] var22 = new int[2];
         this.popupInfo.getAtView().getLocationOnScreen(var22);
         Rect var23 = new Rect(
            var22[0], var22[1], var22[0] + this.popupInfo.getAtView().getMeasuredWidth(), var22[1] + this.popupInfo.getAtView().getMeasuredHeight()
         );
         int var16 = (var23.left + var23.right) / 2;
         boolean var12;
         if ((float)(var23.bottom + this.getPopupContentView().getMeasuredHeight()) > this.maxY) {
            var12 = 1;
         } else {
            var12 = 0;
         }

         this.centerY = (float)((var23.top + var23.bottom) / 2);
         if (var12) {
            this.isShowUp = true;
         } else {
            this.isShowUp = false;
         }

         if (var16 >= XPopupUtils.getWindowWidth(this.getContext()) / 2) {
            var4 = false;
         }

         this.isShowLeft = var4;
         LayoutParams var8 = this.getPopupContentView().getLayoutParams();
         if (this.isShowUpToTarget()) {
            var16 = var23.top - XPopupUtils.getStatusBarHeight();
            var12 = this.overflow;
         } else {
            var16 = XPopupUtils.getScreenHeight(this.getContext()) - var23.bottom;
            var12 = this.overflow;
         }

         var16 -= var12;
         if (this.isShowLeft) {
            var12 = XPopupUtils.getWindowWidth(this.getContext()) - var23.left;
         } else {
            var12 = var23.right;
         }

         var12 -= this.overflow;
         if (this.getPopupContentView().getMeasuredHeight() > var16) {
            var8.height = var16;
         }

         if (this.getPopupContentView().getMeasuredWidth() > var12) {
            var8.width = var12;
         }

         this.getPopupContentView().setLayoutParams(var8);
         this.getPopupContentView()
            .post(
               new Runnable(this, var6, var23) {
                  final BubbleAttachPopupView this$0;
                  final boolean val$isRTL;
                  final Rect val$rect;

                  {
                     this.this$0 = var1;
                     this.val$isRTL = var2;
                     this.val$rect = var3;
                  }

                  @Override
                  public void run() {
                     if (this.val$isRTL) {
                        BubbleAttachPopupView var2 = this.this$0;
                        int var1;
                        if (var2.isShowLeft) {
                           var1 = XPopupUtils.getWindowWidth(this.this$0.getContext())
                              - this.val$rect.left
                              - this.this$0.getPopupContentView().getMeasuredWidth()
                              - this.this$0.defaultOffsetX;
                        } else {
                           var1 = XPopupUtils.getWindowWidth(this.this$0.getContext()) - this.val$rect.right + this.this$0.defaultOffsetX;
                        }

                        var2.translationX = (float)(-var1);
                     } else {
                        BubbleAttachPopupView var4 = this.this$0;
                        int var3;
                        if (var4.isShowLeft) {
                           var3 = this.val$rect.left + this.this$0.defaultOffsetX;
                        } else {
                           var3 = this.val$rect.right - this.this$0.getPopupContentView().getMeasuredWidth() - this.this$0.defaultOffsetX;
                        }

                        var4.translationX = (float)var3;
                     }

                     if (this.this$0.popupInfo.isCenterHorizontal) {
                        if (this.this$0.isShowLeft) {
                           if (this.val$isRTL) {
                              BubbleAttachPopupView var5 = this.this$0;
                              var5.translationX = var5.translationX
                                 - (float)(this.val$rect.width() - this.this$0.getPopupContentView().getMeasuredWidth()) / 2.0F;
                           } else {
                              BubbleAttachPopupView var6 = this.this$0;
                              var6.translationX = var6.translationX
                                 + (float)(this.val$rect.width() - this.this$0.getPopupContentView().getMeasuredWidth()) / 2.0F;
                           }
                        } else if (this.val$isRTL) {
                           BubbleAttachPopupView var7 = this.this$0;
                           var7.translationX = var7.translationX + (float)(this.val$rect.width() - this.this$0.getPopupContentView().getMeasuredWidth()) / 2.0F;
                        } else {
                           BubbleAttachPopupView var8 = this.this$0;
                           var8.translationX = var8.translationX - (float)(this.val$rect.width() - this.this$0.getPopupContentView().getMeasuredWidth()) / 2.0F;
                        }
                     }

                     if (this.this$0.isShowUpToTarget()) {
                        this.this$0.translationY = (float)(
                           this.val$rect.top - this.this$0.getPopupContentView().getMeasuredHeight() - this.this$0.defaultOffsetY
                        );
                     } else {
                        this.this$0.translationY = (float)(this.val$rect.bottom + this.this$0.defaultOffsetY);
                     }

                     if (this.this$0.isShowUpToTarget()) {
                        this.this$0.bubbleContainer.setLook(BubbleLayout.Look.BOTTOM);
                     } else {
                        this.this$0.bubbleContainer.setLook(BubbleLayout.Look.TOP);
                     }

                     if (this.this$0.popupInfo.isCenterHorizontal) {
                        this.this$0.bubbleContainer.setLookPositionCenter(true);
                     } else {
                        this.this$0.bubbleContainer.setLookPosition(this.val$rect.left + this.val$rect.width() / 2 - (int)this.this$0.translationX);
                     }

                     this.this$0.bubbleContainer.invalidate();
                     this.this$0.getPopupContentView().setTranslationX(this.this$0.translationX);
                     this.this$0.getPopupContentView().setTranslationY(this.this$0.translationY);
                     this.this$0.initAndStartAnimation();
                  }
               }
            );
      }
   }

   protected int getInnerLayoutId() {
      return R.layout._xpopup_bubble_attach_popup_view;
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
      if (this.bubbleContainer.getChildCount() == 0) {
         this.addInnerContent();
      }

      if (this.popupInfo.getAtView() == null && this.popupInfo.touchPoint == null) {
         throw new IllegalArgumentException("atView() or watchView() must be called for BubbleAttachPopupView before show()！");
      } else {
         if (VERSION.SDK_INT >= 21) {
            this.bubbleContainer.setElevation((float)XPopupUtils.dp2px(this.getContext(), 20.0F));
         }

         this.bubbleContainer.setShadowRadius(XPopupUtils.dp2px(this.getContext(), 3.0F));
         this.defaultOffsetY = this.popupInfo.offsetY;
         this.defaultOffsetX = this.popupInfo.offsetX;
         this.bubbleContainer.setTranslationX((float)this.popupInfo.offsetX);
         this.bubbleContainer.setTranslationY((float)this.popupInfo.offsetY);
         XPopupUtils.applyPopupSize(
            (ViewGroup)this.getPopupContentView(), this.getMaxWidth(), this.getMaxHeight(), this.getPopupWidth(), this.getPopupHeight(), new Runnable(this) {
               final BubbleAttachPopupView this$0;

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

   protected boolean isShowUpToTarget() {
      boolean var3 = this.popupInfo.positionByWindowCenter;
      boolean var2 = true;
      boolean var1 = true;
      if (var3) {
         if (!(this.centerY > (float)(XPopupUtils.getAppHeight(this.getContext()) / 2))) {
            var1 = false;
         }

         return var1;
      } else {
         if ((this.isShowUp || this.popupInfo.popupPosition == PopupPosition.Top) && this.popupInfo.popupPosition != PopupPosition.Bottom) {
            var1 = var2;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   public BubbleAttachPopupView setArrowHeight(int var1) {
      this.bubbleContainer.setLookLength(var1);
      this.bubbleContainer.invalidate();
      return this;
   }

   public BubbleAttachPopupView setArrowWidth(int var1) {
      this.bubbleContainer.setLookWidth(var1);
      this.bubbleContainer.invalidate();
      return this;
   }

   public BubbleAttachPopupView setBubbleBgColor(int var1) {
      this.bubbleContainer.setBubbleColor(var1);
      this.bubbleContainer.invalidate();
      return this;
   }

   public BubbleAttachPopupView setBubbleRadius(int var1) {
      this.bubbleContainer.setBubbleRadius(var1);
      this.bubbleContainer.invalidate();
      return this;
   }
}
