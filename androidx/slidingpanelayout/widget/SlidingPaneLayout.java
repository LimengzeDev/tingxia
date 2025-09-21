package androidx.slidingpanelayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Build.VERSION;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;

public class SlidingPaneLayout extends ViewGroup {
   private static final int DEFAULT_FADE_COLOR = -858993460;
   private static final int DEFAULT_OVERHANG_SIZE = 32;
   private static final int MIN_FLING_VELOCITY = 400;
   private static final String TAG = "SlidingPaneLayout";
   private boolean mCanSlide;
   private int mCoveredFadeColor;
   private boolean mDisplayListReflectionLoaded;
   final ViewDragHelper mDragHelper;
   private boolean mFirstLayout;
   private Method mGetDisplayList;
   private float mInitialMotionX;
   private float mInitialMotionY;
   boolean mIsUnableToDrag;
   private final int mOverhangSize;
   private SlidingPaneLayout.PanelSlideListener mPanelSlideListener;
   private int mParallaxBy;
   private float mParallaxOffset;
   final ArrayList<SlidingPaneLayout.DisableLayerRunnable> mPostedRunnables;
   boolean mPreservedOpenState;
   private Field mRecreateDisplayList;
   private Drawable mShadowDrawableLeft;
   private Drawable mShadowDrawableRight;
   float mSlideOffset;
   int mSlideRange;
   View mSlideableView;
   private int mSliderFadeColor = -858993460;
   private final Rect mTmpRect;

   public SlidingPaneLayout(Context var1) {
      this(var1, null);
   }

   public SlidingPaneLayout(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public SlidingPaneLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mFirstLayout = true;
      this.mTmpRect = new Rect();
      this.mPostedRunnables = new ArrayList<>();
      float var4 = var1.getResources().getDisplayMetrics().density;
      this.mOverhangSize = (int)(32.0F * var4 + 0.5F);
      this.setWillNotDraw(false);
      ViewCompat.setAccessibilityDelegate(this, new SlidingPaneLayout.AccessibilityDelegate(this));
      ViewCompat.setImportantForAccessibility(this, 1);
      ViewDragHelper var5 = ViewDragHelper.create(this, 0.5F, new SlidingPaneLayout.DragHelperCallback(this));
      this.mDragHelper = var5;
      var5.setMinVelocity(var4 * 400.0F);
   }

   private boolean closePane(View var1, int var2) {
      if (!this.mFirstLayout && !this.smoothSlideTo(0.0F, var2)) {
         return false;
      } else {
         this.mPreservedOpenState = false;
         return true;
      }
   }

   private void dimChildView(View var1, float var2, int var3) {
      SlidingPaneLayout.LayoutParams var5 = (SlidingPaneLayout.LayoutParams)var1.getLayoutParams();
      if (var2 > 0.0F && var3 != 0) {
         int var4 = (int)((float)((0xFF000000 & var3) >>> 24) * var2);
         if (var5.dimPaint == null) {
            var5.dimPaint = new Paint();
         }

         var5.dimPaint.setColorFilter(new PorterDuffColorFilter(var4 << 24 | var3 & 16777215, Mode.SRC_OVER));
         if (var1.getLayerType() != 2) {
            var1.setLayerType(2, var5.dimPaint);
         }

         this.invalidateChildRegion(var1);
      } else if (var1.getLayerType() != 0) {
         if (var5.dimPaint != null) {
            var5.dimPaint.setColorFilter(null);
         }

         SlidingPaneLayout.DisableLayerRunnable var6 = new SlidingPaneLayout.DisableLayerRunnable(this, var1);
         this.mPostedRunnables.add(var6);
         ViewCompat.postOnAnimation(this, var6);
      }
   }

   private boolean openPane(View var1, int var2) {
      if (!this.mFirstLayout && !this.smoothSlideTo(1.0F, var2)) {
         return false;
      } else {
         this.mPreservedOpenState = true;
         return true;
      }
   }

   private void parallaxOtherViews(float var1) {
      int var4;
      boolean var8;
      int var13;
      label40: {
         var8 = this.isLayoutRtlSupport();
         SlidingPaneLayout.LayoutParams var10 = (SlidingPaneLayout.LayoutParams)this.mSlideableView.getLayoutParams();
         boolean var9 = var10.dimWhenOffset;
         var4 = 0;
         if (var9) {
            if (var8) {
               var13 = var10.rightMargin;
            } else {
               var13 = var10.leftMargin;
            }

            if (var13 <= 0) {
               var13 = 1;
               break label40;
            }
         }

         var13 = 0;
      }

      for (int var7 = this.getChildCount(); var4 < var7; var4++) {
         View var16 = this.getChildAt(var4);
         if (var16 != this.mSlideableView) {
            float var2 = this.mParallaxOffset;
            int var6 = this.mParallaxBy;
            int var5 = (int)((1.0F - var2) * (float)var6);
            this.mParallaxOffset = var1;
            var6 = var5 - (int)((1.0F - var1) * (float)var6);
            var5 = var6;
            if (var8) {
               var5 = -var6;
            }

            var16.offsetLeftAndRight(var5);
            if (var13) {
               var2 = this.mParallaxOffset;
               if (var8) {
                  var2--;
               } else {
                  var2 = 1.0F - var2;
               }

               this.dimChildView(var16, var2, this.mCoveredFadeColor);
            }
         }
      }
   }

