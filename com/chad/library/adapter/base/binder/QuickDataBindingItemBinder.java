package com.chad.library.adapter.base.binder

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.ViewDataBinding
import com.chad.library.adapter.base.viewholder.BaseViewHolder

abstract class QuickDataBindingItemBinder<T, DB extends ViewDataBinding> : BaseItemBinder<T, QuickDataBindingItemBinder.BinderDataBindingHolder<DB>> {
   public abstract fun onCreateDataBinding(layoutInflater: LayoutInflater, parent: ViewGroup, viewType: Int): Any {
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): com.chad.library.adapter.base.binder.QuickDataBindingItemBinder.BinderDataBindingHolder<
         Any
      > {
      var var3: LayoutInflater = LayoutInflater.from(var1.getContext());
      return new QuickDataBindingItemBinder.BinderDataBindingHolder<>(this.onCreateDataBinding(var3, var1, var2));
   }

   class BinderDataBindingHolder<DB extends ViewDataBinding>(dataBinding: Any) : BaseViewHolder {
      private DB dataBinding;

      public final val dataBinding: Any

      init {
         var var2: View = var1.getRoot();
         super(var2);
         this.dataBinding = (DB)var1;
      }
   }
}
