package com.lxj.easyadapter

import android.view.View
import android.view.View.OnClickListener
import kotlin.jvm.internal.Intrinsics

// $VF: Class flags could not be determined
internal class `MultiItemTypeAdapter$setListener$1` : OnClickListener {
   ViewHolder $viewHolder;
   MultiItemTypeAdapter this$0;

   fun `MultiItemTypeAdapter$setListener$1`(var1: MultiItemTypeAdapter, var2: ViewHolder) {
      this.this$0 = var1;
      this.$viewHolder = var2;
   }

   // QF: local property
internal fun <T> `<anonymous>`(v: View) {
      if (this.this$0.getMOnItemClickListener() != null) {
         var var3: Int = this.$viewHolder.getAdapterPosition();
         var var2: Int = this.this$0.getHeadersCount();
         var var4: MultiItemTypeAdapter$OnItemClickListener = this.this$0.getMOnItemClickListener();
         if (var4 == null) {
            Intrinsics.throwNpe();
         }

         Intrinsics.checkExpressionValueIsNotNull(var1, "v");
         var4.onItemClick(var1, this.$viewHolder, var3 - var2);
      }
   }
}
