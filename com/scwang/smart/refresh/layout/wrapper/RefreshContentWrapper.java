package com.scwang.smart.refresh.layout.wrapper;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.viewpager.widget.ViewPager;
import com.scwang.smart.refresh.layout.api.RefreshContent;
import com.scwang.smart.refresh.layout.api.RefreshKernel;
import com.scwang.smart.refresh.layout.kernel.R;
import com.scwang.smart.refresh.layout.listener.CoordinatorLayoutListener;
import com.scwang.smart.refresh.layout.listener.ScrollBoundaryDecider;
import com.scwang.smart.refresh.layout.simple.SimpleBoundaryDecider;
import com.scwang.smart.refresh.layout.util.DesignUtil;
import com.scwang.smart.refresh.layout.util.SmartUtil;
import java.util.LinkedList;
import java.util.List;

public class RefreshContentWrapper implements RefreshContent, CoordinatorLayoutListener, AnimatorUpdateListener {
   protected SimpleBoundaryDecider mBoundaryAdapter;
   protected View mContentView;
   protected boolean mEnableLoadMore;
   protected boolean mEnableRefresh;
   protected View mFixedFooter;
   protected View mFixedHeader;
   protected int mLastSpinner = 0;
   protected View mOriginalContentView;
   protected View mScrollableView;

   public RefreshContentWrapper(View var1) {
      this.mEnableRefresh = true;
      this.mEnableLoadMore = true;
      this.mBoundaryAdapter = new SimpleBoundaryDecider();
      this.mScrollableView = var1;
      this.mOriginalContentView = var1;
      this.mContentView = var1;
   }

