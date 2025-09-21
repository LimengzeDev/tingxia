package com.chad.library.adapter.base.loadmore

import android.view.View
import android.view.ViewGroup
import com.chad.library.R
import com.chad.library.adapter.base.util.AdapterUtilsKt
import com.chad.library.adapter.base.viewholder.BaseViewHolder

class SimpleLoadMoreView : BaseLoadMoreView {
   public override fun getLoadComplete(holder: BaseViewHolder): View {
      return var1.getView(R.id.load_more_load_complete_view);
   }

   public override fun getLoadEndView(holder: BaseViewHolder): View {
      return var1.getView(R.id.load_more_load_end_view);
   }

   public override fun getLoadFailView(holder: BaseViewHolder): View {
      return var1.getView(R.id.load_more_load_fail_view);
   }

   public override fun getLoadingView(holder: BaseViewHolder): View {
      return var1.getView(R.id.load_more_loading_view);
   }

   public override fun getRootView(parent: ViewGroup): View {
      return AdapterUtilsKt.getItemView(var1, R.layout.brvah_quick_view_load_more);
   }
}
