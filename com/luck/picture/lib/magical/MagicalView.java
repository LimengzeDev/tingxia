package com.luck.picture.lib.magical;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.transition.ChangeBounds;
import android.transition.ChangeImageTransform;
import android.transition.ChangeTransform;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.FrameLayout.LayoutParams;
import androidx.viewpager2.widget.ViewPager2;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.utils.DensityUtil;

public class MagicalView extends FrameLayout {
   private final long animationDuration;
   private final int appInScreenHeight;
   private final View backgroundView;
   private final FrameLayout contentLayout;
   private boolean isAnimating;
   private final boolean isPreviewFullScreenMode;
   private float mAlpha = 0.0F;
   private int mOriginHeight;
   private int mOriginLeft;
   private int mOriginTop;
   private int mOriginWidth;
   private final MagicalViewWrapper magicalWrapper;
   private OnMagicalViewCallback onMagicalViewCallback;
   private int realHeight;
   private int realWidth;
   private int screenHeight;
   private int screenWidth;
   private int startX;
   private int startY;
   private int targetEndLeft;
   private int targetImageHeight;
   private int targetImageTop;
   private int targetImageWidth;

   public MagicalView(Context var1) {
      this(var1, null);
   }

   public MagicalView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public MagicalView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.animationDuration = 250L;
      this.isAnimating = false;
      this.isPreviewFullScreenMode = PictureSelectionConfig.getInstance().isPreviewFullScreenMode;
      this.appInScreenHeight = DensityUtil.getRealScreenHeight(this.getContext());
      this.getScreenSize();
      View var5 = new View(var1);
      this.backgroundView = var5;
      var5.setLayoutParams(new LayoutParams(-1, -1));
      var5.setAlpha(this.mAlpha);
      this.addView(var5);
      FrameLayout var4 = new FrameLayout(var1);
      this.contentLayout = var4;
      var4.setLayoutParams(new LayoutParams(-1, -1));
      this.addView(var4);
      this.magicalWrapper = new MagicalViewWrapper(var4);
   }

   private void backToMinWithTransition() {
      this.contentLayout
         .post(
            new Runnable(this) {
               final MagicalView this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void run() {
                  TransitionManager.beginDelayedTransition(
                     (ViewGroup)this.this$0.contentLayout.getParent(),
                     new TransitionSet()
                        .setDuration(250L)
                        .addTransition(new ChangeBounds())
                        .addTransition(new ChangeTransform())
                        .addTransition(new ChangeImageTransform())
                  );
                  this.this$0.beginBackToMin(true);
                  this.this$0.contentLayout.setTranslationX(0.0F);
                  this.this$0.contentLayout.setTranslationY(0.0F);
                  this.this$0.magicalWrapper.setWidth((float)this.this$0.mOriginWidth);
                  this.this$0.magicalWrapper.setHeight((float)this.this$0.mOriginHeight);
                  this.this$0.magicalWrapper.setMarginTop(this.this$0.mOriginTop);
                  this.this$0.magicalWrapper.setMarginLeft(this.this$0.mOriginLeft);
                  this.this$0.changeBackgroundViewAlpha(true);
               }
            }
         );
   }

   private void backToMinWithoutView() {
      this.contentLayout.animate().alpha(0.0F).setDuration(250L).setListener(new AnimatorListenerAdapter(this) {
         final MagicalView this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animator var1) {
            if (this.this$0.onMagicalViewCallback != null) {
               this.this$0.onMagicalViewCallback.onMagicalViewFinish();
            }
         }
      }).start();
      this.backgroundView.animate().alpha(0.0F).setDuration(250L).start();
   }

   private void beginBackToMin(boolean var1) {
      if (var1) {
         this.onMagicalViewCallback.onBeginBackMinMagicalFinish(true);
      }
   }

   private void beginShow(boolean var1) {
      if (var1) {
         this.mAlpha = 1.0F;
         this.backgroundView.setAlpha(1.0F);
         this.showNormalMin((float)this.targetImageTop, (float)this.targetEndLeft, (float)this.targetImageWidth, (float)this.targetImageHeight);
         this.setShowEndParams();
      } else {
         ValueAnimator var2 = ValueAnimator.ofFloat(new float[]{0.0F, 1.0F});
         var2.addUpdateListener(
            new AnimatorUpdateListener(this) {
               final MagicalView this$0;

               {
                  this.this$0 = var1;
               }

               public void onAnimationUpdate(ValueAnimator var1) {
                  float var2 = (Float)var1.getAnimatedValue();
                  MagicalView var3 = this.this$0;
                  var3.showNormalMin(
                     var2,
                     (float)var3.mOriginTop,
                     (float)this.this$0.targetImageTop,
                     (float)this.this$0.mOriginLeft,
                     (float)this.this$0.targetEndLeft,
                     (float)this.this$0.mOriginWidth,
                     (float)this.this$0.targetImageWidth,
                     (float)this.this$0.mOriginHeight,
                     (float)this.this$0.targetImageHeight
                  );
               }
            }
         );
         var2.addListener(new AnimatorListenerAdapter(this) {
            final MagicalView this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationEnd(Animator var1) {
               this.this$0.setShowEndParams();
            }
         });
         var2.setDuration(250L).start();
         this.changeBackgroundViewAlpha(false);
      }
   }

   private void changeBackgroundViewAlpha(boolean var1) {
      float var2;
      if (var1) {
         var2 = 0.0F;
      } else {
         var2 = 1.0F;
      }

      ValueAnimator var3 = ValueAnimator.ofFloat(new float[]{this.mAlpha, var2});
      var3.addUpdateListener(new AnimatorUpdateListener(this) {
         final MagicalView this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationUpdate(ValueAnimator var1) {
            this.this$0.isAnimating = true;
            this.this$0.mAlpha = (Float)var1.getAnimatedValue();
            this.this$0.backgroundView.setAlpha(this.this$0.mAlpha);
            if (this.this$0.onMagicalViewCallback != null) {
               this.this$0.onMagicalViewCallback.onBackgroundAlpha(this.this$0.mAlpha);
            }
         }
      });
      var3.addListener(new AnimatorListenerAdapter(this, var1) {
         final MagicalView this$0;
         final boolean val$isAlpha;

         {
            this.this$0 = var1;
            this.val$isAlpha = var2;
         }

         public void onAnimationEnd(Animator var1) {
            this.this$0.isAnimating = false;
            if (this.val$isAlpha && this.this$0.onMagicalViewCallback != null) {
               this.this$0.onMagicalViewCallback.onMagicalViewFinish();
            }
         }
      });
      var3.setDuration(250L);
      var3.start();
   }

   private void changeContentViewToFullscreen() {
      int var1 = this.screenHeight;
      this.targetImageHeight = var1;
      this.targetImageWidth = this.screenWidth;
      this.targetImageTop = 0;
      this.magicalWrapper.setHeight((float)var1);
      this.magicalWrapper.setWidth((float)this.screenWidth);
      this.magicalWrapper.setMarginTop(0);
      this.magicalWrapper.setMarginLeft(0);
   }

   private void getScreenSize() {
      this.screenWidth = DensityUtil.getRealScreenWidth(this.getContext());
      if (this.isPreviewFullScreenMode) {
         this.screenHeight = DensityUtil.getRealScreenHeight(this.getContext());
      } else {
         this.screenHeight = DensityUtil.getScreenHeight(this.getContext());
      }
   }

   private void setOriginParams() {
      int[] var7 = new int[2];
      this.contentLayout.getLocationOnScreen(var7);
      this.targetEndLeft = 0;
      int var3 = this.screenWidth;
      float var1 = (float)var3;
      int var4 = this.screenHeight;
      float var2 = var1 / (float)var4;
      int var6 = this.realWidth;
      var1 = (float)var6;
      int var5 = this.realHeight;
      if (var2 < var1 / (float)var5) {
         this.targetImageWidth = var3;
         var3 = (int)((float)var3 * ((float)var5 / (float)var6));
         this.targetImageHeight = var3;
         this.targetImageTop = (var4 - var3) / 2;
      } else {
         this.targetImageHeight = var4;
         var4 = (int)((float)var4 * ((float)var6 / (float)var5));
         this.targetImageWidth = var4;
         this.targetImageTop = 0;
         this.targetEndLeft = (var3 - var4) / 2;
      }

      this.magicalWrapper.setWidth((float)this.mOriginWidth);
      this.magicalWrapper.setHeight((float)this.mOriginHeight);
      this.magicalWrapper.setMarginLeft(this.mOriginLeft);
      this.magicalWrapper.setMarginTop(this.mOriginTop);
   }

   private void setShowEndParams() {
      this.isAnimating = false;
      this.changeContentViewToFullscreen();
      OnMagicalViewCallback var1 = this.onMagicalViewCallback;
      if (var1 != null) {
         var1.onBeginMagicalAnimComplete(this, false);
      }
   }

   private void showNormalMin(float var1, float var2, float var3, float var4) {
      this.showNormalMin(true, 0.0F, 0.0F, var1, 0.0F, var2, 0.0F, var3, 0.0F, var4);
   }

   private void showNormalMin(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      this.showNormalMin(false, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   private void showNormalMin(boolean var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      if (var1) {
         this.magicalWrapper.setWidth(var8);
         this.magicalWrapper.setHeight(var10);
         this.magicalWrapper.setMarginLeft((int)var6);
         this.magicalWrapper.setMarginTop((int)var4);
      } else {
         this.magicalWrapper.setWidth(var7 + (var8 - var7) * var2);
         this.magicalWrapper.setHeight(var9 + (var10 - var9) * var2);
         this.magicalWrapper.setMarginLeft((int)(var5 + (var6 - var5) * var2));
         this.magicalWrapper.setMarginTop((int)(var3 + var2 * (var4 - var3)));
      }
   }

   public void backToMin() {
      if (!this.isAnimating) {
         if (this.mOriginWidth != 0 && this.mOriginHeight != 0) {
            OnMagicalViewCallback var1 = this.onMagicalViewCallback;
            if (var1 != null) {
               var1.onBeginBackMinAnim();
            }

            this.beginBackToMin(false);
            this.backToMinWithTransition();
         } else {
            this.backToMinWithoutView();
         }
      }
   }

   public void changeRealScreenHeight(int var1, int var2, boolean var3) {
      if (!this.isPreviewFullScreenMode) {
         int var5 = this.screenWidth;
         int var6 = this.screenHeight;
         if (var5 <= var6) {
            float var4 = (float)var1 / (float)var2;
            if ((int)((float)var5 / var4) > var6) {
               this.screenHeight = this.appInScreenHeight;
               if (var3) {
                  this.magicalWrapper.setWidth((float)var5);
                  this.magicalWrapper.setHeight((float)this.screenHeight);
               }
            }
         }
      }
   }

   public boolean dispatchTouchEvent(MotionEvent var1) {
      View var4 = this.contentLayout.getChildAt(0);
      ViewPager2 var6;
      if (var4 instanceof ViewPager2) {
         var6 = (ViewPager2)var4;
      } else {
         var6 = null;
      }

      int var2 = var1.getAction();
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 == 2) {
               int var3 = (int)var1.getX();
               var2 = (int)var1.getY();
               if (Math.abs(var3 - this.startX) > Math.abs(var2 - this.startY)) {
                  if (var6 != null) {
                     var6.setUserInputEnabled(true);
                     return super.dispatchTouchEvent(var1);
                  }
               } else if (var6 != null) {
                  var6.setUserInputEnabled(this.canScrollVertically(this.startY - var2));
                  return super.dispatchTouchEvent(var1);
               }

               return super.dispatchTouchEvent(var1);
            }

            if (var2 != 3) {
               return super.dispatchTouchEvent(var1);
            }
         }

         if (var6 != null) {
            var6.setUserInputEnabled(true);
         }
      } else {
         this.startX = (int)var1.getX();
         this.startY = (int)var1.getY();
         if (var6 != null) {
            var6.setUserInputEnabled(true);
         }
      }

      return super.dispatchTouchEvent(var1);
   }

   public void resetStart() {
      this.getScreenSize();
      this.start(true);
   }

   public void resetStartNormal(int var1, int var2, boolean var3) {
      this.getScreenSize();
      this.startNormal(var1, var2, var3);
   }

   public void setBackgroundAlpha(float var1) {
      this.mAlpha = var1;
      this.backgroundView.setAlpha(var1);
   }

   public void setBackgroundColor(int var1) {
      this.backgroundView.setBackgroundColor(var1);
   }

   public void setMagicalContent(View var1) {
      this.contentLayout.addView(var1);
   }

   public void setOnMojitoViewCallback(OnMagicalViewCallback var1) {
      this.onMagicalViewCallback = var1;
   }

   public void setViewParams(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.realWidth = var5;
      this.realHeight = var6;
      this.mOriginLeft = var1;
      this.mOriginTop = var2;
      this.mOriginWidth = var3;
      this.mOriginHeight = var4;
   }

   public void start(boolean var1) {
      float var2;
      if (var1) {
         var2 = 1.0F;
         this.mAlpha = 1.0F;
      } else {
         var2 = 0.0F;
      }

      this.mAlpha = var2;
      this.backgroundView.setAlpha(var2);
      this.setVisibility(0);
      this.setOriginParams();
      this.beginShow(var1);
   }

   public void startNormal(int var1, int var2, boolean var3) {
      this.realWidth = var1;
      this.realHeight = var2;
      this.mOriginLeft = 0;
      this.mOriginTop = 0;
      this.mOriginWidth = 0;
      this.mOriginHeight = 0;
      this.setVisibility(0);
      this.setOriginParams();
      this.showNormalMin((float)this.targetImageTop, (float)this.targetEndLeft, (float)this.targetImageWidth, (float)this.targetImageHeight);
      if (var3) {
         this.mAlpha = 1.0F;
         this.backgroundView.setAlpha(1.0F);
      } else {
         this.mAlpha = 0.0F;
         this.backgroundView.setAlpha(0.0F);
         this.contentLayout.setAlpha(0.0F);
         this.contentLayout.animate().alpha(1.0F).setDuration(250L).start();
         this.backgroundView.animate().alpha(1.0F).setDuration(250L).start();
      }

      this.setShowEndParams();
   }
}
