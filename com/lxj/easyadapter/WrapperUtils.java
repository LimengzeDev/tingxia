package com.lxj.easyadapter

import android.view.View
import android.view.ViewGroup.LayoutParams
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
import androidx.recyclerview.widget.RecyclerView.LayoutManager
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.Intrinsics

object WrapperUtils private constructor() {
   @JvmStatic
   public WrapperUtils INSTANCE = new WrapperUtils();


   public fun onAttachedToRecyclerView(recyclerView: RecyclerView, fn: (GridLayoutManager, SpanSizeLookup, Int) -> Int) {
      Intrinsics.checkParameterIsNotNull(var1, "recyclerView");
      Intrinsics.checkParameterIsNotNull(var2, "fn");
      var var4: LayoutManager = var1.getLayoutManager();
      if (var4 is GridLayoutManager) {
         var var3: GridLayoutManager = var4 as GridLayoutManager;
         (var4 as GridLayoutManager).setSpanSizeLookup(new SpanSizeLookup(var2, var4, (var4 as GridLayoutManager).getSpanSizeLookup()) {
            final Function3 $fn;
            final LayoutManager $layoutManager;
            final SpanSizeLookup $spanSizeLookup;

            {
               this.$fn = var1;
               this.$layoutManager = var2;
               this.$spanSizeLookup = var3;
            }

            public int getSpanSize(int var1) {
               var var4: Function3 = this.$fn;
               var var2: LayoutManager = this.$layoutManager;
               var var3: SpanSizeLookup = this.$spanSizeLookup;
               Intrinsics.checkExpressionValueIsNotNull(this.$spanSizeLookup, "spanSizeLookup");
               return (var4.invoke(var2, var3, var1) as java.lang.Number).intValue();
            }
         });
         var3.setSpanCount(var3.getSpanCount());
      }
   }

   public fun setFullSpan(holder: androidx.recyclerview.widget.RecyclerView.ViewHolder) {
      Intrinsics.checkParameterIsNotNull(var1, "holder");
      var var2: View = var1.itemView;
      Intrinsics.checkExpressionValueIsNotNull(var1.itemView, "holder.itemView");
      var var3: LayoutParams = var2.getLayoutParams();
      if (var3 != null && var3 is androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) {
         (var3 as androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams).setFullSpan(true);
      }
   }
}
