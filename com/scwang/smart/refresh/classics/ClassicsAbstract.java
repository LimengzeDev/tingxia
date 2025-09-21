package com.scwang.smart.refresh.classics;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.scwang.smart.drawable.PaintDrawable;
import com.scwang.smart.refresh.footer.classics.R;
import com.scwang.smart.refresh.layout.api.RefreshComponent;
import com.scwang.smart.refresh.layout.api.RefreshKernel;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.SpinnerStyle;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import com.scwang.smart.refresh.layout.util.SmartUtil;

public abstract class ClassicsAbstract<T extends ClassicsAbstract> extends SimpleComponent implements RefreshComponent {
   public static final int ID_IMAGE_ARROW = R.id.srl_classics_arrow;
   public static final int ID_IMAGE_PROGRESS = R.id.srl_classics_progress;
   public static final int ID_TEXT_TITLE = R.id.srl_classics_title;
   protected PaintDrawable mArrowDrawable;
   protected ImageView mArrowView;
   protected int mBackgroundColor;
   protected int mFinishDuration = 500;
   protected int mMinHeightOfContent;
   protected int mPaddingBottom;
   protected int mPaddingTop = 20;
   protected PaintDrawable mProgressDrawable;
   protected ImageView mProgressView;
   protected RefreshKernel mRefreshKernel;
   protected boolean mSetAccentColor;
   protected boolean mSetPrimaryColor;
   protected TextView mTitleText;

   public ClassicsAbstract(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mPaddingBottom = 20;
      this.mMinHeightOfContent = 0;
      this.mSpinnerStyle = SpinnerStyle.Translate;
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      ImageView var2 = this.mArrowView;
      ImageView var1 = this.mProgressView;
      var2.animate().cancel();
      var1.animate().cancel();
      Drawable var3 = this.mProgressView.getDrawable();
      if (var3 instanceof Animatable) {
         Animatable var4 = (Animatable)var3;
         if (var4.isRunning()) {
            var4.stop();
         }
      }
   }

   @Override
   public int onFinish(RefreshLayout var1, boolean var2) {
      ImageView var4 = this.mProgressView;
      Drawable var3 = var4.getDrawable();
      if (var3 instanceof Animatable) {
         Animatable var5 = (Animatable)var3;
         if (var5.isRunning()) {
            var5.stop();
         }
      } else {
         var4.animate().rotation(0.0F).setDuration(0L);
      }

      var4.setVisibility(8);
      return this.mFinishDuration;
   }

   @Override
   public void onInitialized(RefreshKernel var1, int var2, int var3) {
      this.mRefreshKernel = var1;
      var1.requestDrawBackgroundFor(this, this.mBackgroundColor);
   }

   protected void onMeasure(int var1, int var2) {
      int var3 = this.mMinHeightOfContent;
      byte var4 = 0;
      if (var3 == 0) {
         this.mPaddingTop = this.getPaddingTop();
         var3 = this.getPaddingBottom();
         this.mPaddingBottom = var3;
         if (this.mPaddingTop == 0 || var3 == 0) {
            int var6 = this.getPaddingLeft();
            int var7 = this.getPaddingRight();
            int var5 = this.mPaddingTop;
            var3 = var5;
            if (var5 == 0) {
               var3 = SmartUtil.dp2px(20.0F);
            }

            this.mPaddingTop = var3;
            var5 = this.mPaddingBottom;
            var3 = var5;
            if (var5 == 0) {
               var3 = SmartUtil.dp2px(20.0F);
            }

            this.mPaddingBottom = var3;
            this.setPadding(var6, this.mPaddingTop, var7, var3);
         }

         this.setClipToPadding(false);
      }

      if (MeasureSpec.getMode(var2) == 1073741824) {
         var3 = MeasureSpec.getSize(var2);
         int var16 = this.mMinHeightOfContent;
         if (var3 < var16) {
            var3 = (var3 - var16) / 2;
            this.setPadding(this.getPaddingLeft(), var3, this.getPaddingRight(), var3);
         } else {
            this.setPadding(this.getPaddingLeft(), 0, this.getPaddingRight(), 0);
         }
      } else {
         this.setPadding(this.getPaddingLeft(), this.mPaddingTop, this.getPaddingRight(), this.mPaddingBottom);
      }

      super.onMeasure(var1, var2);
      if (this.mMinHeightOfContent == 0) {
         for (int var8 = var4; var8 < this.getChildCount(); var8++) {
            var2 = this.getChildAt(var8).getMeasuredHeight();
            if (this.mMinHeightOfContent < var2) {
               this.mMinHeightOfContent = var2;
            }
         }
      }
   }

