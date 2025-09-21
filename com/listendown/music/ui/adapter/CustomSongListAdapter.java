package com.listendown.music.ui.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.listendown.music.entity.CustomSongList
import com.nmmedit.protect.NativeUtil

class CustomSongListAdapter : BaseQuickAdapter(2131558540, null, 2) {
   public final var ivMenuIsShow: Boolean
      internal set
   private final var onChildClickListener: com.listendown.music.ui.adapter.CustomSongListAdapter.OnChildClickListener?

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(505);
   }


   @JvmStatic
   fun `convert$lambda-0`(var0: CustomSongListAdapter, var1: CustomSongListAdapter.Item, var2: View)

   protected open fun convert(holder: BaseViewHolder, item: com.listendown.music.ui.adapter.CustomSongListAdapter.Item) {
   }

   public open fun onAttachedToRecyclerView(recyclerView: RecyclerView) {
   }

   public fun setOnChildClickListener(childClickListener: com.listendown.music.ui.adapter.CustomSongListAdapter.OnChildClickListener) {
   }

   class Item {
      public final var customSongList: CustomSongList?
         internal set
      public final var isLike: Boolean
         internal set

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(706);
      }

   }

   interface OnChildClickListener {
      public abstract fun onMenuClick(item: com.listendown.music.ui.adapter.CustomSongListAdapter.Item) {
      }
   }
}
