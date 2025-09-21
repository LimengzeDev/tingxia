package com.chad.library.adapter.base

import android.view.ViewGroup
import com.chad.library.adapter.base.delegate.BaseMultiTypeDelegate
import com.chad.library.adapter.base.viewholder.BaseViewHolder

abstract class BaseDelegateMultiAdapter<T, VH extends BaseViewHolder> : BaseQuickAdapter<T, VH> {
   private final var mMultiTypeDelegate: BaseMultiTypeDelegate<Any>?

   open fun BaseDelegateMultiAdapter() {
      this(null, 1, null);
   }

   open fun BaseDelegateMultiAdapter(var1: MutableList<T>) {
      super(0, var1);
   }

   protected override fun getDefItemViewType(position: Int): Int {
      var var2: BaseMultiTypeDelegate = this.getMultiTypeDelegate();
      if (var2 != null) {
         return var2.getItemType(this.getData(), var1);
      } else {
         throw (new IllegalStateException("Please use setMultiTypeDelegate first!".toString())) as java.lang.Throwable;
      }
   }

   public fun getMultiTypeDelegate(): BaseMultiTypeDelegate<Any>? {
      return this.mMultiTypeDelegate;
   }

   protected override fun onCreateDefViewHolder(parent: ViewGroup, viewType: Int): Any {
      var var3: BaseMultiTypeDelegate = this.getMultiTypeDelegate();
      if (var3 != null) {
         return this.createBaseViewHolder(var1, var3.getLayoutId(var2));
      } else {
         throw (new IllegalStateException("Please use setMultiTypeDelegate first!".toString())) as java.lang.Throwable;
      }
   }

   public fun setMultiTypeDelegate(multiTypeDelegate: BaseMultiTypeDelegate<Any>) {
      this.mMultiTypeDelegate = var1;
   }
}
