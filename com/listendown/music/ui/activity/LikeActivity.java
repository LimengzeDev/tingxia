package com.listendown.music.ui.activity

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.Message
import android.os.Handler.Callback
import android.view.MenuItem
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.RecyclerView
import com.airbnb.lottie.LottieAnimationView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.google.android.material.appbar.AppBarLayout
import com.listendown.music.entity.music.Music
import com.listendown.music.ui.adapter.SongListAdapter
import com.listendown.music.ui.base.MusicBaseActivity
import com.nmmedit.protect.NativeUtil

class LikeActivity : MusicBaseActivity {
   private final var adapter: SongListAdapter?
   private final var ivBack: ImageButton?
   private final var ivCover: ImageView?
   private final var ivLike: ImageButton?
   private final var ivMultiSelect: ImageButton?
   private final var ivPlay: ImageButton?
   private final var ivShare: ImageButton?
   private final var loadHandler: com.listendown.music.ui.activity.LikeActivity.LoadHandler?
   private final var lottie: LottieAnimationView?
   private final var recyclerView: RecyclerView?
   private final var toolbar2: Toolbar?
   private final var tvCount: TextView?
   private final var tvTitle: TextView?
   private final var tvTitle2: TextView?

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(463);
   }


   private fun initData() {
   }

   private fun initView() {
   }

   @JvmStatic
   fun `initView$lambda-1`(var0: LikeActivity, var1: View)

   @JvmStatic
   fun `initView$lambda-2`(var0: LikeActivity, var1: View)

   @JvmStatic
   fun `initView$lambda-3`(var0: LikeActivity, var1: View)

   @JvmStatic
   fun `initView$lambda-5`(var0: LikeActivity, var1: View)

   @JvmStatic
   fun `initView$lambda-6`(var0: LikeActivity, var1: AppBarLayout, var2: Int)

   @JvmStatic
   fun `initView$lambda-9`(var0: LikeActivity, var1: BaseQuickAdapter, var2: View, var3: Int)

   private fun loadImage(music: Music) {
   }

   @JvmStatic
   fun `loadImage$lambda-12`(var0: LikeActivity, var1: Music)

   @JvmStatic
   fun `onCreate$lambda-0`(var0: Message): Boolean

   private fun playAll() {
   }

   private fun playMv(music: Music) {
   }

   private fun setOnItemChildClickListener() {
   }

   @JvmStatic
   fun `setOnItemChildClickListener$lambda-16`(var0: LikeActivity, var1: BaseQuickAdapter, var2: View, var3: Int)

   protected override fun onCreate(savedInstanceState: Bundle?) {
   }

   public open fun onMenuItemClick(item: MenuItem?): Boolean {
   }

   internal class LoadHandler(callback: Callback) : Handler(Looper.getMainLooper()) {
      public final var callback: Callback?
         internal set

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(994);
      }

      init {
         this.callback = var1;
      }

      public open fun handleMessage(msg: Message) {
      }
   }
}
