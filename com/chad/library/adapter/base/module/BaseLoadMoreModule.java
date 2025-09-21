package com.chad.library.adapter.base.module

import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.listener.LoadMoreListenerImp
import com.chad.library.adapter.base.listener.OnLoadMoreListener
import com.chad.library.adapter.base.loadmore.BaseLoadMoreView
import com.chad.library.adapter.base.loadmore.LoadMoreStatus
import com.chad.library.adapter.base.viewholder.BaseViewHolder

open class BaseLoadMoreModule(baseQuickAdapter: BaseQuickAdapter<*, *>) : LoadMoreListenerImp {
   private final val baseQuickAdapter: BaseQuickAdapter<*, *>
   public final var enableLoadMoreEndClick: Boolean
      internal set
   public final var isAutoLoadMore: Boolean
      internal set
   public final var isEnableLoadMore: Boolean
      internal final set(value) {
         var var2: Boolean = this.hasLoadMoreView();
         this.isEnableLoadMore = var1;
         var1 = this.hasLoadMoreView();
         if (var2) {
            if (!var1) {
               this.baseQuickAdapter.notifyItemRemoved(this.getLoadMoreViewPosition());
            }
         } else if (var1) {
            this.loadMoreStatus = LoadMoreStatus.Complete;
            this.baseQuickAdapter.notifyItemInserted(this.getLoadMoreViewPosition());
         }
      }

   public final var isEnableLoadMoreIfNotFullPage: Boolean
      internal set
   public final var isLoadEndMoreGone: Boolean
      private set
   public final val isLoading: Boolean
      public final get() {
         var var1: Boolean;
         if (this.loadMoreStatus === LoadMoreStatus.Loading) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   public final var loadMoreStatus: LoadMoreStatus
      private set
   public final var loadMoreView: BaseLoadMoreView
      internal set
   public final val loadMoreViewPosition: Int
      public final get() {
         if (this.baseQuickAdapter.hasEmptyView()) {
            return -1;
         } else {
            var var1: BaseQuickAdapter = this.baseQuickAdapter;
            return this.baseQuickAdapter.getHeaderLayoutCount() + var1.getData().size() + var1.getFooterLayoutCount();
         }
      }

   private final var mLoadMoreListener: OnLoadMoreListener?
   private final var mNextLoadEnable: Boolean
   public final var preLoadNumber: Int
      internal final set(value) {
         if (var1 > 1) {
            this.preLoadNumber = var1;
         }
      }


   init {
      this.baseQuickAdapter = var1;
      this.mNextLoadEnable = true;
      this.loadMoreStatus = LoadMoreStatus.Complete;
      this.loadMoreView = LoadMoreModuleConfig.getDefLoadMoreView();
      this.isAutoLoadMore = true;
      this.isEnableLoadMoreIfNotFullPage = true;
      this.preLoadNumber = 1;
   }

   @JvmStatic
   fun `checkDisableLoadMoreIfNotFullPage$lambda-4`(var0: BaseLoadMoreModule, var1: RecyclerView.LayoutManager) {
      if (var0.isFullScreen(var1 as LinearLayoutManager)) {
         var0.mNextLoadEnable = true;
      }
   }

   @JvmStatic
   fun `checkDisableLoadMoreIfNotFullPage$lambda-5`(var0: RecyclerView.LayoutManager, var1: BaseLoadMoreModule) {
      var var3: IntArray = new int[(var0 as StaggeredGridLayoutManager).getSpanCount()];
      (var0 as StaggeredGridLayoutManager).findLastCompletelyVisibleItemPositions(var3);
      if (var1.getTheBiggestNumber(var3) + 1 != var1.baseQuickAdapter.getItemCount()) {
         var1.mNextLoadEnable = true;
      }
   }

   private fun getTheBiggestNumber(numbers: IntArray?): Int {
      var var2: Int = -1;
      var var4: Int = -1;
      if (var1 != null) {
         var var7: Boolean;
         if (var1.length == 0) {
            var7 = 1;
         } else {
            var7 = 0;
         }

         if (var7) {
            var4 = -1;
         } else {
            var var6: Int = var1.length;
            var7 = 0;

            while (true) {
               var4 = var2;
               if (var7 >= var6) {
                  break;
               }

               var var5: Int = var1[var7];
               var4 = var7 + 1;
               var7 += 1;
               if (var5 > var2) {
                  var2 = var5;
                  var7 = var4;
               }
            }
         }
      }

      return var4;
   }

   private fun invokeLoadMoreListener() {
      this.loadMoreStatus = LoadMoreStatus.Loading;
      var var1: RecyclerView = this.baseQuickAdapter.getRecyclerViewOrNull();
      var var2: java.lang.Boolean;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = var1.post(new BaseLoadMoreModule$$ExternalSyntheticLambda2(this));
      }

      if (var2 == null && this.mLoadMoreListener != null) {
         this.mLoadMoreListener.onLoadMore();
      }
   }

