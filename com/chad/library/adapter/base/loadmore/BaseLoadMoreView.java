package com.chad.library.adapter.base.loadmore

import android.view.View
import android.view.ViewGroup
import com.chad.library.adapter.base.viewholder.BaseViewHolder

abstract class BaseLoadMoreView {
   private fun View.isVisible(visible: Boolean) {
      var var3: Byte;
      if (var2) {
         var3 = 0;
      } else {
         var3 = 8;
      }

      var1.setVisibility(var3);
   }

   public open fun convert(holder: BaseViewHolder, position: Int, loadMoreStatus: LoadMoreStatus) {
      var2 = BaseLoadMoreView.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 == 4) {
                  this.isVisible(this.getLoadingView(var1), false);
                  this.isVisible(this.getLoadComplete(var1), false);
                  this.isVisible(this.getLoadFailView(var1), false);
                  this.isVisible(this.getLoadEndView(var1), true);
               }
            } else {
               this.isVisible(this.getLoadingView(var1), false);
               this.isVisible(this.getLoadComplete(var1), false);
               this.isVisible(this.getLoadFailView(var1), true);
               this.isVisible(this.getLoadEndView(var1), false);
            }
         } else {
            this.isVisible(this.getLoadingView(var1), true);
            this.isVisible(this.getLoadComplete(var1), false);
            this.isVisible(this.getLoadFailView(var1), false);
            this.isVisible(this.getLoadEndView(var1), false);
         }
      } else {
         this.isVisible(this.getLoadingView(var1), false);
         this.isVisible(this.getLoadComplete(var1), true);
         this.isVisible(this.getLoadFailView(var1), false);
         this.isVisible(this.getLoadEndView(var1), false);
      }
   }

   public abstract fun getLoadComplete(holder: BaseViewHolder): View {
   }

   public abstract fun getLoadEndView(holder: BaseViewHolder): View {
   }

   public abstract fun getLoadFailView(holder: BaseViewHolder): View {
   }

   public abstract fun getLoadingView(holder: BaseViewHolder): View {
   }

   public abstract fun getRootView(parent: ViewGroup): View {
   }
}
