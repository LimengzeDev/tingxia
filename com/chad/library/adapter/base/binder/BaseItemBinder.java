package com.chad.library.adapter.base.binder

import android.content.Context
import android.view.View
import android.view.ViewGroup
import com.chad.library.adapter.base.BaseBinderAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import java.util.ArrayList

abstract class BaseItemBinder<T, VH extends BaseViewHolder> {
   internal final var _adapter: BaseBinderAdapter?
   internal final var _context: Context?
   public final val adapter: BaseBinderAdapter
      public final get() {
         var var1: BaseBinderAdapter = this._adapter;
         if (this._adapter != null) {
            return var1;
         } else {
            var var2: StringBuilder = new StringBuilder();
            var2.append("This ");
            var2.append(this);
            var2.append(" has not been attached to BaseBinderAdapter yet.\n                    You should not call the method before addItemBinder().");
            throw (new IllegalStateException(var2.toString().toString())) as java.lang.Throwable;
         }
      }

   private final val clickViewIds: ArrayList<Int> by LazyKt.lazy(LazyThreadSafetyMode.NONE, <unrepresentable>.INSTANCE)
      private final get() {
         return this.clickViewIds$delegate.getValue() as ArrayList<Integer>;
      }

   public final val context: Context
      public final get() {
         var var1: Context = this._context;
         if (this._context != null) {
            return var1;
         } else {
            var var2: StringBuilder = new StringBuilder();
            var2.append("This ");
            var2.append(this);
            var2.append(" has not been attached to BaseBinderAdapter yet.\n                    You should not call the method before onCreateViewHolder().");
            throw (new IllegalStateException(var2.toString().toString())) as java.lang.Throwable;
         }
      }

   public final val data: MutableList<Any>
      public final get() {
         return this.getAdapter().getData();
      }

   private final val longClickViewIds: ArrayList<Int> by LazyKt.lazy(LazyThreadSafetyMode.NONE, <unrepresentable>.INSTANCE)
      private final get() {
         return this.longClickViewIds$delegate.getValue() as ArrayList<Integer>;
      }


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

   public abstract fun convert(holder: Any, data: Any) {
   }

   public open fun convert(holder: Any, data: Any, payloads: List<Any>) {
   }

   public fun getChildClickViewIds(): ArrayList<Int> {
      return this.getClickViewIds();
   }

   public fun getChildLongClickViewIds(): ArrayList<Int> {
      return this.getLongClickViewIds();
   }

   public open fun onChildClick(holder: Any, view: View, data: Any, position: Int) {
   }

   public open fun onChildLongClick(holder: Any, view: View, data: Any, position: Int): Boolean {
      return false;
   }

   public open fun onClick(holder: Any, view: View, data: Any, position: Int) {
   }

   public abstract fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Any {
   }

   public open fun onFailedToRecycleView(holder: Any): Boolean {
      return false;
   }

   public open fun onLongClick(holder: Any, view: View, data: Any, position: Int): Boolean {
      return false;
   }

   public open fun onViewAttachedToWindow(holder: Any) {
   }

   public open fun onViewDetachedFromWindow(holder: Any) {
   }
}