   @JvmStatic
   fun `invokeLoadMoreListener$lambda-3$lambda-2`(var0: BaseLoadMoreModule) {
      if (var0.mLoadMoreListener != null) {
         var0.mLoadMoreListener.onLoadMore();
      }
   }

   private fun isFullScreen(llm: LinearLayoutManager): Boolean {
      var var2: Int = var1.findLastCompletelyVisibleItemPosition();
      var var3: Boolean = true;
      if (var2 + 1 == this.baseQuickAdapter.getItemCount()) {
         if (var1.findFirstCompletelyVisibleItemPosition() != 0) {
            var3 = true;
         } else {
            var3 = false;
         }
      }

      return var3;
   }

   @JvmStatic
   fun `setupViewHolder$lambda-1`(var0: BaseLoadMoreModule, var1: View) {
      if (var0.getLoadMoreStatus() === LoadMoreStatus.Fail) {
         var0.loadMoreToLoading();
      } else if (var0.getLoadMoreStatus() === LoadMoreStatus.Complete) {
         var0.loadMoreToLoading();
      } else if (var0.getEnableLoadMoreEndClick() && var0.getLoadMoreStatus() === LoadMoreStatus.End) {
         var0.loadMoreToLoading();
      }
   }

   internal fun autoLoadMore(position: Int) {
      if (this.isAutoLoadMore) {
         if (this.hasLoadMoreView()) {
            if (var1 >= this.baseQuickAdapter.getItemCount() - this.preLoadNumber) {
               if (this.loadMoreStatus === LoadMoreStatus.Complete) {
                  if (this.loadMoreStatus != LoadMoreStatus.Loading) {
                     if (this.mNextLoadEnable) {
                        this.invokeLoadMoreListener();
                     }
                  }
               }
            }
         }
      }
   }

   public fun checkDisableLoadMoreIfNotFullPage() {
      if (!this.isEnableLoadMoreIfNotFullPage) {
         this.mNextLoadEnable = false;
         var var2: RecyclerView = this.baseQuickAdapter.getRecyclerViewOrNull();
         if (var2 != null) {
            var var1: RecyclerView.LayoutManager = var2.getLayoutManager();
            if (var1 != null) {
               if (var1 is LinearLayoutManager) {
                  var2.postDelayed(new BaseLoadMoreModule$$ExternalSyntheticLambda3(this, var1), 50L);
               } else if (var1 is StaggeredGridLayoutManager) {
                  var2.postDelayed(new BaseLoadMoreModule$$ExternalSyntheticLambda1(var1, this), 50L);
               }
            }
         }
      }
   }

   public fun hasLoadMoreView(): Boolean {
      if (this.mLoadMoreListener == null || !this.isEnableLoadMore) {
         return false;
      } else {
         return (this.loadMoreStatus != LoadMoreStatus.End || !this.isLoadEndMoreGone) && this.baseQuickAdapter.getData().isEmpty() xor true;
      }
   }

   public fun loadMoreComplete() {
      if (this.hasLoadMoreView()) {
         this.loadMoreStatus = LoadMoreStatus.Complete;
         this.baseQuickAdapter.notifyItemChanged(this.getLoadMoreViewPosition());
         this.checkDisableLoadMoreIfNotFullPage();
      }
   }

   fun loadMoreEnd() {
      loadMoreEnd$default(this, false, 1, null);
   }

   public fun loadMoreEnd(gone: Boolean) {
      if (this.hasLoadMoreView()) {
         this.isLoadEndMoreGone = var1;
         this.loadMoreStatus = LoadMoreStatus.End;
         if (var1) {
            this.baseQuickAdapter.notifyItemRemoved(this.getLoadMoreViewPosition());
         } else {
            this.baseQuickAdapter.notifyItemChanged(this.getLoadMoreViewPosition());
         }
      }
   }

   public fun loadMoreFail() {
      if (this.hasLoadMoreView()) {
         this.loadMoreStatus = LoadMoreStatus.Fail;
         this.baseQuickAdapter.notifyItemChanged(this.getLoadMoreViewPosition());
      }
   }

   public fun loadMoreToLoading() {
      if (this.loadMoreStatus != LoadMoreStatus.Loading) {
         this.loadMoreStatus = LoadMoreStatus.Loading;
         this.baseQuickAdapter.notifyItemChanged(this.getLoadMoreViewPosition());
         this.invokeLoadMoreListener();
      }
   }

   internal fun reset() {
      if (this.mLoadMoreListener != null) {
         this.setEnableLoadMore(true);
         this.loadMoreStatus = LoadMoreStatus.Complete;
      }
   }

   public override fun setOnLoadMoreListener(listener: OnLoadMoreListener?) {
      this.mLoadMoreListener = var1;
      this.setEnableLoadMore(true);
   }

   internal fun setupViewHolder(viewHolder: BaseViewHolder) {
      var1.itemView.setOnClickListener(new BaseLoadMoreModule$$ExternalSyntheticLambda0(this));
   }
}
