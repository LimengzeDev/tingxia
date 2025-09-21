package com.listendown.music.ui.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.listendown.music.entity.music.Music
import com.nmmedit.protect.NativeUtil

class CheckBoxAdapter : BaseQuickAdapter(2131558555, null, 2) {
   @JvmStatic
   fun {
      NativeUtil.classes2Init0(92);
   }


   @JvmStatic
   fun `convert$lambda-0`(var0: CheckBoxAdapter.Item, var1: CheckBoxAdapter, var2: Int, var3: View)

   @JvmStatic
   fun `convert$lambda-1`(var0: CheckBoxAdapter.Item, var1: CheckBoxAdapter, var2: Int, var3: View)

   protected open fun convert(holder: BaseViewHolder, item: com.listendown.music.ui.adapter.CheckBoxAdapter.Item) {
   }

   public fun isAllSelect(isChecked: Boolean) {
   }

   public open fun onAttachedToRecyclerView(recyclerView: RecyclerView) {
   }

   class Item {
      public final var checked: Boolean
         internal set
      public final var music: Music?
         internal set

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(6);
      }

   }
}