   private static boolean viewIsOpaque(View var0) {
      boolean var2 = var0.isOpaque();
      boolean var1 = true;
      if (var2) {
         return true;
      } else if (VERSION.SDK_INT >= 18) {
         return false;
      } else {
         Drawable var3 = var0.getBackground();
         if (var3 != null) {
            if (var3.getOpacity() != -1) {
               var1 = false;
            }

            return var1;
         } else {
            return false;
         }
      }
   }

   protected boolean canScroll(View var1, boolean var2, int var3, int var4, int var5) {
      boolean var12 = var1 instanceof ViewGroup;
      boolean var11 = true;
      if (var12) {
         ViewGroup var13 = (ViewGroup)var1;
         int var8 = var1.getScrollX();
         int var7 = var1.getScrollY();

         for (int var6 = var13.getChildCount() - 1; var6 >= 0; var6--) {
            View var14 = var13.getChildAt(var6);
            int var10 = var4 + var8;
            if (var10 >= var14.getLeft() && var10 < var14.getRight()) {
               int var9 = var5 + var7;
               if (var9 >= var14.getTop() && var9 < var14.getBottom() && this.canScroll(var14, true, var3, var10 - var14.getLeft(), var9 - var14.getTop())) {
                  return true;
               }
            }
         }
      }

      if (var2) {
         if (!this.isLayoutRtlSupport()) {
            var3 = -var3;
         }

         if (var1.canScrollHorizontally(var3)) {
            return var11;
         }
      }

      return false;
   }

   @Deprecated
   public boolean canSlide() {
      return this.mCanSlide;
   }

