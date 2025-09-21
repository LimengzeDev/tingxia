package com.stone.pile.libs;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.FrameLayout.LayoutParams;
import com.stone.pile.libs.PileLayout.Adapter;
import java.util.ArrayList;
import java.util.List;

public class PileLayout extends ViewGroup {
   private static final int MODE_HORIZONTAL = 1;
   private static final int MODE_IDLE = 0;
   private static final int MODE_VERTICAL = 2;
   private static final String TAG = "PileLayout";
   private static final int VELOCITY_THRESHOLD = 200;
   private Adapter adapter;
   private float animateValue;
   private FrameLayout animatingView;
   private ObjectAnimator animator;
   private int childViewBottomMargin;
   private int childViewTopMargin;
   private int currentPosition;
   private float displayCount;
   private int downX;
   private int downY;
   private int everyHeight;
   private int everyWidth;
   private boolean hasSetAdapter;
   private Interpolator interpolator;
   private int interval = 30;
   private float lastX;
   private final int mMaximumVelocity;
   private final int mTouchSlop;
   private VelocityTracker mVelocityTracker;
   private OnClickListener onClickListener;
   private List<Integer> originX;
   private float scaleStep;
   private int scrollDistanceMax;
   private int scrollMode;
   private float sizeRatio = 1.1F;

   public PileLayout(Context var1) {
      this(var1, null);
   }

