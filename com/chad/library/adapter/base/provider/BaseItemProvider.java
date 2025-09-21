package com.chad.library.adapter.base.provider

import android.content.Context
import android.view.View
import android.view.ViewGroup
import com.chad.library.adapter.base.BaseProviderMultiAdapter
import com.chad.library.adapter.base.util.AdapterUtilsKt
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import java.lang.ref.WeakReference
import java.util.ArrayList

abstract class BaseItemProvider<T> {
   private final val clickViewIds: ArrayList<Int> by LazyKt.lazy(LazyThreadSafetyMode.NONE, <unrepresentable>.INSTANCE)
      private final get() {
         return this.clickViewIds$delegate.getValue() as ArrayList<Integer>;
      }

   public final lateinit var context: Context
      internal set
   public abstract val itemViewType: Int
   public abstract val layoutId: Int
      public abstract get() {
      }

   private final val longClickViewIds: ArrayList<Int> by LazyKt.lazy(LazyThreadSafetyMode.NONE, <unrepresentable>.INSTANCE)
      private final get() {
         return this.longClickViewIds$delegate.getValue() as ArrayList<Integer>;
      }

   private final var weakAdapter: WeakReference<BaseProviderMultiAdapter<Any>>?

   public fun addChildClickViewIds(ids: IntArray) {
      var var3: Int = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         this.getClickViewIds().add(var1[var2]);
      }
   }

   public fun addChildLongClickViewIds(ids: IntArray) {
      var var3: Int = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         this.getLongClickViewIds().add(var1[var2]);
      }
   }

   public abstract fun convert(helper: BaseViewHolder, item: Any) {
   }

   public open fun convert(helper: BaseViewHolder, item: Any, payloads: List<Any>) {
   }

   public open fun getAdapter(): BaseProviderMultiAdapter<Any>? {
      var var2: BaseProviderMultiAdapter;
      if (this.weakAdapter == null) {
         var2 = null;
      } else {
         var2 = this.weakAdapter.get();
      }

      return var2;
   }

   public fun getChildClickViewIds(): ArrayList<Int> {
      return this.getClickViewIds();
   }

   public fun getChildLongClickViewIds(): ArrayList<Int> {
      return this.getLongClickViewIds();
   }

   public open fun onChildClick(helper: BaseViewHolder, view: View, data: Any, position: Int) {
   }

   public open fun onChildLongClick(helper: BaseViewHolder, view: View, data: Any, position: Int): Boolean {
      return false;
   }

   public open fun onClick(helper: BaseViewHolder, view: View, data: Any, position: Int) {
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BaseViewHolder {
      return new BaseViewHolder(AdapterUtilsKt.getItemView(var1, this.getLayoutId()));
   }

   public open fun onLongClick(helper: BaseViewHolder, view: View, data: Any, position: Int): Boolean {
      return false;
   }

   public open fun onViewAttachedToWindow(holder: BaseViewHolder) {
   }

   public open fun onViewDetachedFromWindow(holder: BaseViewHolder) {
   }

   public open fun onViewHolderCreated(viewHolder: BaseViewHolder, viewType: Int) {
   }

   internal fun setAdapter(adapter: BaseProviderMultiAdapter<Any>) {
      this.weakAdapter = new WeakReference<>(var1);
   }
}
