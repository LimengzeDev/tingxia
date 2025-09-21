package com.db.chart.view;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.Animator.AnimatorListener;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.RelativeLayout.LayoutParams;
import com.db.chart.listener.OnTooltipEventListener;
import java.text.DecimalFormat;

public class Tooltip extends RelativeLayout {
   private int mBottomMargin;
   private ObjectAnimator mEnterAnimator;
   private ObjectAnimator mExitAnimator;
   private int mHeight;
   private Tooltip.Alignment mHorizontalAlignment;
   private int mLeftMargin;
   private boolean mOn;
   private int mRightMargin;
   private OnTooltipEventListener mTooltipEventListener;
   private TextView mTooltipValue;
   private int mTopMargin;
   private DecimalFormat mValueFormat;
   private Tooltip.Alignment mVerticalAlignment = Tooltip.Alignment.CENTER;
   private int mWidth;

   public Tooltip(Context var1) {
      super(var1);
      this.mHorizontalAlignment = Tooltip.Alignment.CENTER;
      this.init();
   }

   public Tooltip(Context var1, int var2) {
      super(var1);
      this.mHorizontalAlignment = Tooltip.Alignment.CENTER;
      this.init();
      View var3 = inflate(this.getContext(), var2, null);
      var3.setLayoutParams(new LayoutParams(-1, -1));
      this.addView(var3);
   }

   public Tooltip(Context var1, int var2, int var3) {
      super(var1);
      this.mHorizontalAlignment = Tooltip.Alignment.CENTER;
      this.init();
      View var4 = inflate(this.getContext(), var2, null);
      var4.setLayoutParams(new LayoutParams(-1, -1));
      this.addView(var4);
      this.mTooltipValue = (TextView)this.findViewById(var3);
   }

   private void init() {
      this.mWidth = -1;
      this.mHeight = -1;
      this.mLeftMargin = 0;
      this.mTopMargin = 0;
      this.mRightMargin = 0;
      this.mBottomMargin = 0;
      this.mOn = false;
      this.mValueFormat = new DecimalFormat();
   }

   void animateEnter() {
      this.mEnterAnimator.start();
   }

   void animateExit(Runnable var1) {
      this.mExitAnimator.addListener(new AnimatorListener(this, var1) {
         final Tooltip this$0;
         final Runnable val$endAction;

         {
            this.this$0 = var1;
            this.val$endAction = var2;
         }

         public void onAnimationCancel(Animator var1) {
         }

         public void onAnimationEnd(Animator var1) {
            this.val$endAction.run();
         }

         public void onAnimationRepeat(Animator var1) {
         }

         public void onAnimationStart(Animator var1) {
         }
      });
      this.mExitAnimator.start();
   }

   void correctPosition(int var1, int var2, int var3, int var4) {
      LayoutParams var5 = (LayoutParams)this.getLayoutParams();
      if (var5.leftMargin < var1) {
         var5.leftMargin = var1;
      }

      if (var5.topMargin < var2) {
         var5.topMargin = var2;
      }

      if (var5.leftMargin + var5.width > var3) {
         var5.leftMargin = var3 - var5.width;
      }

      if (var5.topMargin + var5.height > var4) {
         var5.topMargin = var4 - var5.height;
      }

      this.setLayoutParams(var5);
   }

