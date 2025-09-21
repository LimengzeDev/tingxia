package com.chad.library.adapter.base.diff

import androidx.recyclerview.widget.ListUpdateCallback
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.BaseLoadMoreModule

class BrvahListUpdateCallback(mAdapter: BaseQuickAdapter<*, *>) : ListUpdateCallback {
   private final val mAdapter: BaseQuickAdapter<*, *>

   init {
      this.mAdapter = var1;
   }

   public override fun onChanged(position: Int, count: Int, payload: Any?) {
      this.mAdapter.notifyItemRangeChanged(var1 + this.mAdapter.getHeaderLayoutCount(), var2, var3);
   }

   public override fun onInserted(position: Int, count: Int) {
      this.mAdapter.notifyItemRangeInserted(var1 + this.mAdapter.getHeaderLayoutCount(), var2);
   }

   public override fun onMoved(fromPosition: Int, toPosition: Int) {
      this.mAdapter.notifyItemMoved(var1 + this.mAdapter.getHeaderLayoutCount(), var2 + this.mAdapter.getHeaderLayoutCount());
   }

   public override fun onRemoved(position: Int, count: Int) {
      var var4: BaseLoadMoreModule = this.mAdapter.getMLoadMoreModule$com_github_CymChad_brvah();
      var var3: Boolean = false;
      if (var4 != null && var4.hasLoadMoreView()) {
         var3 = true;
      }

      if (var3 && this.mAdapter.getItemCount() == 0) {
         this.mAdapter.notifyItemRangeRemoved(var1 + this.mAdapter.getHeaderLayoutCount(), var2 + 1);
      } else {
         this.mAdapter.notifyItemRangeRemoved(var1 + this.mAdapter.getHeaderLayoutCount(), var2);
      }
   }
}
