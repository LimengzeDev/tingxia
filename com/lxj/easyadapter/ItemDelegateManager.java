package com.lxj.easyadapter

import android.util.SparseArray
import kotlin.jvm.internal.Intrinsics

class ItemDelegateManager<T> {
   private final var delegates: SparseArray<ItemDelegate<Any>> = new SparseArray()
   public final val itemViewDelegateCount: Int
      public final get() {
         return this.delegates.size();
      }



   public fun addDelegate(viewType: Int, delegate: ItemDelegate<Any>): ItemDelegateManager<Any> {
      Intrinsics.checkParameterIsNotNull(var2, "delegate");
      if (this.delegates.get(var1) == null) {
         this.delegates.put(var1, var2);
         return this;
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append("An ItemDelegate is already registered for the viewType = ");
         var3.append(var1);
         var3.append(". Already registered ItemDelegate is ");
         var3.append(this.delegates.get(var1) as ItemDelegate);
         throw (new IllegalArgumentException(var3.toString())) as java.lang.Throwable;
      }
   }

   public fun addDelegate(delegate: ItemDelegate<Any>): ItemDelegateManager<Any> {
      Intrinsics.checkParameterIsNotNull(var1, "delegate");
      this.delegates.put(this.delegates.size(), var1);
      return this;
   }

   public fun convert(holder: ViewHolder, item: Any, position: Int) {
      Intrinsics.checkParameterIsNotNull(var1, "holder");
      var var5: Int = this.delegates.size();

      for (int var4 = 0; var4 < var5; var4++) {
         var var6: ItemDelegate = this.delegates.valueAt(var4) as ItemDelegate;
         if (var6.isThisType(var2, var3)) {
            var6.bind(var1, var2, var3);
            return;
         }
      }

      var var7: StringBuilder = new StringBuilder();
      var7.append("No ItemDelegateManager added that matches position=");
      var7.append(var3);
      var7.append(" in data source");
      throw (new IllegalArgumentException(var7.toString())) as java.lang.Throwable;
   }

   public fun getItemLayoutId(viewType: Int): Int {
      return this.getItemViewDelegate(var1).getLayoutId();
   }

   public fun getItemViewDelegate(viewType: Int): ItemDelegate<Any> {
      var var2: Any = this.delegates.get(var1);
      if (var2 == null) {
         Intrinsics.throwNpe();
      }

      return var2 as ItemDelegate<T>;
   }

   public fun getItemViewType(itemViewDelegate: ItemDelegate<Any>): Int {
      Intrinsics.checkParameterIsNotNull(var1, "itemViewDelegate");
      return this.delegates.indexOfValue(var1);
   }

   public fun getItemViewType(item: Any, position: Int): Int {
      for (int var3 = this.delegates.size() - 1; var3 >= 0; var3--) {
         if ((this.delegates.valueAt(var3) as ItemDelegate).isThisType(var1, var2)) {
            return this.delegates.keyAt(var3);
         }
      }

      var1 = new StringBuilder();
      var1.append("No ItemDelegate added that matches position=");
      var1.append(var2);
      var1.append(" in data source");
      throw (new IllegalArgumentException(var1.toString())) as java.lang.Throwable;
   }

   public fun removeDelegate(itemType: Int): ItemDelegateManager<Any> {
      var1 = this.delegates.indexOfKey(var1);
      if (var1 >= 0) {
         this.delegates.removeAt(var1);
      }

      return this;
   }

   public fun removeDelegate(delegate: ItemDelegate<Any>): ItemDelegateManager<Any> {
      Intrinsics.checkParameterIsNotNull(var1, "delegate");
      var var2: Int = this.delegates.indexOfValue(var1);
      if (var2 >= 0) {
         this.delegates.removeAt(var2);
      }

      return this;
   }
}
