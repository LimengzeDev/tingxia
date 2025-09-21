package com.chad.library.adapter.base.binder

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.viewbinding.ViewBinding
import com.chad.library.adapter.base.viewholder.BaseViewHolder

abstract class QuickViewBindingItemBinder<T, VB extends ViewBinding> : BaseItemBinder<T, QuickViewBindingItemBinder.BinderVBHolder<VB>> {
   public abstract fun onCreateViewBinding(layoutInflater: LayoutInflater, parent: ViewGroup, viewType: Int): Any {
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): com.chad.library.adapter.base.binder.QuickViewBindingItemBinder.BinderVBHolder<Any> {
      var var3: LayoutInflater = LayoutInflater.from(var1.getContext());
      return new QuickViewBindingItemBinder.BinderVBHolder<>(this.onCreateViewBinding(var3, var1, var2));
   }

   class BinderVBHolder<VB extends ViewBinding>(viewBinding: Any) : BaseViewHolder {
      private VB viewBinding;

      public final val viewBinding: Any

      init {
         var var2: View = var1.getRoot();
         super(var2);
         this.viewBinding = (VB)var1;
      }
   }
}
