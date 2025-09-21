package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable.ConstantState;
import android.os.Build.VERSION;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import com.lxj.xpopup.R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.animator.ScrollScaleAnimator;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.util.XPopupUtils;

public abstract class AttachPopupView extends BasePopupView {
   protected FrameLayout attachPopupContainer;
   float centerY;
   protected int defaultOffsetX;
   protected int defaultOffsetY = 0;
   public boolean isShowLeft;
   public boolean isShowUp;
   float maxY;
   int overflow;
   float translationX;
   float translationY;

   public AttachPopupView(Context var1) {
      super(var1);
      this.defaultOffsetX = 0;
      this.translationX = 0.0F;
      this.translationY = 0.0F;
      this.maxY = (float)XPopupUtils.getAppHeight(this.getContext());
      this.overflow = XPopupUtils.dp2px(this.getContext(), 10.0F);
      this.centerY = 0.0F;
      this.attachPopupContainer = (FrameLayout)this.findViewById(R.id.attachPopupContainer);
   }

   protected void addInnerContent() {
      View var1 = LayoutInflater.from(this.getContext()).inflate(this.getImplLayoutId(), this.attachPopupContainer, false);
      this.attachPopupContainer.addView(var1);
   }

   protected void applyBg() {
      if (!this.isCreated) {
         if (VERSION.SDK_INT >= 21) {
            if (this.getPopupImplView().getBackground() != null) {
               ConstantState var1 = this.getPopupImplView().getBackground().getConstantState();
               if (var1 != null) {
                  Drawable var2 = var1.newDrawable(this.getResources());
                  this.attachPopupContainer.setBackground(var2);
                  this.getPopupImplView().setBackground(null);
               }
            }

            this.attachPopupContainer.setElevation((float)XPopupUtils.dp2px(this.getContext(), 20.0F));
         } else if (this.getPopupImplView().getBackground() != null) {
            ConstantState var3 = this.getPopupImplView().getBackground().getConstantState();
            if (var3 != null) {
               Drawable var4 = var3.newDrawable(this.getResources());
               this.attachPopupContainer.setBackground(var4);
               this.getPopupImplView().setBackground(null);
            }
         }
      }
   }