   @Override
   public void onReleased(RefreshLayout var1, int var2, int var3) {
      this.onStartAnimator(var1, var2, var3);
   }

   @Override
   public void onStartAnimator(RefreshLayout var1, int var2, int var3) {
      ImageView var5 = this.mProgressView;
      if (var5.getVisibility() != 0) {
         var5.setVisibility(0);
         Drawable var4 = this.mProgressView.getDrawable();
         if (var4 instanceof Animatable) {
            ((Animatable)var4).start();
         } else {
            var5.animate().rotation(36000.0F).setDuration(100000L);
         }
      }
   }

   protected T self() {
      return (T)this;
   }

   public T setAccentColor(int var1) {
      this.mSetAccentColor = true;
      this.mTitleText.setTextColor(var1);
      PaintDrawable var2 = this.mArrowDrawable;
      if (var2 != null) {
         var2.setColor(var1);
         this.mArrowView.invalidateDrawable(this.mArrowDrawable);
      }

      var2 = this.mProgressDrawable;
      if (var2 != null) {
         var2.setColor(var1);
         this.mProgressView.invalidateDrawable(this.mProgressDrawable);
      }

      return this.self();
   }

   public T setAccentColorId(int var1) {
      this.setAccentColor(ContextCompat.getColor(this.getContext(), var1));
      return this.self();
   }

   public T setArrowBitmap(Bitmap var1) {
      this.mArrowDrawable = null;
      this.mArrowView.setImageBitmap(var1);
      return this.self();
   }

   public T setArrowDrawable(Drawable var1) {
      this.mArrowDrawable = null;
      this.mArrowView.setImageDrawable(var1);
      return this.self();
   }

   public T setArrowResource(int var1) {
      this.mArrowDrawable = null;
      this.mArrowView.setImageResource(var1);
      return this.self();
   }

   public T setDrawableArrowSize(float var1) {
      ImageView var3 = this.mArrowView;
      LayoutParams var4 = var3.getLayoutParams();
      int var2 = SmartUtil.dp2px(var1);
      var4.width = var2;
      var4.height = var2;
      var3.setLayoutParams(var4);
      return this.self();
   }

   public T setDrawableArrowSizePx(int var1) {
      LayoutParams var2 = this.mArrowView.getLayoutParams();
      var2.width = var1;
      var2.height = var1;
      this.mArrowView.setLayoutParams(var2);
      return this.self();
   }

   public T setDrawableMarginRight(float var1) {
      ImageView var3 = this.mArrowView;
      ImageView var4 = this.mProgressView;
      MarginLayoutParams var5 = (MarginLayoutParams)var3.getLayoutParams();
      MarginLayoutParams var6 = (MarginLayoutParams)var4.getLayoutParams();
      int var2 = SmartUtil.dp2px(var1);
      var6.rightMargin = var2;
      var5.rightMargin = var2;
      var3.setLayoutParams(var5);
      var4.setLayoutParams(var6);
      return this.self();
   }

   public T setDrawableMarginRightPx(int var1) {
      MarginLayoutParams var3 = (MarginLayoutParams)this.mArrowView.getLayoutParams();
      MarginLayoutParams var2 = (MarginLayoutParams)this.mProgressView.getLayoutParams();
      var2.rightMargin = var1;
      var3.rightMargin = var1;
      this.mArrowView.setLayoutParams(var3);
      this.mProgressView.setLayoutParams(var2);
      return this.self();
   }

