package com.listendown.music.dialog.playPageMenuDialog

import android.content.Context
import android.view.View
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.listener.OnItemClickListener
import com.listendown.music.dialog.playPageMenuDialog.PlayPageMenuAdapter.Item
import com.lxj.xpopup.core.BottomPopupView
import com.nmmedit.protect.NativeUtil
import java.util.ArrayList

open class PlayerPageMenuDialog(context: Context, resIds: IntArray, vararg titles: Any) : BottomPopupView(var1), OnItemClickListener {
   private java.lang.String[] titles;

   public final val adapter: PlayPageMenuAdapter
   public final val list: ArrayList<Item> = new ArrayList()
   private final var resIds: IntArray?
   public final var titles: Array<String>?
      internal set

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(80);
   }

   init {
      this.adapter = new PlayPageMenuAdapter();
      this.resIds = var2;
      this.titles = var3;
   }

   protected override fun getImplLayoutId(): Int {
   }

   protected override fun onCreate() {
   }

   public open fun onItemClick(adapter: BaseQuickAdapter<*, *>, view: View, position: Int) {
   }

   public fun showDialog() {
   }
}
