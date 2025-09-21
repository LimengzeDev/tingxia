package com.scwang.smart.refresh.layout.simple;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.RelativeLayout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshComponent;
import com.scwang.smart.refresh.layout.api.RefreshFooter;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshKernel;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.constant.SpinnerStyle;

public abstract class SimpleComponent extends RelativeLayout implements RefreshComponent {
   protected SpinnerStyle mSpinnerStyle;
   protected RefreshComponent mWrappedInternal;
   protected View mWrappedView;

   protected SimpleComponent(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   protected SimpleComponent(View var1) {
      RefreshComponent var2;
      if (var1 instanceof RefreshComponent) {
         var2 = (RefreshComponent)var1;
      } else {
         var2 = null;
      }

      this(var1, var2);
   }

   protected SimpleComponent(View var1, RefreshComponent var2) {
      super(var1.getContext(), null, 0);
      this.mWrappedView = var1;
      this.mWrappedInternal = var2;
      if (this instanceof RefreshFooter && var2 instanceof RefreshHeader && var2.getSpinnerStyle() == SpinnerStyle.MatchLayout) {
         var2.getView().setScaleY(-1.0F);
      } else if (this instanceof RefreshHeader) {
         RefreshComponent var3 = this.mWrappedInternal;
         if (var3 instanceof RefreshFooter && var3.getSpinnerStyle() == SpinnerStyle.MatchLayout) {
            var2.getView().setScaleY(-1.0F);
         }
      }
   }

   @Override
   public boolean equals(Object var1) {
      boolean var3 = super.equals(var1);
      boolean var2 = true;
      if (!var3) {
         if (var1 instanceof RefreshComponent) {
            if (this.getView() != ((RefreshComponent)var1).getView()) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      } else {
         return true;
      }
   }

   @Override
   public SpinnerStyle getSpinnerStyle() {
      SpinnerStyle var3 = this.mSpinnerStyle;
      if (var3 != null) {
         return var3;
      } else {
         RefreshComponent var5 = this.mWrappedInternal;
         if (var5 != null && var5 != this) {
            return var5.getSpinnerStyle();
         } else {
            View var6 = this.mWrappedView;
            if (var6 != null) {
               LayoutParams var7 = var6.getLayoutParams();
               if (var7 instanceof SmartRefreshLayout.LayoutParams) {
                  SpinnerStyle var4 = ((SmartRefreshLayout.LayoutParams)var7).spinnerStyle;
                  this.mSpinnerStyle = var4;
                  if (var4 != null) {
                     return var4;
                  }
               }

               if (var7 != null && (var7.height == 0 || var7.height == -1)) {
                  for (SpinnerStyle var8 : SpinnerStyle.values) {
                     if (var8.scale) {
                        this.mSpinnerStyle = var8;
                        return var8;
                     }
                  }
               }
            }

            var3 = SpinnerStyle.Translate;
            this.mSpinnerStyle = var3;
            return var3;
         }
      }
   }

   @Override
   public View getView() {
      View var2 = this.mWrappedView;
      Object var1 = var2;
      if (var2 == null) {
         var1 = this;
      }

      return (View)var1;
   }

   @Override
   public boolean isSupportHorizontalDrag() {
      RefreshComponent var2 = this.mWrappedInternal;
      boolean var1;
      if (var2 != null && var2 != this && var2.isSupportHorizontalDrag()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public int onFinish(RefreshLayout var1, boolean var2) {
      RefreshComponent var3 = this.mWrappedInternal;
      return var3 != null && var3 != this ? var3.onFinish(var1, var2) : 0;
   }

   @Override
   public void onHorizontalDrag(float var1, int var2, int var3) {
      RefreshComponent var4 = this.mWrappedInternal;
      if (var4 != null && var4 != this) {
         var4.onHorizontalDrag(var1, var2, var3);
      }
   }

   @Override
   public void onInitialized(RefreshKernel var1, int var2, int var3) {
      RefreshComponent var4 = this.mWrappedInternal;
      if (var4 != null && var4 != this) {
         var4.onInitialized(var1, var2, var3);
      } else {
         View var5 = this.mWrappedView;
         if (var5 != null) {
            LayoutParams var6 = var5.getLayoutParams();
            if (var6 instanceof SmartRefreshLayout.LayoutParams) {
               var1.requestDrawBackgroundFor(this, ((SmartRefreshLayout.LayoutParams)var6).backgroundColor);
            }
         }
      }
   }

   @Override
   public void onMoving(boolean var1, float var2, int var3, int var4, int var5) {
      RefreshComponent var6 = this.mWrappedInternal;
      if (var6 != null && var6 != this) {
         var6.onMoving(var1, var2, var3, var4, var5);
      }
   }

   @Override
   public void onReleased(RefreshLayout var1, int var2, int var3) {
      RefreshComponent var4 = this.mWrappedInternal;
      if (var4 != null && var4 != this) {
         var4.onReleased(var1, var2, var3);
      }
   }

   @Override
   public void onStartAnimator(RefreshLayout var1, int var2, int var3) {
      RefreshComponent var4 = this.mWrappedInternal;
      if (var4 != null && var4 != this) {
         var4.onStartAnimator(var1, var2, var3);
      }
   }

   @Override
   public void onStateChanged(RefreshLayout var1, RefreshState var2, RefreshState var3) {
      RefreshComponent var6 = this.mWrappedInternal;
      if (var6 != null && var6 != this) {
         RefreshState var4;
         RefreshState var5;
         if (this instanceof RefreshFooter && var6 instanceof RefreshHeader) {
            RefreshState var9 = var2;
            if (var2.isFooter) {
               var9 = var2.toHeader();
            }

            var4 = var9;
            var5 = var3;
            if (var3.isFooter) {
               var5 = var3.toHeader();
               var4 = var9;
            }
         } else {
            var4 = var2;
            var5 = var3;
            if (this instanceof RefreshHeader) {
               var4 = var2;
               var5 = var3;
               if (var6 instanceof RefreshFooter) {
                  RefreshState var8 = var2;
                  if (var2.isHeader) {
                     var8 = var2.toFooter();
                  }

                  var4 = var8;
                  var5 = var3;
                  if (var3.isHeader) {
                     var5 = var3.toFooter();
                     var4 = var8;
                  }
               }
            }
         }

         RefreshComponent var7 = this.mWrappedInternal;
         if (var7 != null) {
            var7.onStateChanged(var1, var4, var5);
         }
      }
   }

   public boolean setNoMoreData(boolean var1) {
      RefreshComponent var2 = this.mWrappedInternal;
      if (var2 instanceof RefreshFooter && ((RefreshFooter)var2).setNoMoreData(var1)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public void setPrimaryColors(int... var1) {
      RefreshComponent var2 = this.mWrappedInternal;
      if (var2 != null && var2 != this) {
         var2.setPrimaryColors(var1);
      }
   }
}
