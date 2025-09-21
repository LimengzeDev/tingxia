package com.lxj.easyadapter

import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Lambda

// $VF: Class flags could not be determined
internal class `MultiItemTypeAdapter$onAttachedToRecyclerView$1` : Lambda, Function3<GridLayoutManager, SpanSizeLookup, Integer, Integer> {
   MultiItemTypeAdapter this$0;

   fun `MultiItemTypeAdapter$onAttachedToRecyclerView$1`(var1: MultiItemTypeAdapter) {
      super(3);
      this.this$0 = var1;
   }

   // QF: local property
internal fun <T> `<anonymous>`(layoutManager: GridLayoutManager, oldLookup: SpanSizeLookup, position: Int): Int {
      Intrinsics.checkParameterIsNotNull(var1, "layoutManager");
      Intrinsics.checkParameterIsNotNull(var2, "oldLookup");
      var var4: Int = this.this$0.getItemViewType(var3);
      if (MultiItemTypeAdapter.access$getMHeaderViews$p(this.this$0).get(var4) != null) {
         var3 = var1.getSpanCount();
      } else if (MultiItemTypeAdapter.access$getMFootViews$p(this.this$0).get(var4) != null) {
         var3 = var1.getSpanCount();
      } else {
         var3 = var2.getSpanSize(var3);
      }

      return var3;
   }
}
