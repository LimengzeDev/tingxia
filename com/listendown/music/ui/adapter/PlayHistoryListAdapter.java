package com.listendown.music.ui.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.listendown.music.entity.music.PlayHistoryMusic
import com.nmmedit.protect.NativeUtil

class PlayHistoryListAdapter : BaseQuickAdapter(2131558563, null, 2) {
   private final var onItemChildClickListener: com.listendown.music.ui.adapter.PlayHistoryListAdapter.OnItemChildClickListener?

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(288);
   }


   public fun clear() {
   }

   protected open fun convert(holder: BaseViewHolder, item: PlayHistoryMusic) {
   }

   public open fun onAttachedToRecyclerView(recyclerView: RecyclerView) {
   }

   interface OnItemChildClickListener {
      public abstract fun onItemChildClick(adapter: BaseQuickAdapter<*, *>, view: View, position: Int) {
      }
   }
}
