package com.lxj.easyadapter

import android.view.View
import android.view.View.OnLongClickListener
import kotlin.jvm.internal.Intrinsics

// $VF: Class flags could not be determined
internal class `MultiItemTypeAdapter$setListener$2` : OnLongClickListener {
   ViewHolder $viewHolder;
   MultiItemTypeAdapter this$0;

   fun `MultiItemTypeAdapter$setListener$2`(var1: MultiItemTypeAdapter, var2: ViewHolder) {
      this.this$0 = var1;
      this.$viewHolder = var2;
   }

   // QF: local property
internal fun <T> `<anonymous>`(v: View): Boolean {
      if (this.this$0.getMOnItemClickListener() != null) {
         var var2: Int = this.$viewHolder.getAdapterPosition();
         var var3: Int = this.this$0.getHeadersCount();
         var var4: MultiItemTypeAdapter$OnItemClickListener = this.this$0.getMOnItemClickListener();
         if (var4 == null) {
            Intrinsics.throwNpe();
         }

         Intrinsics.checkExpressionValueIsNotNull(var1, "v");
         return var4.onItemLongClick(var1, this.$viewHolder, var2 - var3);
      } else {
         return false;
      }
   }
}
