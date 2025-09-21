package com.chad.library.adapter.base.binder

import android.view.ViewGroup
import com.chad.library.adapter.base.util.AdapterUtilsKt
import com.chad.library.adapter.base.viewholder.BaseViewHolder

abstract class QuickItemBinder<T> : BaseItemBinder<T, BaseViewHolder> {
   public abstract fun getLayoutId(): Int {
   }

   public override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BaseViewHolder {
      return new BaseViewHolder(AdapterUtilsKt.getItemView(var1, this.getLayoutId()));
   }
}