   public PileLayout(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public PileLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.scaleStep = 0.36F;
      this.originX = new ArrayList<>();
      this.interpolator = new DecelerateInterpolator(1.6F);
      this.hasSetAdapter = false;
      this.displayCount = 1.6F;
      this.childViewTopMargin = 10;
      this.childViewBottomMargin = 10;
      TypedArray var4 = var1.obtainStyledAttributes(var2, R.styleable.pile);
      this.interval = (int)var4.getDimension(R.styleable.pile_interval, (float)this.interval);
      this.sizeRatio = var4.getFloat(R.styleable.pile_sizeRatio, this.sizeRatio);
      this.scaleStep = var4.getFloat(R.styleable.pile_scaleStep, this.scaleStep);
      this.displayCount = var4.getFloat(R.styleable.pile_displayCount, this.displayCount);
      var4.recycle();
      ViewConfiguration var5 = ViewConfiguration.get(this.getContext());
      this.mTouchSlop = var5.getScaledTouchSlop();
      this.mMaximumVelocity = var5.getScaledMaximumFlingVelocity();
      this.onClickListener = new OnClickListener(this) {
         final PileLayout this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            if (this.this$0.adapter != null) {
               int var2 = Integer.parseInt(var1.getTag().toString());
               if (var2 >= 0 && var2 < this.this$0.adapter.getItemCount()) {
                  this.this$0.adapter.onItemClick(((FrameLayout)var1).getChildAt(0), var2);
               }
            }
         }
      };
      this.getViewTreeObserver().addOnGlobalLayoutListener(new OnGlobalLayoutListener(this) {
         final PileLayout this$0;

         {
            this.this$0 = var1;
         }

         public void onGlobalLayout() {
            if (this.this$0.getHeight() > 0 && this.this$0.adapter != null && !this.this$0.hasSetAdapter) {
               PileLayout var1 = this.this$0;
               var1.setAdapter(var1.adapter);
            }
         }
      });
   }

   private void adjustAlpha(View var1) {
      int var2 = this.originX.get(2);
      if (var1.getLeft() >= var2) {
         var1.setAlpha(1.0F);
      } else {
         int var3 = this.originX.get(0);
         var1.setAlpha((float)var1.getLeft() / (float)(var2 - var3));
      }
   }

   private void adjustScale(View var1) {
      int var5 = this.originX.get(4);
      int var3 = var1.getLeft();
      float var2 = 1.0F;
      if (var3 < var5) {
         int var4 = this.originX.get(3);
         if (var3 > var4) {
            var2 = this.scaleStep;
            var2 = 1.0F + var2 - var2 * (float)(var3 - var4) / (float)(var5 - var4);
         } else {
            var2 = 1.0F + (float)(var3 - this.originX.get(2)) * this.scaleStep / (float)this.interval;
         }
      }

      var1.setScaleX(var2);
      var1.setScaleY(var2);
   }

   private void doBindAdapter() {
      if (this.adapter != null) {
         if (this.hasSetAdapter) {
            throw new RuntimeException("PileLayout can only hold one adapter.");
         } else {
            this.hasSetAdapter = true;
            if (this.getChildCount() == 0) {
               LayoutInflater var4 = LayoutInflater.from(this.getContext());

               for (int var1 = 0; var1 < 6; var1++) {
                  FrameLayout var5 = new FrameLayout(this.getContext());
                  View var7 = var4.inflate(this.adapter.getLayoutId(), null);
                  LayoutParams var6 = new LayoutParams(-1, -1);
                  var6.width = this.everyWidth;
                  var6.height = this.everyHeight;
                  var5.addView(var7, var6);
                  android.view.ViewGroup.LayoutParams var10 = new android.view.ViewGroup.LayoutParams(this.everyWidth, this.everyHeight);
                  var10.width = this.everyWidth;
                  var10.height = this.everyHeight;
                  var5.setLayoutParams(var10);
                  var5.setOnClickListener(this.onClickListener);
                  this.addView(var5);
                  var5.setTag(var1 - 3);
                  var5.measure(this.everyWidth, this.everyHeight);
               }
            }

            int var2 = this.getChildCount();

            for (int var8 = 0; var8 < var2; var8++) {
               if (var8 < 3) {
                  this.getChildAt(var8).setVisibility(4);
               } else {
                  FrameLayout var9 = (FrameLayout)this.getChildAt(var8);
                  int var3 = var8 - 3;
                  if (var3 < this.adapter.getItemCount()) {
                     var9.setVisibility(0);
                     this.adapter.bindView(var9.getChildAt(0), var3);
                  } else {
                     var9.setVisibility(4);
                  }
               }
            }

            if (this.adapter.getItemCount() > 0) {
               this.currentPosition = 0;
               this.adapter.displaying(0);
            }
         }
      }
   }

   private void initVelocityTrackerIfNotExists() {
      if (this.mVelocityTracker == null) {
         this.mVelocityTracker = VelocityTracker.obtain();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void onRelease(float var1, int var2) {
      Exception var10000;
      label70: {
         int var5;
         int var6;
         try {
            FrameLayout var7 = (FrameLayout)this.getChildAt(3);
            this.animatingView = var7;
            this.animateValue = (float)var7.getLeft();
            var5 = Integer.parseInt(this.animatingView.getTag().toString());
            var6 = this.originX.get(3);
         } catch (Exception var13) {
            var10000 = var13;
            boolean var10001 = false;
            break label70;
         }

         int var3;
         int var4;
         label71: {
            if (var2 <= 200) {
               var4 = var5;
               var3 = var6;

               try {
                  if (this.animatingView.getLeft() <= this.originX.get(3) + this.scrollDistanceMax / 2) {
                     break label71;
                  }
               } catch (Exception var12) {
                  var10000 = var12;
                  boolean var16 = false;
                  break label70;
               }

               var4 = var5;
               var3 = var6;
               if (var2 <= -200) {
                  break label71;
               }
            }

            try {
               var3 = this.originX.get(4);
            } catch (Exception var11) {
               var10000 = var11;
               boolean var17 = false;
               break label70;
            }

            var4 = var5 - 1;
         }

         if (var4 < 0) {
            return;
         }

         try {
            if (var4 >= this.adapter.getItemCount()) {
               return;
            }
         } catch (Exception var10) {
            var10000 = var10;
            boolean var18 = false;
            break label70;
         }

         try {
            if (Math.abs(this.animatingView.getLeft() - var3) < this.mTouchSlop && Math.abs(var1 - (float)this.downX) < (float)this.mTouchSlop) {
               return;
            }
         } catch (Exception var9) {
            var10000 = var9;
            boolean var19 = false;
            break label70;
         }

         try {
            this.currentPosition = var4;
            this.adapter.displaying(var4);
            ObjectAnimator var15 = ObjectAnimator.ofFloat(this, "animateValue", new float[]{(float)this.animatingView.getLeft(), (float)var3});
            this.animator = var15;
            var15.setInterpolator(this.interpolator);
            this.animator.setDuration(360L).start();
            return;
         } catch (Exception var8) {
            var10000 = var8;
            boolean var20 = false;
         }
      }

      Exception var14 = var10000;
      var14.printStackTrace();
   }

   private void recycleVelocityTracker() {
      VelocityTracker var1 = this.mVelocityTracker;
      if (var1 != null) {
         var1.recycle();
         this.mVelocityTracker = null;
      }
   }

   private void requireScrollChange(int var1) {
      if (var1 != 0) {
         int var6 = Integer.parseInt(this.getChildAt(3).getTag().toString());
         if (var1 >= 0 || var6 < this.adapter.getItemCount()) {
            int var5 = 1;
            int var4 = var1;
            if (var1 > 0) {
               if (var6 <= 0) {
                  return;
               }

               var4 = var1;
               if (var6 == 1) {
                  var4 = var1;
                  if (this.getChildAt(3).getLeft() + var1 >= this.originX.get(4)) {
                     var4 = this.originX.get(4) - this.getChildAt(3).getLeft();
                  }
               }
            }

            int var8 = this.getChildCount();
            int var16 = 0;
            FrameLayout var10 = (FrameLayout)this.getChildAt(0);
            if (var4 > 0 && var10.getLeft() >= this.originX.get(1)) {
               FrameLayout var20 = (FrameLayout)this.getChildAt(this.getChildCount() - 1);
               android.view.ViewGroup.LayoutParams var18 = var20.getLayoutParams();
               this.removeViewInLayout(var20);
               this.addViewInLayout(var20, 0, var18);
               var1 = Integer.parseInt(var20.getTag().toString()) - var8;
               var20.setTag(var1);
               if (var1 < 0) {
                  var20.setVisibility(4);
               } else {
                  var20.setVisibility(0);
                  this.adapter.bindView(var20.getChildAt(0), var1);
               }
            } else if (var4 < 0 && var10.getLeft() <= this.originX.get(0)) {
               android.view.ViewGroup.LayoutParams var11 = var10.getLayoutParams();
               this.removeViewInLayout(var10);
               this.addViewInLayout(var10, -1, var11);
               var1 = Integer.parseInt(var10.getTag().toString()) + var8;
               var10.setTag(var1);
               if (var1 >= this.adapter.getItemCount()) {
                  var10.setVisibility(4);
               } else {
                  var10.setVisibility(0);
                  this.adapter.bindView(var10.getChildAt(0), var1);
               }
            }

            float var3 = (float)(this.getChildAt(3).getLeft() + var4 - this.originX.get(3)) / (float)this.scrollDistanceMax;
            float var2 = var3;
            if (var3 < 0.0F) {
               var2 = 0.0F;
            }

            boolean var14;
            if (Math.round((float)(this.originX.get(2) - this.originX.get(1)) * var2) + this.originX.get(1) >= this.originX.get(2)
               && this.animatingView != null) {
               this.animator.cancel();
               var14 = (boolean)var5;
               var5 = var16;
            } else {
               var14 = false;
               var5 = var16;
            }

            while (var5 < var8) {
               View var19 = this.getChildAt(var5);
               if (var14) {
                  var19.offsetLeftAndRight(this.originX.get(var5 + 1) - var19.getLeft());
               } else if (var19 == this.animatingView) {
                  var19.offsetLeftAndRight(var4);
               } else {
                  List var21 = this.originX;
                  int var9 = var5 + 1;
                  int var7 = Math.round((float)((Integer)var21.get(var9) - this.originX.get(var5)) * var2) + this.originX.get(var5);
                  var16 = var7;
                  if (var9 < this.originX.size()) {
                     var16 = var7;
                     if (var7 >= this.originX.get(var9)) {
                        var16 = this.originX.get(var9);
                     }
                  }

                  var19.offsetLeftAndRight(var16 - var19.getLeft());
               }

               this.adjustAlpha(var19);
               this.adjustScale(var19);
               var5++;
            }
         }
      }
   }

   public float getAnimateValue() {
      return this.animateValue;
   }

   public void notifyDataSetChanged() {
      int var2 = this.getChildCount();

      for (int var1 = 0; var1 < var2; var1++) {
         FrameLayout var4 = (FrameLayout)this.getChildAt(var1);
         int var3 = Integer.parseInt(var4.getTag().toString());
         if (var3 > 0 && var3 < this.adapter.getItemCount()) {
            var4.setVisibility(0);
            this.adapter.bindView(var4.getChildAt(0), var3);
         } else {
            var4.setVisibility(4);
         }

         if (var1 == 3 && var3 == 0) {
            this.currentPosition = 0;
            this.adapter.displaying(0);
         }
      }
   }

   public boolean onInterceptTouchEvent(MotionEvent var1) {
      int var4 = var1.getActionMasked();
      if (var4 != 0) {
         if (var4 != 1) {
            if (var4 == 2) {
               Log.d("PileLayout", "onInterceptTouchEvent MotionEvent.ACTION_MOVE");
               if (this.scrollMode == 0) {
                  float var2 = Math.abs((float)this.downX - var1.getX());
                  float var3 = Math.abs((float)this.downY - var1.getY());
                  if (var2 > var3 && var2 > (float)this.mTouchSlop) {
                     Log.d("PileLayout", "scrollMode 水平滑动");
                     this.scrollMode = 1;
                     this.getParent().requestDisallowInterceptTouchEvent(true);
                     return true;
                  }

                  if (var3 > var2 && var3 > (float)this.mTouchSlop) {
                     this.scrollMode = 2;
                     Log.d("PileLayout", "scrollMode 垂直滑动");
                     this.getParent().requestDisallowInterceptTouchEvent(false);
                     return false;
                  }
               }

               return false;
            }

            if (var4 != 3) {
               return false;
            }
         }

         this.getParent().requestDisallowInterceptTouchEvent(false);
         this.recycleVelocityTracker();
         this.onRelease(var1.getX(), 0);
         Log.d("PileLayout", "onInterceptTouchEvent MotionEvent.ACTION_UP");
      } else {
         Log.d("PileLayout", "onInterceptTouchEvent MotionEvent.ACTION_DOWN");
         this.getParent().requestDisallowInterceptTouchEvent(true);
         this.downX = (int)var1.getX();
         this.downY = (int)var1.getY();
         this.lastX = var1.getX();
         this.scrollMode = 0;
         ObjectAnimator var5 = this.animator;
         if (var5 != null) {
            var5.cancel();
         }

         this.initVelocityTrackerIfNotExists();
         this.mVelocityTracker.addMovement(var1);
         this.animatingView = null;
      }

      return false;
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      var3 = this.getChildCount();

      for (int var8 = 0; var8 < var3; var8++) {
         View var7 = this.getChildAt(var8);
         var5 = this.originX.get(var8);
         int var6 = this.getMeasuredHeight();
         var4 = this.everyHeight;
         var6 = (var6 - var4) / 2;
         var7.layout(var5, var6, this.everyWidth + var5, var4 + var6);
         var7.setPivotX(0.0F);
         var7.setPivotY((float)(this.everyHeight / 2));
         this.adjustScale(var7);
         this.adjustAlpha(var7);
      }
   }

   protected void onMeasure(int var1, int var2) {
      var1 = getDefaultSize(this.getSuggestedMinimumWidth(), var1);
      var2 = (int)((float)(var1 - this.getPaddingLeft() - this.getPaddingRight() - this.interval * 8) / this.displayCount);
      this.everyWidth = var2;
      var2 = (int)((float)var2 * this.sizeRatio);
      this.everyHeight = var2;
      this.setMeasuredDimension(var1, (int)((float)var2 * (this.scaleStep + 1.0F) + (float)this.getPaddingTop() + (float)this.getPaddingBottom()));
      if (this.originX.size() == 0) {
         this.originX.add(0);
         var1 = this.interval;
         this.originX.add(var1);
         var1 = this.interval;
         this.originX.add(var1 * 2);
         var1 = this.interval * 3;
         this.originX.add(var1);
         var2 = (int)((float)var1 + (float)this.everyWidth * (this.scaleStep + 1.0F) + (float)this.interval);
         this.originX.add(var2);
         int var3 = this.everyWidth + var2 + this.interval;
         this.originX.add(var3);
         var3 = var3 + this.everyWidth + this.interval;
         this.originX.add(var3);
         int var5 = var3 + this.everyWidth + this.interval;
         this.originX.add(var5);
         var3 = this.everyWidth;
         int var4 = this.interval;
         this.originX.add(var5 + var3 + var4);
         this.scrollDistanceMax = var2 - var1;
      }
   }

   public boolean onTouchEvent(MotionEvent var1) {
      this.mVelocityTracker.addMovement(var1);
      int var3 = var1.getActionMasked();
      if (var3 != 0) {
         if (var3 != 1) {
            if (var3 == 2) {
               float var2 = (float)((int)var1.getX());
               var3 = (int)(var2 - this.lastX);
               Adapter var5 = this.adapter;
               if (var5 == null) {
                  this.getParent().requestDisallowInterceptTouchEvent(true);
                  return true;
               }

               if (this.currentPosition == var5.getItemCount() - 1 && var3 < 0) {
                  this.getParent().requestDisallowInterceptTouchEvent(false);
                  return true;
               } else {
                  if (this.currentPosition == 0 && var3 > 0) {
                     this.getParent().requestDisallowInterceptTouchEvent(false);
                  } else {
                     StringBuilder var6 = new StringBuilder();
                     var6.append("dx: ");
                     var6.append(var3);
                     Log.d("PileLayout", var6.toString());
                     this.requireScrollChange(var3);
                     this.lastX = var2;
                     Log.d("PileLayout", "MotionEvent.ACTION_MOVE");
                     this.getParent().requestDisallowInterceptTouchEvent(true);
                  }

                  return true;
               }
            }

            if (var3 != 3) {
               return true;
            }
         }

         VelocityTracker var4 = this.mVelocityTracker;
         var4.computeCurrentVelocity(1000, (float)this.mMaximumVelocity);
         var3 = (int)var4.getXVelocity();
         this.recycleVelocityTracker();
         Log.d("PileLayout", "MotionEvent.ACTION_CANCEL");
         this.onRelease(var1.getX(), var3);
         this.getParent().requestDisallowInterceptTouchEvent(false);
      } else {
         this.getParent().requestDisallowInterceptTouchEvent(true);
         Log.d("PileLayout", "MotionEvent.ACTION_DOWN");
      }

      return true;
   }

   public void requestDisallowInterceptTouchEvent(boolean var1) {
      if (var1) {
         this.recycleVelocityTracker();
      }

      super.requestDisallowInterceptTouchEvent(var1);
   }

   public void setAdapter(Adapter var1) {
      this.adapter = var1;
      if (this.everyWidth > 0 && this.everyHeight > 0) {
         this.doBindAdapter();
      }
   }

   public void setAnimateValue(float var1) {
      this.animateValue = var1;
      this.requireScrollChange(Math.round(var1 - (float)this.animatingView.getLeft()));
   }

   public void setCurrentPosition(int var1) {
      int var5 = 0;
      FrameLayout var9 = (FrameLayout)this.getChildAt(0);
      int var6 = this.currentPosition;
      boolean var4 = true;
      if (var6 < var1 && var9.getLeft() >= this.originX.get(1)) {
         FrameLayout var16 = (FrameLayout)this.getChildAt(this.getChildCount() - 1);
         android.view.ViewGroup.LayoutParams var14 = var16.getLayoutParams();
         this.removeViewInLayout(var16);
         this.addViewInLayout(var16, 0, var14);
         var6 = Integer.parseInt(var16.getTag().toString()) - var1;
         var16.setTag(var6);
         if (var6 < 0) {
            var16.setVisibility(4);
         } else {
            var16.setVisibility(0);
            this.adapter.bindView(var16.getChildAt(0), var6);
         }
      } else if (this.currentPosition > var1 && var9.getLeft() <= this.originX.get(0)) {
         android.view.ViewGroup.LayoutParams var10 = var9.getLayoutParams();
         this.removeViewInLayout(var9);
         this.addViewInLayout(var9, -1, var10);
         var6 = Integer.parseInt(var9.getTag().toString()) + var1;
         var9.setTag(var6);
         if (var6 >= this.adapter.getItemCount()) {
            var9.setVisibility(4);
         } else {
            var9.setVisibility(0);
            this.adapter.bindView(var9.getChildAt(0), var6);
         }
      }

      float var3 = (float)(this.getChildAt(3).getLeft() - this.originX.get(3)) / (float)this.scrollDistanceMax;
      float var2 = var3;
      if (var3 < 0.0F) {
         var2 = 0.0F;
      }

      if (Math.round((float)(this.originX.get(2) - this.originX.get(1)) * var2) + this.originX.get(1) >= this.originX.get(2) && this.animatingView != null) {
         this.animator.cancel();
      } else {
         var4 = false;
      }

      while (var5 < var1) {
         View var15 = this.getChildAt(var5);
         if (var4) {
            var15.offsetLeftAndRight(this.originX.get(var5 + 1) - var15.getLeft());
         } else if (var15 != this.animatingView) {
            List var17 = this.originX;
            int var8 = var5 + 1;
            int var7 = Math.round((float)((Integer)var17.get(var8) - this.originX.get(var5)) * var2) + this.originX.get(var5);
            var6 = var7;
            if (var8 < this.originX.size()) {
               var6 = var7;
               if (var7 >= this.originX.get(var8)) {
                  var6 = this.originX.get(var8);
               }
            }

            var15.offsetLeftAndRight(var6 - var15.getLeft());
         }

         this.adjustAlpha(var15);
         this.adjustScale(var15);
         var5++;
      }
   }
}
