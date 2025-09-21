package com.chad.library.adapter.base.delegate

import android.util.SparseIntArray

abstract class BaseMultiTypeDelegate<T> {
   private final var autoMode: Boolean
   private final var layouts: SparseIntArray
   private final var selfMode: Boolean

   open fun BaseMultiTypeDelegate() {
      this(null, 1, null);
   }

   open fun BaseMultiTypeDelegate(var1: SparseIntArray) {
      this.layouts = var1;
   }

   private fun checkMode(mode: Boolean) {
      if (!(var1 xor true)) {
         throw (new IllegalArgumentException("Don't mess two register mode".toString())) as java.lang.Throwable;
      }
   }

   private fun registerItemType(type: Int, layoutResId: Int) {
      this.layouts.put(var1, var2);
   }

   public fun addItemType(type: Int, layoutResId: Int): BaseMultiTypeDelegate<Any> {
      this.selfMode = true;
      this.checkMode(this.autoMode);
      this.registerItemType(var1, var2);
      return this;
   }

   public fun addItemTypeAutoIncrease(layoutResIds: IntArray): BaseMultiTypeDelegate<Any> {
      this.autoMode = true;
      this.checkMode(this.selfMode);
      var var4: Int = var1.length - 1;
      if (var1.length - 1 >= 0) {
         var var2: Int = 0;

         while (true) {
            var var3: Int = var2 + 1;
            this.registerItemType(var2, var1[var2]);
            if (var3 > var4) {
               break;
            }

            var2 = var3;
         }
      }

      return this;
   }

   public abstract fun getItemType(data: List<Any>, position: Int): Int {
   }

   public fun getLayoutId(viewType: Int): Int {
      var var3: Int = this.layouts.get(var1);
      var var2: Boolean;
      if (var3 != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         return var3;
      } else {
         var var4: StringBuilder = new StringBuilder();
         var4.append("ViewType: ");
         var4.append(var1);
         var4.append(" found layoutResId，please use registerItemType() first!");
         throw (new IllegalArgumentException(var4.toString().toString())) as java.lang.Throwable;
      }
   }
}