   public void doAttach() {
      this.maxY = (float)(XPopupUtils.getAppHeight(this.getContext()) - this.overflow);
      boolean var7 = XPopupUtils.isLayoutRtl(this.getContext());
      if (this.popupInfo != null) {
         PointF var8 = this.popupInfo.touchPoint;
         boolean var5 = true;
         boolean var6 = true;
         if (var8 != null) {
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
               boolean var4;
               if (this.popupInfo.touchPoint.y > (float)(XPopupUtils.getScreenHeight(this.getContext()) / 2)) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               this.isShowUp = var4;
            } else {
               this.isShowUp = false;
            }

            boolean var21;
            if (this.popupInfo.touchPoint.x < (float)(XPopupUtils.getWindowWidth(this.getContext()) / 2)) {
               var21 = var6;
            } else {
               var21 = false;
            }

            this.isShowLeft = var21;
            LayoutParams var24 = this.getPopupContentView().getLayoutParams();
            float var1;
            if (this.isShowUpToTarget()) {
               var1 = this.popupInfo.touchPoint.y - (float)XPopupUtils.getStatusBarHeight();
               var2 = this.overflow;
            } else {
               var1 = (float)XPopupUtils.getScreenHeight(this.getContext()) - this.popupInfo.touchPoint.y;
               var2 = this.overflow;
            }

            var2 = (int)(var1 - (float)var2);
            if (this.isShowLeft) {
               var1 = (float)XPopupUtils.getWindowWidth(this.getContext()) - this.popupInfo.touchPoint.x;
            } else {
               var1 = this.popupInfo.touchPoint.x;
            }

            int var3 = (int)(var1 - (float)this.overflow);
            if (this.getPopupContentView().getMeasuredHeight() > var2) {
               var24.height = var2;
            }

            if (this.getPopupContentView().getMeasuredWidth() > var3) {
               var24.width = Math.max(var3, this.getPopupWidth());
            }

            this.getPopupContentView().setLayoutParams(var24);
            this.getPopupContentView()
               .post(
                  new Runnable(this, var7) {
                     final AttachPopupView this$0;
                     final boolean val$isRTL;

                     {
                        this.this$0 = var1;
                        this.val$isRTL = var2;
                     }

                     @Override
                     public void run() {
                        if (this.val$isRTL) {
                           AttachPopupView var2 = this.this$0;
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
                           AttachPopupView var4 = this.this$0;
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
                                 AttachPopupView var5 = this.this$0;
                                 var5.translationX = var5.translationX + (float)this.this$0.getPopupContentView().getMeasuredWidth() / 2.0F;
                              } else {
                                 AttachPopupView var6 = this.this$0;
                                 var6.translationX = var6.translationX - (float)this.this$0.getPopupContentView().getMeasuredWidth() / 2.0F;
                              }
                           } else if (this.val$isRTL) {
                              AttachPopupView var7 = this.this$0;
                              var7.translationX = var7.translationX - (float)this.this$0.getPopupContentView().getMeasuredWidth() / 2.0F;
                           } else {
                              AttachPopupView var8 = this.this$0;
                              var8.translationX = var8.translationX + (float)this.this$0.getPopupContentView().getMeasuredWidth() / 2.0F;
                           }
                        }

                        if (this.this$0.isShowUpToTarget()) {
                           AttachPopupView var9 = this.this$0;
                           var9.translationY = var9.popupInfo.touchPoint.y
                              - (float)this.this$0.getPopupContentView().getMeasuredHeight()
                              - (float)this.this$0.defaultOffsetY;
                        } else {
                           AttachPopupView var10 = this.this$0;
                           var10.translationY = var10.popupInfo.touchPoint.y + (float)this.this$0.defaultOffsetY;
                        }

                        this.this$0.getPopupContentView().setTranslationX(this.this$0.translationX);
                        this.this$0.getPopupContentView().setTranslationY(this.this$0.translationY);
                        this.this$0.initAndStartAnimation();
                     }
                  }
               );
         } else {
            int[] var25 = new int[2];
            this.popupInfo.getAtView().getLocationOnScreen(var25);
            Rect var9 = new Rect(
               var25[0], var25[1], var25[0] + this.popupInfo.getAtView().getMeasuredWidth(), var25[1] + this.popupInfo.getAtView().getMeasuredHeight()
            );
            int var18 = (var9.left + var9.right) / 2;
            boolean var13;
            if ((float)(var9.bottom + this.getPopupContentView().getMeasuredHeight()) > this.maxY) {
               var13 = 1;
            } else {
               var13 = 0;
            }

            this.centerY = (float)((var9.top + var9.bottom) / 2);
            if (var13) {
               var13 = var9.top - XPopupUtils.getStatusBarHeight() - this.overflow;
               if (this.getPopupContentView().getMeasuredHeight() > var13) {
                  boolean var22;
                  if ((float)var13 > this.maxY - (float)var9.bottom) {
                     var22 = true;
                  } else {
                     var22 = false;
                  }

                  this.isShowUp = var22;
               } else {
                  this.isShowUp = true;
               }
            } else {
               this.isShowUp = false;
            }

            boolean var23;
            if (var18 < XPopupUtils.getWindowWidth(this.getContext()) / 2) {
               var23 = var5;
            } else {
               var23 = false;
            }

            this.isShowLeft = var23;
            LayoutParams var26 = this.getPopupContentView().getLayoutParams();
            if (this.isShowUpToTarget()) {
               var18 = var9.top - XPopupUtils.getStatusBarHeight();
               var13 = this.overflow;
            } else {
               var18 = XPopupUtils.getScreenHeight(this.getContext()) - var9.bottom;
               var13 = this.overflow;
            }

            var18 -= var13;
            if (this.isShowLeft) {
               var13 = XPopupUtils.getWindowWidth(this.getContext()) - var9.left;
            } else {
               var13 = var9.right;
            }

            var13 -= this.overflow;
            if (this.getPopupContentView().getMeasuredHeight() > var18) {
               var26.height = var18;
            }

            if (this.getPopupContentView().getMeasuredWidth() > var13) {
               var26.width = Math.max(var13, this.getPopupWidth());
            }

            this.getPopupContentView().setLayoutParams(var26);
            this.getPopupContentView()
               .post(
                  new Runnable(this, var7, var9) {
                     final AttachPopupView this$0;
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
                           AttachPopupView var2 = this.this$0;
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
                           AttachPopupView var4 = this.this$0;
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
                                 AttachPopupView var5 = this.this$0;
                                 var5.translationX = var5.translationX
                                    - (float)(this.val$rect.width() - this.this$0.getPopupContentView().getMeasuredWidth()) / 2.0F;
                              } else {
                                 AttachPopupView var6 = this.this$0;
                                 var6.translationX = var6.translationX
                                    + (float)(this.val$rect.width() - this.this$0.getPopupContentView().getMeasuredWidth()) / 2.0F;
                              }
                           } else if (this.val$isRTL) {
                              AttachPopupView var7 = this.this$0;
                              var7.translationX = var7.translationX
                                 + (float)(this.val$rect.width() - this.this$0.getPopupContentView().getMeasuredWidth()) / 2.0F;
                           } else {
                              AttachPopupView var8 = this.this$0;
                              var8.translationX = var8.translationX
                                 - (float)(this.val$rect.width() - this.this$0.getPopupContentView().getMeasuredWidth()) / 2.0F;
                           }
                        }

                        if (this.this$0.isShowUpToTarget()) {
                           this.this$0.translationY = (float)(
                              this.val$rect.top - this.this$0.getPopupContentView().getMeasuredHeight() - this.this$0.defaultOffsetY
                           );
                        } else {
                           this.this$0.translationY = (float)(this.val$rect.bottom + this.this$0.defaultOffsetY);
                        }

                        this.this$0.getPopupContentView().setTranslationX(this.this$0.translationX);
                        this.this$0.getPopupContentView().setTranslationY(this.this$0.translationY);
                        this.this$0.initAndStartAnimation();
                     }
                  }
               );
         }
      }
   }

   protected int getInnerLayoutId() {
      return R.layout._xpopup_attach_popup_view;
   }

   protected PopupAnimator getPopupAnimator() {
      ScrollScaleAnimator var5;
      if (this.isShowUpToTarget()) {
         View var3 = this.getPopupContentView();
         int var1 = this.getAnimationDuration();
         PopupAnimation var2;
         if (this.isShowLeft) {
            var2 = PopupAnimation.ScrollAlphaFromLeftBottom;
         } else {
            var2 = PopupAnimation.ScrollAlphaFromRightBottom;
         }

         var5 = new ScrollScaleAnimator(var3, var1, var2);
      } else {
         View var7 = this.getPopupContentView();
         int var4 = this.getAnimationDuration();
         PopupAnimation var6;
         if (this.isShowLeft) {
            var6 = PopupAnimation.ScrollAlphaFromLeftTop;
         } else {
            var6 = PopupAnimation.ScrollAlphaFromRightTop;
         }

         var5 = new ScrollScaleAnimator(var7, var4, var6);
      }

      return var5;
   }

   protected void initAndStartAnimation() {
      this.initAnimator();
      this.doShowAnimation();
      this.doAfterShow();
   }

   protected void initPopupContent() {
      super.initPopupContent();
      if (this.attachPopupContainer.getChildCount() == 0) {
         this.addInnerContent();
      }

      if (this.popupInfo.getAtView() == null && this.popupInfo.touchPoint == null) {
         throw new IllegalArgumentException("atView() or watchView() must be called for AttachPopupView before show()！");
      } else {
         int var1;
         if (this.popupInfo.offsetY == 0) {
            var1 = XPopupUtils.dp2px(this.getContext(), 2.0F);
         } else {
            var1 = this.popupInfo.offsetY;
         }

         this.defaultOffsetY = var1;
         this.defaultOffsetX = this.popupInfo.offsetX;
         this.attachPopupContainer.setTranslationX((float)this.popupInfo.offsetX);
         this.attachPopupContainer.setTranslationY((float)this.popupInfo.offsetY);
         this.applyBg();
         XPopupUtils.applyPopupSize(
            (ViewGroup)this.getPopupContentView(), this.getMaxWidth(), this.getMaxHeight(), this.getPopupWidth(), this.getPopupHeight(), new Runnable(this) {
               final AttachPopupView this$0;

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
      boolean var1 = true;
      boolean var2 = true;
      if (var3) {
         if (this.centerY > (float)(XPopupUtils.getAppHeight(this.getContext()) / 2)) {
            var1 = var2;
         } else {
            var1 = false;
         }

         return var1;
      } else {
         if (!this.isShowUp && this.popupInfo.popupPosition != PopupPosition.Top || this.popupInfo.popupPosition == PopupPosition.Bottom) {
            var1 = false;
         }

         return var1;
      }
   }
}
