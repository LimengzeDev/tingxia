package com.lxj.easyadapter

import android.view.View
import kotlin.jvm.internal.Intrinsics

open class `MultiItemTypeAdapter$SimpleOnItemClickListener` : MultiItemTypeAdapter$OnItemClickListener {
   public override fun onItemClick(view: View, holder: androidx.recyclerview.widget.RecyclerView.ViewHolder, position: Int) {
      Intrinsics.checkParameterIsNotNull(var1, "view");
      Intrinsics.checkParameterIsNotNull(var2, "holder");
   }

   public override fun onItemLongClick(view: View, holder: androidx.recyclerview.widget.RecyclerView.ViewHolder, position: Int): Boolean {
      Intrinsics.checkParameterIsNotNull(var1, "view");
      Intrinsics.checkParameterIsNotNull(var2, "holder");
      return false;
   }
}