   boolean hasEnterAnimation() {
      boolean var1;
      if (this.mEnterAnimator != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   boolean hasExitAnimation() {
      boolean var1;
      if (this.mExitAnimator != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   boolean on() {
      return this.mOn;
   }

   public void prepare(Rect var1, float var2) {
      int var4 = this.mWidth;
      int var3 = var4;
      if (var4 == -1) {
         var3 = var1.width();
      }

      int var5 = this.mHeight;
      var4 = var5;
      if (var5 == -1) {
         var4 = var1.height();
      }

      LayoutParams var6 = new LayoutParams(var3, var4);
      if (this.mHorizontalAlignment == Tooltip.Alignment.RIGHT_LEFT) {
         var6.leftMargin = var1.left - var3 - this.mRightMargin;
      }

      if (this.mHorizontalAlignment == Tooltip.Alignment.LEFT_LEFT) {
         var6.leftMargin = var1.left + this.mLeftMargin;
      }

      if (this.mHorizontalAlignment == Tooltip.Alignment.CENTER) {
         var6.leftMargin = var1.centerX() - var3 / 2;
      }

      if (this.mHorizontalAlignment == Tooltip.Alignment.RIGHT_RIGHT) {
         var6.leftMargin = var1.right - var3 - this.mRightMargin;
      }

      if (this.mHorizontalAlignment == Tooltip.Alignment.LEFT_RIGHT) {
         var6.leftMargin = var1.right + this.mLeftMargin;
      }

      if (this.mVerticalAlignment == Tooltip.Alignment.BOTTOM_TOP) {
         var6.topMargin = var1.top - var4 - this.mBottomMargin;
      } else if (this.mVerticalAlignment == Tooltip.Alignment.TOP_TOP) {
         var6.topMargin = var1.top + this.mTopMargin;
      } else if (this.mVerticalAlignment == Tooltip.Alignment.CENTER) {
         var6.topMargin = var1.centerY() - var4 / 2;
      } else if (this.mVerticalAlignment == Tooltip.Alignment.BOTTOM_BOTTOM) {
         var6.topMargin = var1.bottom - var4 - this.mBottomMargin;
      } else if (this.mVerticalAlignment == Tooltip.Alignment.TOP_BOTTOM) {
         var6.topMargin = var1.bottom + this.mTopMargin;
      }

      this.setLayoutParams(var6);
      TextView var7 = this.mTooltipValue;
      if (var7 != null) {
         var7.setText(this.mValueFormat.format((double)var2));
      }
   }

   public Tooltip setDimensions(int var1, int var2) {
      this.mWidth = var1;
      this.mHeight = var2;
      return this;
   }

   public ObjectAnimator setEnterAnimation(PropertyValuesHolder... var1) {
      for (PropertyValuesHolder var4 : var1) {
         if (var4.getPropertyName().equals("alpha")) {
            this.setAlpha(0.0F);
         }

         if (var4.getPropertyName().equals("rotation")) {
            this.setRotation(0.0F);
         }

         if (var4.getPropertyName().equals("rotationX")) {
            this.setRotationX(0.0F);
         }

         if (var4.getPropertyName().equals("rotationY")) {
            this.setRotationY(0.0F);
         }

         if (var4.getPropertyName().equals("translationX")) {
            this.setTranslationX(0.0F);
         }

         if (var4.getPropertyName().equals("translationY")) {
            this.setTranslationY(0.0F);
         }

         if (var4.getPropertyName().equals("scaleX")) {
            this.setScaleX(0.0F);
         }

         if (var4.getPropertyName().equals("scaleY")) {
            this.setScaleY(0.0F);
         }
      }

      ObjectAnimator var5 = ObjectAnimator.ofPropertyValuesHolder(this, var1);
      this.mEnterAnimator = var5;
      return var5;
   }

   public ObjectAnimator setExitAnimation(PropertyValuesHolder... var1) {
      ObjectAnimator var2 = ObjectAnimator.ofPropertyValuesHolder(this, var1);
      this.mExitAnimator = var2;
      return var2;
   }

   public Tooltip setHorizontalAlignment(Tooltip.Alignment var1) {
      this.mHorizontalAlignment = var1;
      return this;
   }

   public Tooltip setMargins(int var1, int var2, int var3, int var4) {
      this.mLeftMargin = var1;
      this.mTopMargin = var2;
      this.mRightMargin = var3;
      this.mBottomMargin = var4;
      return this;
   }

   void setOn(boolean var1) {
      this.mOn = var1;
   }

   public Tooltip setValueFormat(DecimalFormat var1) {
      this.mValueFormat = var1;
      return this;
   }

   public Tooltip setVerticalAlignment(Tooltip.Alignment var1) {
      this.mVerticalAlignment = var1;
      return this;
   }

   public static enum Alignment {
      BOTTOM_BOTTOM,
      BOTTOM_TOP,
      CENTER,
      LEFT_LEFT,
      LEFT_RIGHT,
      RIGHT_LEFT,
      RIGHT_RIGHT,
      TOP_BOTTOM,
      TOP_TOP;
      private static final Tooltip.Alignment[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Tooltip.Alignment var3 = new Tooltip.Alignment();
         BOTTOM_TOP = var3;
         Tooltip.Alignment var6 = new Tooltip.Alignment();
         TOP_BOTTOM = var6;
         Tooltip.Alignment var7 = new Tooltip.Alignment();
         TOP_TOP = var7;
         Tooltip.Alignment var2 = new Tooltip.Alignment();
         CENTER = var2;
         Tooltip.Alignment var8 = new Tooltip.Alignment();
         BOTTOM_BOTTOM = var8;
         Tooltip.Alignment var5 = new Tooltip.Alignment();
         LEFT_LEFT = var5;
         Tooltip.Alignment var0 = new Tooltip.Alignment();
         RIGHT_LEFT = var0;
         Tooltip.Alignment var4 = new Tooltip.Alignment();
         RIGHT_RIGHT = var4;
         Tooltip.Alignment var1 = new Tooltip.Alignment();
         LEFT_RIGHT = var1;
         $VALUES = new Tooltip.Alignment[]{var3, var6, var7, var2, var8, var5, var0, var4, var1};
      }
   }
}