   public T setDrawableProgressSize(float var1) {
      ImageView var3 = this.mProgressView;
      LayoutParams var4 = var3.getLayoutParams();
      int var2 = SmartUtil.dp2px(var1);
      var4.width = var2;
      var4.height = var2;
      var3.setLayoutParams(var4);
      return this.self();
   }

   public T setDrawableProgressSizePx(int var1) {
      LayoutParams var2 = this.mProgressView.getLayoutParams();
      var2.width = var1;
      var2.height = var1;
      this.mProgressView.setLayoutParams(var2);
      return this.self();
   }

   public T setDrawableSize(float var1) {
      ImageView var5 = this.mArrowView;
      ImageView var4 = this.mProgressView;
      LayoutParams var3 = var5.getLayoutParams();
      LayoutParams var6 = var4.getLayoutParams();
      int var2 = SmartUtil.dp2px(var1);
      var6.width = var2;
      var3.width = var2;
      var2 = SmartUtil.dp2px(var1);
      var6.height = var2;
      var3.height = var2;
      var5.setLayoutParams(var3);
      var4.setLayoutParams(var6);
      return this.self();
   }

   public T setDrawableSizePx(int var1) {
      LayoutParams var3 = this.mArrowView.getLayoutParams();
      LayoutParams var2 = this.mProgressView.getLayoutParams();
      var2.width = var1;
      var3.width = var1;
      var2.height = var1;
      var3.height = var1;
      this.mArrowView.setLayoutParams(var3);
      this.mProgressView.setLayoutParams(var2);
      return this.self();
   }

   public T setFinishDuration(int var1) {
      this.mFinishDuration = var1;
      return this.self();
   }

   public T setPrimaryColor(int var1) {
      this.mSetPrimaryColor = true;
      this.mBackgroundColor = var1;
      RefreshKernel var2 = this.mRefreshKernel;
      if (var2 != null) {
         var2.requestDrawBackgroundFor(this, var1);
      }

      return this.self();
   }

   public T setPrimaryColorId(int var1) {
      this.setPrimaryColor(ContextCompat.getColor(this.getContext(), var1));
      return this.self();
   }

   @Override
   public void setPrimaryColors(int... var1) {
      if (var1.length > 0) {
         if (!(this.getBackground() instanceof BitmapDrawable) && !this.mSetPrimaryColor) {
            this.setPrimaryColor(var1[0]);
            this.mSetPrimaryColor = false;
         }

         if (!this.mSetAccentColor) {
            if (var1.length > 1) {
               this.setAccentColor(var1[1]);
            }

            this.mSetAccentColor = false;
         }
      }
   }

   public T setProgressBitmap(Bitmap var1) {
      this.mProgressDrawable = null;
      this.mProgressView.setImageBitmap(var1);
      return this.self();
   }

   public T setProgressDrawable(Drawable var1) {
      this.mProgressDrawable = null;
      this.mProgressView.setImageDrawable(var1);
      return this.self();
   }

   public T setProgressResource(int var1) {
      this.mProgressDrawable = null;
      this.mProgressView.setImageResource(var1);
      return this.self();
   }

   public T setSpinnerStyle(SpinnerStyle var1) {
      this.mSpinnerStyle = var1;
      return this.self();
   }

   public T setTextSizeTitle(float var1) {
      this.mTitleText.setTextSize(var1);
      RefreshKernel var2 = this.mRefreshKernel;
      if (var2 != null) {
         var2.requestRemeasureHeightFor(this);
      }

      return this.self();
   }

   public T setTextSizeTitle(int var1, float var2) {
      this.mTitleText.setTextSize(var1, var2);
      RefreshKernel var3 = this.mRefreshKernel;
      if (var3 != null) {
         var3.requestRemeasureHeightFor(this);
      }

      return this.self();
   }
}
