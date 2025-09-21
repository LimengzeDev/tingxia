package com.listendown.music.ui.adapter

import android.content.Context
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.listendown.music.entity.music.Music
import com.nmmedit.protect.NativeUtil

class HomeEverydayAdapter(mContext: Context) : BaseQuickAdapter(2131558559, null, 2) {
   @JvmStatic
   public HomeEverydayAdapter.Companion Companion = new HomeEverydayAdapter.Companion(null);
   @JvmStatic
   private java.lang.String TAG = "HomeEverydayAdapter";

   public final val mContext: Context

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(752);
   }

   init {
      this.mContext = var1;
   }

   public fun clear() {
   }

   protected open fun convert(holder: BaseViewHolder, item: Music) {
   }

   public open fun onAttachedToRecyclerView(recyclerView: RecyclerView) {
   }

   companion object Companion private constructor() {
      private const val TAG: String

   }
}
