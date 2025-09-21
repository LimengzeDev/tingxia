package com.luck.picture.lib.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.luck.picture.lib.interfaces.OnRecyclerViewPreloadMoreListener;
import com.luck.picture.lib.interfaces.OnRecyclerViewScrollListener;
import com.luck.picture.lib.interfaces.OnRecyclerViewScrollStateListener;

public class RecyclerPreloadView extends RecyclerView {
   private static final int BOTTOM_DEFAULT = 1;
   public static final int BOTTOM_PRELOAD = 2;
   private static final int LIMIT = 150;
   private static final String TAG = "RecyclerPreloadView";
   private boolean isEnabledLoadMore;
   private boolean isInTheBottom = false;
   private int mFirstVisiblePosition;
   private int mLastVisiblePosition;
   private OnRecyclerViewPreloadMoreListener onRecyclerViewPreloadListener;
   private OnRecyclerViewScrollListener onRecyclerViewScrollListener;
   private OnRecyclerViewScrollStateListener onRecyclerViewScrollStateListener;
   private int reachBottomRow;

   public RecyclerPreloadView(Context var1) {
      super(var1);
      this.isEnabledLoadMore = false;
      this.reachBottomRow = 1;
   }

   public RecyclerPreloadView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.isEnabledLoadMore = false;
      this.reachBottomRow = 1;
   }

   public RecyclerPreloadView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.isEnabledLoadMore = false;
      this.reachBottomRow = 1;
   }

   private void setLayoutManagerPosition(LayoutManager var1) {
      if (var1 instanceof GridLayoutManager) {
         GridLayoutManager var2 = (GridLayoutManager)var1;
         this.mFirstVisiblePosition = var2.findFirstVisibleItemPosition();
         this.mLastVisiblePosition = var2.findLastVisibleItemPosition();
      } else if (var1 instanceof LinearLayoutManager) {
         LinearLayoutManager var3 = (LinearLayoutManager)var1;
         this.mFirstVisiblePosition = var3.findFirstVisibleItemPosition();
         this.mLastVisiblePosition = var3.findLastVisibleItemPosition();
      }
   }

   public int getFirstVisiblePosition() {
      return this.mFirstVisiblePosition;
   }

   public int getLastVisiblePosition() {
      return this.mLastVisiblePosition;
   }

   public boolean isEnabledLoadMore() {
      return this.isEnabledLoadMore;
   }

   public void onScrollStateChanged(int var1) {
      super.onScrollStateChanged(var1);
      if (var1 == 0 || var1 == 1) {
         this.setLayoutManagerPosition(this.getLayoutManager());
      }

      OnRecyclerViewScrollListener var2 = this.onRecyclerViewScrollListener;
      if (var2 != null) {
         var2.onScrollStateChanged(var1);
      }

      if (var1 == 0) {
         OnRecyclerViewScrollStateListener var3 = this.onRecyclerViewScrollStateListener;
         if (var3 != null) {
            var3.onScrollSlow();
         }
      }
   }

   public void onScrolled(int var1, int var2) {
      super.onScrolled(var1, var2);
      LayoutManager var5 = this.getLayoutManager();
      if (var5 == null) {
         throw new RuntimeException("LayoutManager is null,Please check it!");
      } else {
         this.setLayoutManagerPosition(var5);
         if (this.onRecyclerViewPreloadListener != null && this.isEnabledLoadMore) {
            Adapter var4 = this.getAdapter();
            if (var4 == null) {
               throw new RuntimeException("Adapter is null,Please check it!");
            }

            int var6;
            label42: {
               if (var5 instanceof GridLayoutManager) {
                  GridLayoutManager var8 = (GridLayoutManager)var5;
                  var6 = var4.getItemCount() / var8.getSpanCount();
                  if (var8.findLastVisibleItemPosition() / var8.getSpanCount() >= var6 - this.reachBottomRow) {
                     var6 = 1;
                     break label42;
                  }
               }

               var6 = 0;
            }

            if (!var6) {
               this.isInTheBottom = false;
            } else if (!this.isInTheBottom) {
               this.onRecyclerViewPreloadListener.onRecyclerViewPreloadMore();
               if (var2 > 0) {
                  this.isInTheBottom = true;
               }
            } else if (var2 == 0) {
               this.isInTheBottom = false;
            }
         }

         OnRecyclerViewScrollListener var7 = this.onRecyclerViewScrollListener;
         if (var7 != null) {
            var7.onScrolled(var1, var2);
         }

         if (this.onRecyclerViewScrollStateListener != null) {
            if (Math.abs(var2) < 150) {
               this.onRecyclerViewScrollStateListener.onScrollSlow();
            } else {
               this.onRecyclerViewScrollStateListener.onScrollFast();
            }
         }
      }
   }

   public void setEnabledLoadMore(boolean var1) {
      this.isEnabledLoadMore = var1;
   }

   public void setLastVisiblePosition(int var1) {
      this.mLastVisiblePosition = var1;
   }

   public void setOnRecyclerViewPreloadListener(OnRecyclerViewPreloadMoreListener var1) {
      this.onRecyclerViewPreloadListener = var1;
   }

   public void setOnRecyclerViewScrollListener(OnRecyclerViewScrollListener var1) {
      this.onRecyclerViewScrollListener = var1;
   }

   public void setOnRecyclerViewScrollStateListener(OnRecyclerViewScrollStateListener var1) {
      this.onRecyclerViewScrollStateListener = var1;
   }

   public void setReachBottomRow(int var1) {
      int var2 = var1;
      if (var1 < 1) {
         var2 = 1;
      }

      this.reachBottomRow = var2;
   }
}
