package com.lxj.easyadapter

import com.lxj.easyadapter.EasyAdapter.1
import kotlin.jvm.internal.Intrinsics

abstract class EasyAdapter<T> : MultiItemTypeAdapter<T> {
   protected final var mLayoutId: Int
      internal set

   open fun EasyAdapter(var1: MutableList<T>, var2: Int) {
      Intrinsics.checkParameterIsNotNull(var1, "data");
      super(var1);
      this.mLayoutId = var2;
      this.addItemDelegate((new 1(this)) as ItemDelegate);
   }

   protected abstract fun bind(holder: ViewHolder, t: Any, position: Int) {
   }
}