   @Override
   public boolean canLoadMore() {
      boolean var1;
      if (this.mEnableLoadMore && this.mBoundaryAdapter.canLoadMore(this.mContentView)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean canRefresh() {
      boolean var1;
      if (this.mEnableRefresh && this.mBoundaryAdapter.canRefresh(this.mContentView)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected void findScrollableView(View var1, RefreshKernel var2) {
      boolean var4 = this.mContentView.isInEditMode();
      View var5 = null;

      while (var5 == null || var5 instanceof NestedScrollingParent && !(var5 instanceof NestedScrollingChild)) {
         boolean var3;
         if (var5 == null) {
            var3 = true;
         } else {
            var3 = false;
         }

         var1 = this.findScrollableViewInternal(var1, var3);
         if (var1 == var5) {
            break;
         }

         if (!var4) {
            DesignUtil.checkCoordinatorLayout(var1, var2, this);
         }

         var5 = var1;
      }

      if (var5 != null) {
         this.mScrollableView = var5;
      }
   }

   protected View findScrollableViewByPoint(View var1, PointF var2, View var3) {
      if (var1 instanceof ViewGroup && var2 != null) {
         ViewGroup var7 = (ViewGroup)var1;
         int var4 = var7.getChildCount();

         for (PointF var6 = new PointF(); var4 > 0; var4--) {
            View var5 = var7.getChildAt(var4 - 1);
            if (SmartUtil.isTransformedTouchPointInView(var7, var5, var2.x, var2.y, var6)) {
               if (!(var5 instanceof ViewPager) && SmartUtil.isContentView(var5)) {
                  return var5;
               }

               var2.offset(var6.x, var6.y);
               var1 = this.findScrollableViewByPoint(var5, var2, var3);
               var2.offset(-var6.x, -var6.y);
               return var1;
            }
         }
      }

      return var3;
   }

   protected View findScrollableViewInternal(View var1, boolean var2) {
      LinkedList var7 = new LinkedList();
      List var6 = var7;
      var6.add(var1);
      View var4 = null;

      while (var6.size() > 0 && var4 == null) {
         View var5 = (View)var7.poll();
         if (var5 != null) {
            if ((var2 || var5 != var1) && SmartUtil.isContentView(var5)) {
               var4 = var5;
            } else if (var5 instanceof ViewGroup) {
               ViewGroup var8 = (ViewGroup)var5;

               for (int var3 = 0; var3 < var8.getChildCount(); var3++) {
                  var6.add(var8.getChildAt(var3));
               }
            }
         }
      }

      if (var4 != null) {
         var1 = var4;
      }

      return var1;
   }

   @Override
   public View getScrollableView() {
      return this.mScrollableView;
   }

   @Override
   public View getView() {
      return this.mContentView;
   }

   @Override
   public void moveSpinner(int var1, int var2, int var3) {
      boolean var4;
      label42: {
         var4 = true;
         if (var2 != -1) {
            View var5 = this.mOriginalContentView.findViewById(var2);
            if (var5 != null) {
               if (var1 > 0) {
                  var5.setTranslationY((float)var1);
                  var6 = true;
                  break label42;
               }

               if (var5.getTranslationY() > 0.0F) {
                  var5.setTranslationY(0.0F);
               }
            }
         }

         var6 = false;
      }

      if (var3 != -1) {
         View var7 = this.mOriginalContentView.findViewById(var3);
         if (var7 != null) {
            if (var1 < 0) {
               var7.setTranslationY((float)var1);
               var6 = var4;
            } else if (var7.getTranslationY() < 0.0F) {
               var7.setTranslationY(0.0F);
            }
         }
      }

      if (!var6) {
         this.mOriginalContentView.setTranslationY((float)var1);
      } else {
         this.mOriginalContentView.setTranslationY(0.0F);
      }

      View var8 = this.mFixedHeader;
      if (var8 != null) {
         var8.setTranslationY((float)Math.max(0, var1));
      }

      var8 = this.mFixedFooter;
      if (var8 != null) {
         var8.setTranslationY((float)Math.min(0, var1));
      }
   }

   @Override
   public void onActionDown(MotionEvent var1) {
      PointF var2 = new PointF(var1.getX(), var1.getY());
      var2.offset((float)(-this.mContentView.getLeft()), (float)(-this.mContentView.getTop()));
      View var4 = this.mScrollableView;
      View var3 = this.mContentView;
      if (var4 != var3) {
         this.mScrollableView = this.findScrollableViewByPoint(var3, var2, var4);
      }

      if (this.mScrollableView == this.mContentView) {
         this.mBoundaryAdapter.mActionEvent = null;
      } else {
         this.mBoundaryAdapter.mActionEvent = var2;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void onAnimationUpdate(ValueAnimator var1) {
      int var3 = (Integer)var1.getAnimatedValue();

      label26:
      try {
         float var2 = (float)(var3 - this.mLastSpinner) * this.mScrollableView.getScaleY();
         View var6 = this.mScrollableView;
         if (var6 instanceof AbsListView) {
            SmartUtil.scrollListBy((AbsListView)var6, (int)var2);
         } else {
            var6.scrollBy(0, (int)var2);
         }
      } catch (Throwable var5) {
         var5.printStackTrace();
         break label26;
      }

      this.mLastSpinner = var3;
   }

   @Override
   public void onCoordinatorUpdate(boolean var1, boolean var2) {
      this.mEnableRefresh = var1;
      this.mEnableLoadMore = var2;
   }

   @Override
   public AnimatorUpdateListener scrollContentWhenFinished(int var1) {
      View var2 = this.mScrollableView;
      if (var2 == null || var1 == 0 || (var1 >= 0 || !var2.canScrollVertically(1)) && (var1 <= 0 || !this.mScrollableView.canScrollVertically(-1))) {
         return null;
      } else {
         this.mLastSpinner = var1;
         return this;
      }
   }

   @Override
   public void setEnableLoadMoreWhenContentNotFull(boolean var1) {
      this.mBoundaryAdapter.mEnableLoadMoreWhenContentNotFull = var1;
   }

   @Override
   public void setScrollBoundaryDecider(ScrollBoundaryDecider var1) {
      if (var1 instanceof SimpleBoundaryDecider) {
         this.mBoundaryAdapter = (SimpleBoundaryDecider)var1;
      } else {
         this.mBoundaryAdapter.boundary = var1;
      }
   }

   @Override
   public void setUpComponent(RefreshKernel var1, View var2, View var3) {
      this.findScrollableView(this.mContentView, var1);
      if (var2 != null || var3 != null) {
         this.mFixedHeader = var2;
         this.mFixedFooter = var3;
         FrameLayout var5 = new FrameLayout(this.mContentView.getContext());
         int var4 = var1.getRefreshLayout().getLayout().indexOfChild(this.mContentView);
         var1.getRefreshLayout().getLayout().removeView(this.mContentView);
         var5.addView(this.mContentView, 0, new LayoutParams(-1, -1));
         LayoutParams var6 = this.mContentView.getLayoutParams();
         var1.getRefreshLayout().getLayout().addView(var5, var4, var6);
         this.mContentView = var5;
         if (var2 != null) {
            var2.setTag(R.id.srl_tag, "fixed-top");
            LayoutParams var7 = var2.getLayoutParams();
            ViewGroup var12 = (ViewGroup)var2.getParent();
            var4 = var12.indexOfChild(var2);
            var12.removeView(var2);
            var7.height = SmartUtil.measureViewHeight(var2);
            var12.addView(new Space(this.mContentView.getContext()), var4, var7);
            var5.addView(var2, 1, var7);
         }

         if (var3 != null) {
            var3.setTag(R.id.srl_tag, "fixed-bottom");
            LayoutParams var9 = var3.getLayoutParams();
            ViewGroup var13 = (ViewGroup)var3.getParent();
            var4 = var13.indexOfChild(var3);
            var13.removeView(var3);
            android.widget.FrameLayout.LayoutParams var8 = new android.widget.FrameLayout.LayoutParams(var9);
            var9.height = SmartUtil.measureViewHeight(var3);
            var13.addView(new Space(this.mContentView.getContext()), var4, var9);
            var8.gravity = 80;
            var5.addView(var3, 1, var8);
         }
      }
   }
}
