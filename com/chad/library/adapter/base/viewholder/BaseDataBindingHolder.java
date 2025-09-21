package com.chad.library.adapter.base.viewholder

import android.view.View
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding

open class BaseDataBindingHolder<BD extends ViewDataBinding>(view: View) : BaseViewHolder(var1) {
   private BD dataBinding;

   public final val dataBinding: Any?

   init {
      this.dataBinding = DataBindingUtil.bind(var1);
   }
}
