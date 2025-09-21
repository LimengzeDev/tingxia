package com.lxj.easyadapter

import kotlin.jvm.internal.Intrinsics

public class `EasyAdapter$1` : ItemDelegate<T> {
   EasyAdapter this$0;

   fun `EasyAdapter$1`(var1: EasyAdapter) {
      this.this$0 = var1;
   }

   public override fun bind(holder: ViewHolder, t: Any, position: Int) {
      Intrinsics.checkParameterIsNotNull(var1, "holder");
      this.this$0.bind(var1, var2, var3);
   }

   public override fun getLayoutId(): Int {
      return this.this$0.getMLayoutId();
   }

   public override fun isThisType(item: Any, position: Int): Boolean {
      return true;
   }
}
