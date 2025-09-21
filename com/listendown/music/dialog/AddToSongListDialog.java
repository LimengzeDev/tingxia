package com.listendown.music.dialog

import android.content.Context
import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.listendown.music.entity.CustomSongList
import com.listendown.music.entity.music.Music
import com.listendown.music.ui.adapter.CustomSongListAdapter
import com.lxj.xpopup.core.BottomPopupView
import com.lxj.xpopup.impl.LoadingPopupView
import com.nmmedit.protect.NativeUtil

class AddToSongListDialog(context: Context) : BottomPopupView(var1) {
   private final val adapter: CustomSongListAdapter = new CustomSongListAdapter()
   public final var loadingPopupView: LoadingPopupView?
      internal set
   public final var music: Music?
      internal set
   public final var musicList: List<Music>?
      internal set
   private final var recyclerView: RecyclerView?

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(618);
   }


   private fun addCustomSongList(customSongList: CustomSongList) {
   }

   private fun addLike() {
   }

   private fun dismissLoadingDialog() {
   }

   private fun isShowDialog(): Boolean {
   }

   @JvmStatic
   fun `onCreate$lambda-2`(var0: AddToSongListDialog, var1: BaseQuickAdapter, var2: View, var3: Int)

   private fun setLoadingDialogMsg(msg: String?) {
   }

   private fun showLoadingDialog(msg: String?) {
   }

   protected override fun getImplLayoutId(): Int {
   }

   protected override fun onCreate() {
   }

   public fun showDialog() {
   }
}
