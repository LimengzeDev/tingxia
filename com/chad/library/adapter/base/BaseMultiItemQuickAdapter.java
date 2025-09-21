package com.chad.library.adapter.base

import android.util.SparseIntArray
import android.view.ViewGroup
import com.chad.library.adapter.base.entity.MultiItemEntity
import com.chad.library.adapter.base.viewholder.BaseViewHolder

abstract class BaseMultiItemQuickAdapter<T extends MultiItemEntity, VH extends BaseViewHolder> : BaseQuickAdapter<T, VH> {
   private final val layouts: SparseIntArray by LazyKt.lazy(LazyThreadSafetyMode.NONE, <unrepresentable>.INSTANCE)
      private final get() {
         return this.layouts$delegate.getValue() as SparseIntArray;
      }


   open fun BaseMultiItemQuickAdapter() {
      this(null, 1, null);
   }

   open fun BaseMultiItemQuickAdapter(var1: MutableList<T>) {
      super(0, var1);
   }

   protected fun addItemType(type: Int, layoutResId: Int) {
      this.getLayouts().put(var1, var2);
   }

   protected override fun getDefItemViewType(position: Int): Int {
      return this.getData().get(var1).getItemType();
   }

   protected override fun onCreateDefViewHolder(parent: ViewGroup, viewType: Int): Any {
      var var4: Int = this.getLayouts().get(var2);
      var var3: Boolean;
      if (var4 != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         return this.createBaseViewHolder(var1, var4);
      } else {
         var var5: StringBuilder = new StringBuilder();
         var5.append("ViewType: ");
         var5.append(var2);
         var5.append(" found layoutResId，please use addItemType() first!");
         throw (new IllegalArgumentException(var5.toString().toString())) as java.lang.Throwable;
      }
   }
}
