package com.listendown.music.ui.adapter

import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.nmmedit.protect.NativeUtil

class MenuDialogAdapter : BaseQuickAdapter(2131558544, null, 2) {
   @JvmStatic
   fun {
      NativeUtil.classes2Init0(315);
   }


   protected open fun convert(holder: BaseViewHolder, item: com.listendown.music.ui.adapter.MenuDialogAdapter.Item) {
   }

   public open fun onAttachedToRecyclerView(recyclerView: RecyclerView) {
   }

   open class Item {
      public final var id: Int
         internal set
      public final var title: String = ""
         internal set

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(157);
      }


      public override fun toString(): String {
      }
   }
}