   protected boolean checkLayoutParams(android.view.ViewGroup.LayoutParams var1) {
      boolean var2;
      if (var1 instanceof SlidingPaneLayout.LayoutParams && super.checkLayoutParams(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean closePane() {
      return this.closePane(this.mSlideableView, 0);
   }

   public void computeScroll() {
      if (this.mDragHelper.continueSettling(true)) {
         if (!this.mCanSlide) {
            this.mDragHelper.abort();
            return;
         }

         ViewCompat.postInvalidateOnAnimation(this);
      }
   }

   void dispatchOnPanelClosed(View var1) {
      SlidingPaneLayout.PanelSlideListener var2 = this.mPanelSlideListener;
      if (var2 != null) {
         var2.onPanelClosed(var1);
      }

      this.sendAccessibilityEvent(32);
   }

   void dispatchOnPanelOpened(View var1) {
      SlidingPaneLayout.PanelSlideListener var2 = this.mPanelSlideListener;
      if (var2 != null) {
         var2.onPanelOpened(var1);
      }

      this.sendAccessibilityEvent(32);
   }

   void dispatchOnPanelSlide(View var1) {
      SlidingPaneLayout.PanelSlideListener var2 = this.mPanelSlideListener;
      if (var2 != null) {
         var2.onPanelSlide(var1, this.mSlideOffset);
      }
   }

   public void draw(Canvas var1) {
      super.draw(var1);
      Drawable var7;
      if (this.isLayoutRtlSupport()) {
         var7 = this.mShadowDrawableRight;
      } else {
         var7 = this.mShadowDrawableLeft;
      }

      View var8;
      if (this.getChildCount() > 1) {
         var8 = this.getChildAt(1);
      } else {
         var8 = null;
      }

      if (var8 != null && var7 != null) {
         int var6 = var8.getTop();
         int var5 = var8.getBottom();
         int var4 = var7.getIntrinsicWidth();
         int var2;
         int var3;
         if (this.isLayoutRtlSupport()) {
            var2 = var8.getRight();
            var3 = var4 + var2;
         } else {
            var3 = var8.getLeft();
            var4 = var3 - var4;
            var3 = var3;
            var2 = var4;
         }

         var7.setBounds(var2, var6, var3, var5);
         var7.draw(var1);
      }
   }

   protected boolean drawChild(Canvas var1, View var2, long var3) {
      SlidingPaneLayout.LayoutParams var7 = (SlidingPaneLayout.LayoutParams)var2.getLayoutParams();
      int var5 = var1.save();
      if (this.mCanSlide && !var7.slideable && this.mSlideableView != null) {
         var1.getClipBounds(this.mTmpRect);
         if (this.isLayoutRtlSupport()) {
            Rect var8 = this.mTmpRect;
            var8.left = Math.max(var8.left, this.mSlideableView.getRight());
         } else {
            Rect var9 = this.mTmpRect;
            var9.right = Math.min(var9.right, this.mSlideableView.getLeft());
         }

         var1.clipRect(this.mTmpRect);
      }

      boolean var6 = super.drawChild(var1, var2, var3);
      var1.restoreToCount(var5);
      return var6;
   }

   protected android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
      return new SlidingPaneLayout.LayoutParams();
   }

   public android.view.ViewGroup.LayoutParams generateLayoutParams(AttributeSet var1) {
      return new SlidingPaneLayout.LayoutParams(this.getContext(), var1);
   }

   protected android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams var1) {
      SlidingPaneLayout.LayoutParams var2;
      if (var1 instanceof MarginLayoutParams) {
         var2 = new SlidingPaneLayout.LayoutParams((MarginLayoutParams)var1);
      } else {
         var2 = new SlidingPaneLayout.LayoutParams(var1);
      }

      return var2;
   }

   public int getCoveredFadeColor() {
      return this.mCoveredFadeColor;
   }

   public int getParallaxDistance() {
      return this.mParallaxBy;
   }

   public int getSliderFadeColor() {
      return this.mSliderFadeColor;
   }

   void invalidateChildRegion(View var1) {
      if (VERSION.SDK_INT >= 17) {
         ViewCompat.setLayerPaint(var1, ((SlidingPaneLayout.LayoutParams)var1.getLayoutParams()).dimPaint);
      } else {
         label42: {
            if (VERSION.SDK_INT >= 16) {
               if (!this.mDisplayListReflectionLoaded) {
                  try {
                     this.mGetDisplayList = View.class.getDeclaredMethod("getDisplayList", (Class<?>[])null);
                  } catch (NoSuchMethodException var5) {
                     Log.e("SlidingPaneLayout", "Couldn't fetch getDisplayList method; dimming won't work right.", var5);
                  }

                  try {
                     Field var2 = View.class.getDeclaredField("mRecreateDisplayList");
                     this.mRecreateDisplayList = var2;
                     var2.setAccessible(true);
                  } catch (NoSuchFieldException var4) {
                     Log.e("SlidingPaneLayout", "Couldn't fetch mRecreateDisplayList field; dimming will be slow.", var4);
                  }

                  this.mDisplayListReflectionLoaded = true;
               }

               if (this.mGetDisplayList == null) {
                  break label42;
               }

               Field var6 = this.mRecreateDisplayList;
               if (var6 == null) {
                  break label42;
               }

               try {
                  var6.setBoolean(var1, true);
                  this.mGetDisplayList.invoke(var1, (Object[])null);
               } catch (Exception var3) {
                  Log.e("SlidingPaneLayout", "Error refreshing display list state", var3);
               }
            }

            ViewCompat.postInvalidateOnAnimation(this, var1.getLeft(), var1.getTop(), var1.getRight(), var1.getBottom());
            return;
         }

         var1.invalidate();
      }
   }

   boolean isDimmed(View var1) {
      boolean var3 = false;
      if (var1 == null) {
         return false;
      } else {
         SlidingPaneLayout.LayoutParams var4 = (SlidingPaneLayout.LayoutParams)var1.getLayoutParams();
         boolean var2 = var3;
         if (this.mCanSlide) {
            var2 = var3;
            if (var4.dimWhenOffset) {
               var2 = var3;
               if (this.mSlideOffset > 0.0F) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   boolean isLayoutRtlSupport() {
      int var1 = ViewCompat.getLayoutDirection(this);
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   public boolean isOpen() {
      boolean var1;
      if (this.mCanSlide && this.mSlideOffset != 1.0F) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean isSlideable() {
      return this.mCanSlide;
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      this.mFirstLayout = true;
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.mFirstLayout = true;
      int var2 = this.mPostedRunnables.size();

      for (int var1 = 0; var1 < var2; var1++) {
         this.mPostedRunnables.get(var1).run();
      }

      this.mPostedRunnables.clear();
   }

   public boolean onInterceptTouchEvent(MotionEvent var1) {
      int var4 = var1.getActionMasked();
      boolean var5 = this.mCanSlide;
      boolean var6 = true;
      if (!var5 && var4 == 0 && this.getChildCount() > 1) {
         View var7 = this.getChildAt(1);
         if (var7 != null) {
            this.mPreservedOpenState = this.mDragHelper.isViewUnder(var7, (int)var1.getX(), (int)var1.getY()) ^ true;
         }
      }

      if (this.mCanSlide && (!this.mIsUnableToDrag || var4 == 0)) {
         if (var4 != 3 && var4 != 1) {
            label47: {
               if (var4 != 0) {
                  if (var4 == 2) {
                     float var3 = var1.getX();
                     float var2 = var1.getY();
                     var3 = Math.abs(var3 - this.mInitialMotionX);
                     var2 = Math.abs(var2 - this.mInitialMotionY);
                     if (var3 > (float)this.mDragHelper.getTouchSlop() && var2 > var3) {
                        this.mDragHelper.cancel();
                        this.mIsUnableToDrag = true;
                        return false;
                     }
                  }
               } else {
                  this.mIsUnableToDrag = false;
                  float var9 = var1.getX();
                  float var11 = var1.getY();
                  this.mInitialMotionX = var9;
                  this.mInitialMotionY = var11;
                  if (this.mDragHelper.isViewUnder(this.mSlideableView, (int)var9, (int)var11) && this.isDimmed(this.mSlideableView)) {
                     var12 = true;
                     break label47;
                  }
               }

               var12 = false;
            }

            var5 = var6;
            if (!this.mDragHelper.shouldInterceptTouchEvent(var1)) {
               if (var12) {
                  var5 = var6;
               } else {
                  var5 = false;
               }
            }

            return var5;
         } else {
            this.mDragHelper.cancel();
            return false;
         }
      } else {
         this.mDragHelper.cancel();
         return super.onInterceptTouchEvent(var1);
      }
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      boolean var14 = this.isLayoutRtlSupport();
      if (var14) {
         this.mDragHelper.setEdgeTrackingEnabled(2);
      } else {
         this.mDragHelper.setEdgeTrackingEnabled(1);
      }

      int var9 = var4 - var2;
      if (var14) {
         var2 = this.getPaddingRight();
      } else {
         var2 = this.getPaddingLeft();
      }

      if (var14) {
         var5 = this.getPaddingLeft();
      } else {
         var5 = this.getPaddingRight();
      }

      int var11 = this.getPaddingTop();
      int var10 = this.getChildCount();
      if (this.mFirstLayout) {
         float var6;
         if (this.mCanSlide && this.mPreservedOpenState) {
            var6 = 1.0F;
         } else {
            var6 = 0.0F;
         }

         this.mSlideOffset = var6;
      }

      var3 = var2;

      for (int var7 = 0; var7 < var10; var7++) {
         View var15 = this.getChildAt(var7);
         if (var15.getVisibility() != 8) {
            SlidingPaneLayout.LayoutParams var16 = (SlidingPaneLayout.LayoutParams)var15.getLayoutParams();
            int var12 = var15.getMeasuredWidth();
            if (var16.slideable) {
               var4 = var16.leftMargin;
               int var13 = var16.rightMargin;
               int var8 = var9 - var5;
               var13 = Math.min(var2, var8 - this.mOverhangSize) - var3 - (var4 + var13);
               this.mSlideRange = var13;
               if (var14) {
                  var4 = var16.rightMargin;
               } else {
                  var4 = var16.leftMargin;
               }

               if (var3 + var4 + var13 + var12 / 2 > var8) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               var16.dimWhenOffset = var1;
               var8 = (int)((float)var13 * this.mSlideOffset);
               var3 += var4 + var8;
               this.mSlideOffset = (float)var8 / (float)this.mSlideRange;
               var4 = 0;
            } else {
               label104: {
                  if (this.mCanSlide) {
                     var3 = this.mParallaxBy;
                     if (var3 != 0) {
                        var4 = (int)((1.0F - this.mSlideOffset) * (float)var3);
                        var3 = var2;
                        break label104;
                     }
                  }

                  var3 = var2;
                  var4 = 0;
               }
            }

            int var28;
            if (var14) {
               var28 = var9 - var3 + var4;
               var4 = var28 - var12;
            } else {
               var4 = var3 - var4;
               var28 = var4 + var12;
            }

            var15.layout(var4, var11, var28, var15.getMeasuredHeight() + var11);
            var2 += var15.getWidth();
         }
      }

      if (this.mFirstLayout) {
         if (this.mCanSlide) {
            if (this.mParallaxBy != 0) {
               this.parallaxOtherViews(this.mSlideOffset);
            }

            if (((SlidingPaneLayout.LayoutParams)this.mSlideableView.getLayoutParams()).dimWhenOffset) {
               this.dimChildView(this.mSlideableView, this.mSlideOffset, this.mSliderFadeColor);
            }
         } else {
            for (int var19 = 0; var19 < var10; var19++) {
               this.dimChildView(this.getChildAt(var19), 0.0F, this.mSliderFadeColor);
            }
         }

         this.updateObscuredViewsVisibility(this.mSlideableView);
      }

      this.mFirstLayout = false;
   }

   protected void onMeasure(int var1, int var2) {
      int var8 = MeasureSpec.getMode(var1);
      int var5 = MeasureSpec.getSize(var1);
      int var6 = MeasureSpec.getMode(var2);
      var2 = MeasureSpec.getSize(var2);
      int var7;
      int var9;
      if (var8 != 1073741824) {
         if (!this.isInEditMode()) {
            throw new IllegalStateException("Width must have an exact value or MATCH_PARENT");
         }

         if (var8 == Integer.MIN_VALUE) {
            var7 = var5;
            var9 = var6;
            var1 = var2;
         } else {
            var7 = var5;
            var9 = var6;
            var1 = var2;
            if (var8 == 0) {
               var7 = 300;
               var9 = var6;
               var1 = var2;
            }
         }
      } else {
         var7 = var5;
         var9 = var6;
         var1 = var2;
         if (var6 == 0) {
            if (!this.isInEditMode()) {
               throw new IllegalStateException("Height must not be UNSPECIFIED");
            }

            var7 = var5;
            var9 = var6;
            var1 = var2;
            if (var6 == 0) {
               var9 = Integer.MIN_VALUE;
               var1 = 300;
               var7 = var5;
            }
         }
      }

      if (var9 != Integer.MIN_VALUE) {
         if (var9 != 1073741824) {
            var1 = 0;
            var2 = 0;
         } else {
            var1 = var1 - this.getPaddingTop() - this.getPaddingBottom();
            var2 = var1;
         }
      } else {
         var2 = var1 - this.getPaddingTop() - this.getPaddingBottom();
         var1 = 0;
      }

      int var11 = var7 - this.getPaddingLeft() - this.getPaddingRight();
      int var12 = this.getChildCount();
      if (var12 > 2) {
         Log.e("SlidingPaneLayout", "onMeasure: More than two child views are not supported.");
      }

      this.mSlideableView = null;
      var8 = var11;
      int var10 = 0;
      boolean var15 = false;
      float var4 = 0.0F;

      for (var5 = var1; var10 < var12; var10++) {
         View var17 = this.getChildAt(var10);
         SlidingPaneLayout.LayoutParams var18 = (SlidingPaneLayout.LayoutParams)var17.getLayoutParams();
         if (var17.getVisibility() == 8) {
            var18.dimWhenOffset = false;
         } else {
            float var3 = var4;
            if (var18.weight > 0.0F) {
               var4 += var18.weight;
               var3 = var4;
               if (var18.width == 0) {
                  continue;
               }
            }

            var1 = var18.leftMargin + var18.rightMargin;
            if (var18.width == -2) {
               var1 = MeasureSpec.makeMeasureSpec(var11 - var1, Integer.MIN_VALUE);
            } else if (var18.width == -1) {
               var1 = MeasureSpec.makeMeasureSpec(var11 - var1, 1073741824);
            } else {
               var1 = MeasureSpec.makeMeasureSpec(var18.width, 1073741824);
            }

            if (var18.height == -2) {
               var6 = MeasureSpec.makeMeasureSpec(var2, Integer.MIN_VALUE);
            } else if (var18.height == -1) {
               var6 = MeasureSpec.makeMeasureSpec(var2, 1073741824);
            } else {
               var6 = MeasureSpec.makeMeasureSpec(var18.height, 1073741824);
            }

            var17.measure(var1, var6);
            var6 = var17.getMeasuredWidth();
            int var13 = var17.getMeasuredHeight();
            var1 = var5;
            if (var9 == Integer.MIN_VALUE) {
               var1 = var5;
               if (var13 > var5) {
                  var1 = Math.min(var13, var2);
               }
            }

            var6 = var8 - var6;
            boolean var16;
            if (var6 < 0) {
               var16 = true;
            } else {
               var16 = false;
            }

            var18.slideable = var16;
            var16 = var15 | var16;
            var5 = var1;
            var15 = var16;
            var4 = var3;
            var8 = var6;
            if (var18.slideable) {
               this.mSlideableView = var17;
               var8 = var6;
               var4 = var3;
               var15 = var16;
               var5 = var1;
            }
         }
      }

      if (var15 || var4 > 0.0F) {
         var6 = var11 - this.mOverhangSize;

         for (int var35 = 0; var35 < var12; var35++) {
            View var40 = this.getChildAt(var35);
            if (var40.getVisibility() != 8) {
               SlidingPaneLayout.LayoutParams var41 = (SlidingPaneLayout.LayoutParams)var40.getLayoutParams();
               if (var40.getVisibility() != 8) {
                  boolean var24;
                  if (var41.width == 0 && var41.weight > 0.0F) {
                     var24 = 1;
                  } else {
                     var24 = 0;
                  }

                  if (var24) {
                     var10 = 0;
                  } else {
                     var10 = var40.getMeasuredWidth();
                  }

                  if (var15 && var40 != this.mSlideableView) {
                     if (var41.width < 0 && (var10 > var6 || var41.weight > 0.0F)) {
                        if (var24) {
                           if (var41.height == -2) {
                              var24 = MeasureSpec.makeMeasureSpec(var2, Integer.MIN_VALUE);
                           } else if (var41.height == -1) {
                              var24 = MeasureSpec.makeMeasureSpec(var2, 1073741824);
                           } else {
                              var24 = MeasureSpec.makeMeasureSpec(var41.height, 1073741824);
                           }
                        } else {
                           var24 = MeasureSpec.makeMeasureSpec(var40.getMeasuredHeight(), 1073741824);
                        }

                        var40.measure(MeasureSpec.makeMeasureSpec(var6, 1073741824), var24);
                     }
                  } else if (var41.weight > 0.0F) {
                     if (var41.width == 0) {
                        if (var41.height == -2) {
                           var24 = MeasureSpec.makeMeasureSpec(var2, Integer.MIN_VALUE);
                        } else if (var41.height == -1) {
                           var24 = MeasureSpec.makeMeasureSpec(var2, 1073741824);
                        } else {
                           var24 = MeasureSpec.makeMeasureSpec(var41.height, 1073741824);
                        }
                     } else {
                        var24 = MeasureSpec.makeMeasureSpec(var40.getMeasuredHeight(), 1073741824);
                     }

                     if (var15) {
                        int var14 = var11 - (var41.leftMargin + var41.rightMargin);
                        int var37 = MeasureSpec.makeMeasureSpec(var14, 1073741824);
                        if (var10 != var14) {
                           var40.measure(var37, var24);
                        }
                     } else {
                        int var38 = Math.max(0, var8);
                        var40.measure(MeasureSpec.makeMeasureSpec(var10 + (int)(var41.weight * (float)var38 / var4), 1073741824), var24);
                     }
                  }
               }
            }
         }
      }

      this.setMeasuredDimension(var7, var5 + this.getPaddingTop() + this.getPaddingBottom());
      this.mCanSlide = var15;
      if (this.mDragHelper.getViewDragState() != 0 && !var15) {
         this.mDragHelper.abort();
      }
   }

   void onPanelDragged(int var1) {
      if (this.mSlideableView == null) {
         this.mSlideOffset = 0.0F;
      } else {
         boolean var5 = this.isLayoutRtlSupport();
         SlidingPaneLayout.LayoutParams var6 = (SlidingPaneLayout.LayoutParams)this.mSlideableView.getLayoutParams();
         int var4 = this.mSlideableView.getWidth();
         int var3 = var1;
         if (var5) {
            var3 = this.getWidth() - var1 - var4;
         }

         if (var5) {
            var1 = this.getPaddingRight();
         } else {
            var1 = this.getPaddingLeft();
         }

         if (var5) {
            var4 = var6.rightMargin;
         } else {
            var4 = var6.leftMargin;
         }

         float var2 = (float)(var3 - (var1 + var4)) / (float)this.mSlideRange;
         this.mSlideOffset = var2;
         if (this.mParallaxBy != 0) {
            this.parallaxOtherViews(var2);
         }

         if (var6.dimWhenOffset) {
            this.dimChildView(this.mSlideableView, this.mSlideOffset, this.mSliderFadeColor);
         }

         this.dispatchOnPanelSlide(this.mSlideableView);
      }
   }

   protected void onRestoreInstanceState(Parcelable var1) {
      if (!(var1 instanceof SlidingPaneLayout.SavedState)) {
         super.onRestoreInstanceState(var1);
      } else {
         SlidingPaneLayout.SavedState var2 = (SlidingPaneLayout.SavedState)var1;
         super.onRestoreInstanceState(var2.getSuperState());
         if (var2.isOpen) {
            this.openPane();
         } else {
            this.closePane();
         }

         this.mPreservedOpenState = var2.isOpen;
      }
   }

   protected Parcelable onSaveInstanceState() {
      SlidingPaneLayout.SavedState var2 = new SlidingPaneLayout.SavedState(super.onSaveInstanceState());
      boolean var1;
      if (this.isSlideable()) {
         var1 = this.isOpen();
      } else {
         var1 = this.mPreservedOpenState;
      }

      var2.isOpen = var1;
      return var2;
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      if (var1 != var3) {
         this.mFirstLayout = true;
      }
   }

   public boolean onTouchEvent(MotionEvent var1) {
      if (!this.mCanSlide) {
         return super.onTouchEvent(var1);
      } else {
         this.mDragHelper.processTouchEvent(var1);
         int var6 = var1.getActionMasked();
         if (var6 != 0) {
            if (var6 == 1 && this.isDimmed(this.mSlideableView)) {
               float var3 = var1.getX();
               float var5 = var1.getY();
               float var4 = var3 - this.mInitialMotionX;
               float var2 = var5 - this.mInitialMotionY;
               var6 = this.mDragHelper.getTouchSlop();
               if (var4 * var4 + var2 * var2 < (float)(var6 * var6) && this.mDragHelper.isViewUnder(this.mSlideableView, (int)var3, (int)var5)) {
                  this.closePane(this.mSlideableView, 0);
               }
            }
         } else {
            float var8 = var1.getX();
            float var7 = var1.getY();
            this.mInitialMotionX = var8;
            this.mInitialMotionY = var7;
         }

         return true;
      }
   }

   public boolean openPane() {
      return this.openPane(this.mSlideableView, 0);
   }

   public void requestChildFocus(View var1, View var2) {
      super.requestChildFocus(var1, var2);
      if (!this.isInTouchMode() && !this.mCanSlide) {
         boolean var3;
         if (var1 == this.mSlideableView) {
            var3 = true;
         } else {
            var3 = false;
         }

         this.mPreservedOpenState = var3;
      }
   }

   void setAllChildrenVisible() {
      int var2 = this.getChildCount();

      for (int var1 = 0; var1 < var2; var1++) {
         View var3 = this.getChildAt(var1);
         if (var3.getVisibility() == 4) {
            var3.setVisibility(0);
         }
      }
   }

   public void setCoveredFadeColor(int var1) {
      this.mCoveredFadeColor = var1;
   }

   public void setPanelSlideListener(SlidingPaneLayout.PanelSlideListener var1) {
      this.mPanelSlideListener = var1;
   }

   public void setParallaxDistance(int var1) {
      this.mParallaxBy = var1;
      this.requestLayout();
   }

   @Deprecated
   public void setShadowDrawable(Drawable var1) {
      this.setShadowDrawableLeft(var1);
   }

   public void setShadowDrawableLeft(Drawable var1) {
      this.mShadowDrawableLeft = var1;
   }

   public void setShadowDrawableRight(Drawable var1) {
      this.mShadowDrawableRight = var1;
   }

   @Deprecated
   public void setShadowResource(int var1) {
      this.setShadowDrawable(this.getResources().getDrawable(var1));
   }

   public void setShadowResourceLeft(int var1) {
      this.setShadowDrawableLeft(ContextCompat.getDrawable(this.getContext(), var1));
   }

   public void setShadowResourceRight(int var1) {
      this.setShadowDrawableRight(ContextCompat.getDrawable(this.getContext(), var1));
   }

   public void setSliderFadeColor(int var1) {
      this.mSliderFadeColor = var1;
   }

   @Deprecated
   public void smoothSlideClosed() {
      this.closePane();
   }

   @Deprecated
   public void smoothSlideOpen() {
      this.openPane();
   }

   boolean smoothSlideTo(float var1, int var2) {
      if (!this.mCanSlide) {
         return false;
      } else {
         boolean var5 = this.isLayoutRtlSupport();
         SlidingPaneLayout.LayoutParams var6 = (SlidingPaneLayout.LayoutParams)this.mSlideableView.getLayoutParams();
         if (var5) {
            var2 = this.getPaddingRight();
            int var4 = var6.rightMargin;
            int var3 = this.mSlideableView.getWidth();
            var2 = (int)((float)this.getWidth() - ((float)(var2 + var4) + var1 * (float)this.mSlideRange + (float)var3));
         } else {
            var2 = (int)((float)(this.getPaddingLeft() + var6.leftMargin) + var1 * (float)this.mSlideRange);
         }

         ViewDragHelper var7 = this.mDragHelper;
         View var10 = this.mSlideableView;
         if (var7.smoothSlideViewTo(var10, var2, var10.getTop())) {
            this.setAllChildrenVisible();
            ViewCompat.postInvalidateOnAnimation(this);
            return true;
         } else {
            return false;
         }
      }
   }

   void updateObscuredViewsVisibility(View var1) {
      boolean var17 = this.isLayoutRtlSupport();
      int var2;
      if (var17) {
         var2 = this.getWidth() - this.getPaddingRight();
      } else {
         var2 = this.getPaddingLeft();
      }

      int var3;
      if (var17) {
         var3 = this.getPaddingLeft();
      } else {
         var3 = this.getWidth() - this.getPaddingRight();
      }

      int var11 = this.getPaddingTop();
      int var10 = this.getHeight();
      int var12 = this.getPaddingBottom();
      int var4;
      int var5;
      int var6;
      int var7;
      if (var1 != null && viewIsOpaque(var1)) {
         var5 = var1.getLeft();
         var4 = var1.getRight();
         var6 = var1.getTop();
         var7 = var1.getBottom();
      } else {
         var5 = 0;
         var4 = 0;
         var6 = 0;
         var7 = 0;
      }

      int var13 = this.getChildCount();

      for (int var8 = 0; var8 < var13; var8++) {
         View var18 = this.getChildAt(var8);
         if (var18 == var1) {
            break;
         }

         if (var18.getVisibility() != 8) {
            int var9;
            if (var17) {
               var9 = var3;
            } else {
               var9 = var2;
            }

            int var14 = Math.max(var9, var18.getLeft());
            int var15 = Math.max(var11, var18.getTop());
            if (var17) {
               var9 = var2;
            } else {
               var9 = var3;
            }

            int var16 = Math.min(var9, var18.getRight());
            var9 = Math.min(var10 - var12, var18.getBottom());
            byte var21;
            if (var14 >= var5 && var15 >= var6 && var16 <= var4 && var9 <= var7) {
               var21 = 4;
            } else {
               var21 = 0;
            }

            var18.setVisibility(var21);
         }
      }
   }

   class AccessibilityDelegate extends AccessibilityDelegateCompat {
      private final Rect mTmpRect;
      final SlidingPaneLayout this$0;

      AccessibilityDelegate(SlidingPaneLayout var1) {
         this.this$0 = var1;
         this.mTmpRect = new Rect();
      }

      private void copyNodeInfoNoChildren(AccessibilityNodeInfoCompat var1, AccessibilityNodeInfoCompat var2) {
         Rect var3 = this.mTmpRect;
         var2.getBoundsInParent(var3);
         var1.setBoundsInParent(var3);
         var2.getBoundsInScreen(var3);
         var1.setBoundsInScreen(var3);
         var1.setVisibleToUser(var2.isVisibleToUser());
         var1.setPackageName(var2.getPackageName());
         var1.setClassName(var2.getClassName());
         var1.setContentDescription(var2.getContentDescription());
         var1.setEnabled(var2.isEnabled());
         var1.setClickable(var2.isClickable());
         var1.setFocusable(var2.isFocusable());
         var1.setFocused(var2.isFocused());
         var1.setAccessibilityFocused(var2.isAccessibilityFocused());
         var1.setSelected(var2.isSelected());
         var1.setLongClickable(var2.isLongClickable());
         var1.addAction(var2.getActions());
         var1.setMovementGranularities(var2.getMovementGranularities());
      }

      public boolean filter(View var1) {
         return this.this$0.isDimmed(var1);
      }

      @Override
      public void onInitializeAccessibilityEvent(View var1, AccessibilityEvent var2) {
         super.onInitializeAccessibilityEvent(var1, var2);
         var2.setClassName(SlidingPaneLayout.class.getName());
      }

      @Override
      public void onInitializeAccessibilityNodeInfo(View var1, AccessibilityNodeInfoCompat var2) {
         AccessibilityNodeInfoCompat var5 = AccessibilityNodeInfoCompat.obtain(var2);
         super.onInitializeAccessibilityNodeInfo(var1, var5);
         this.copyNodeInfoNoChildren(var2, var5);
         var5.recycle();
         var2.setClassName(SlidingPaneLayout.class.getName());
         var2.setSource(var1);
         ViewParent var6 = ViewCompat.getParentForAccessibility(var1);
         if (var6 instanceof View) {
            var2.setParent((View)var6);
         }

         int var4 = this.this$0.getChildCount();

         for (int var3 = 0; var3 < var4; var3++) {
            var1 = this.this$0.getChildAt(var3);
            if (!this.filter(var1) && var1.getVisibility() == 0) {
               ViewCompat.setImportantForAccessibility(var1, 1);
               var2.addChild(var1);
            }
         }
      }

      @Override
      public boolean onRequestSendAccessibilityEvent(ViewGroup var1, View var2, AccessibilityEvent var3) {
         return !this.filter(var2) ? super.onRequestSendAccessibilityEvent(var1, var2, var3) : false;
      }
   }

   private class DisableLayerRunnable implements Runnable {
      final View mChildView;
      final SlidingPaneLayout this$0;

      DisableLayerRunnable(SlidingPaneLayout var1, View var2) {
         this.this$0 = var1;
         this.mChildView = var2;
      }

      @Override
      public void run() {
         if (this.mChildView.getParent() == this.this$0) {
            this.mChildView.setLayerType(0, null);
            this.this$0.invalidateChildRegion(this.mChildView);
         }

         this.this$0.mPostedRunnables.remove(this);
      }
   }

   private class DragHelperCallback extends ViewDragHelper.Callback {
      final SlidingPaneLayout this$0;

      DragHelperCallback(SlidingPaneLayout var1) {
         this.this$0 = var1;
      }

      @Override
      public int clampViewPositionHorizontal(View var1, int var2, int var3) {
         SlidingPaneLayout.LayoutParams var5 = (SlidingPaneLayout.LayoutParams)this.this$0.mSlideableView.getLayoutParams();
         if (this.this$0.isLayoutRtlSupport()) {
            int var4 = this.this$0.getWidth() - (this.this$0.getPaddingRight() + var5.rightMargin + this.this$0.mSlideableView.getWidth());
            var3 = this.this$0.mSlideRange;
            var2 = Math.max(Math.min(var2, var4), var4 - var3);
         } else {
            var3 = this.this$0.getPaddingLeft() + var5.leftMargin;
            int var9 = this.this$0.mSlideRange;
            var2 = Math.min(Math.max(var2, var3), var9 + var3);
         }

         return var2;
      }

      @Override
      public int clampViewPositionVertical(View var1, int var2, int var3) {
         return var1.getTop();
      }

      @Override
      public int getViewHorizontalDragRange(View var1) {
         return this.this$0.mSlideRange;
      }

      @Override
      public void onEdgeDragStarted(int var1, int var2) {
         this.this$0.mDragHelper.captureChildView(this.this$0.mSlideableView, var2);
      }

      @Override
      public void onViewCaptured(View var1, int var2) {
         this.this$0.setAllChildrenVisible();
      }

      @Override
      public void onViewDragStateChanged(int var1) {
         if (this.this$0.mDragHelper.getViewDragState() == 0) {
            if (this.this$0.mSlideOffset == 0.0F) {
               SlidingPaneLayout var2 = this.this$0;
               var2.updateObscuredViewsVisibility(var2.mSlideableView);
               var2 = this.this$0;
               var2.dispatchOnPanelClosed(var2.mSlideableView);
               this.this$0.mPreservedOpenState = false;
            } else {
               SlidingPaneLayout var4 = this.this$0;
               var4.dispatchOnPanelOpened(var4.mSlideableView);
               this.this$0.mPreservedOpenState = true;
            }
         }
      }

      @Override
      public void onViewPositionChanged(View var1, int var2, int var3, int var4, int var5) {
         this.this$0.onPanelDragged(var2);
         this.this$0.invalidate();
      }

      @Override
      public void onViewReleased(View var1, float var2, float var3) {
         SlidingPaneLayout.LayoutParams var7 = (SlidingPaneLayout.LayoutParams)var1.getLayoutParams();
         int var8;
         if (this.this$0.isLayoutRtlSupport()) {
            label26: {
               int var5 = this.this$0.getPaddingRight() + var7.rightMargin;
               if (!(var2 < 0.0F)) {
                  var8 = var5;
                  if (var2 != 0.0F) {
                     break label26;
                  }

                  var8 = var5;
                  if (!(this.this$0.mSlideOffset > 0.5F)) {
                     break label26;
                  }
               }

               var8 = var5 + this.this$0.mSlideRange;
            }

            int var10 = this.this$0.mSlideableView.getWidth();
            var8 = this.this$0.getWidth() - var8 - var10;
         } else {
            label20: {
               var8 = this.this$0.getPaddingLeft();
               int var11 = var7.leftMargin + var8;
               float var12;
               int var6 = (var12 = var2 - 0.0F) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
               if (var6 <= 0) {
                  var8 = var11;
                  if (var6 != 0) {
                     break label20;
                  }

                  var8 = var11;
                  if (!(this.this$0.mSlideOffset > 0.5F)) {
                     break label20;
                  }
               }

               var8 = var11 + this.this$0.mSlideRange;
            }
         }

         this.this$0.mDragHelper.settleCapturedViewAt(var8, var1.getTop());
         this.this$0.invalidate();
      }

      @Override
      public boolean tryCaptureView(View var1, int var2) {
         return this.this$0.mIsUnableToDrag ? false : ((SlidingPaneLayout.LayoutParams)var1.getLayoutParams()).slideable;
      }
   }

   public static class LayoutParams extends MarginLayoutParams {
      private static final int[] ATTRS = new int[]{16843137};
      Paint dimPaint;
      boolean dimWhenOffset;
      boolean slideable;
      public float weight = 0.0F;

      public LayoutParams() {
         super(-1, -1);
      }

      public LayoutParams(int var1, int var2) {
         super(var1, var2);
      }

      public LayoutParams(Context var1, AttributeSet var2) {
         super(var1, var2);
         TypedArray var3 = var1.obtainStyledAttributes(var2, ATTRS);
         this.weight = var3.getFloat(0, 0.0F);
         var3.recycle();
      }

      public LayoutParams(android.view.ViewGroup.LayoutParams var1) {
         super(var1);
      }

      public LayoutParams(MarginLayoutParams var1) {
         super(var1);
      }

      public LayoutParams(SlidingPaneLayout.LayoutParams var1) {
         super(var1);
         this.weight = var1.weight;
      }
   }

   public interface PanelSlideListener {
      void onPanelClosed(View var1);

      void onPanelOpened(View var1);

      void onPanelSlide(View var1, float var2);
   }

   static class SavedState extends AbsSavedState {
      public static final Creator<SlidingPaneLayout.SavedState> CREATOR = new ClassLoaderCreator<SlidingPaneLayout.SavedState>() {
         public SlidingPaneLayout.SavedState createFromParcel(Parcel var1) {
            return new SlidingPaneLayout.SavedState(var1, null);
         }

         public SlidingPaneLayout.SavedState createFromParcel(Parcel var1, ClassLoader var2) {
            return new SlidingPaneLayout.SavedState(var1, null);
         }

         public SlidingPaneLayout.SavedState[] newArray(int var1) {
            return new SlidingPaneLayout.SavedState[var1];
         }
      };
      boolean isOpen;

      SavedState(Parcel var1, ClassLoader var2) {
         super(var1, var2);
         boolean var3;
         if (var1.readInt() != 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         this.isOpen = var3;
      }

      SavedState(Parcelable var1) {
         super(var1);
      }

      @Override
      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeInt(this.isOpen);
      }
   }

   public static class SimplePanelSlideListener implements SlidingPaneLayout.PanelSlideListener {
      @Override
      public void onPanelClosed(View var1) {
      }

      @Override
      public void onPanelOpened(View var1) {
      }

      @Override
      public void onPanelSlide(View var1, float var2) {
      }
   }
}
