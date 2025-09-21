package com.listendown.music.ui.activity

import android.content.Context
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.view.View.OnClickListener
import android.widget.LinearLayout
import android.widget.TextView
import com.listendown.music.entity.music.Music
import com.listendown.music.ui.adapter.CheckBoxAdapter
import com.listendown.music.ui.base.MusicBaseActivity
import com.nmmedit.protect.NativeUtil
import java.util.ArrayList

class CheckBoxActivity : MusicBaseActivity {
   @JvmStatic
   public CheckBoxActivity.Companion Companion = new CheckBoxActivity.Companion(null);
   @JvmStatic
   public int TYPE_CUSTOM_SONG_LIST = 3;
   @JvmStatic
   public int TYPE_LIKE = 0;
   @JvmStatic
   public int TYPE_LOCAL = 1;
   @JvmStatic
   public int TYPE_SONG_LIST = 2;
   @JvmStatic
   private CheckBoxActivity.CheckBoxActionListener listener;
   @JvmStatic
   private ArrayList<Music> musicList = new ArrayList<>();

   private final val adapter: CheckBoxAdapter = new CheckBoxAdapter()
   private final var isAllChecked: Boolean
   private final var llAction: LinearLayout?
   private final var songListType: Int

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(530);
   }


   @JvmStatic
   fun `addAction$lambda-20`(var0: OnClickListener, var1: View)

   @JvmStatic
   fun `addAction$lambda-21`(var0: OnClickListener, var1: View)

   @JvmStatic
   fun `addAction$lambda-22`(var0: OnClickListener, var1: View)

   private fun initAction() {
   }

   @JvmStatic
   fun `initAction$lambda-10`(var0: CheckBoxActivity, var1: View)

   @JvmStatic
   fun `initAction$lambda-12`(var0: CheckBoxActivity, var1: View)

   @JvmStatic
   fun `initAction$lambda-13`(var0: CheckBoxActivity, var1: View)

   @JvmStatic
   fun `initAction$lambda-14`(var0: CheckBoxActivity, var1: View)

   @JvmStatic
   fun `initAction$lambda-16`(var0: CheckBoxActivity, var1: View)

   @JvmStatic
   fun `initAction$lambda-18`(var0: CheckBoxActivity, var1: View)

   @JvmStatic
   fun `initAction$lambda-8`(var0: CheckBoxActivity, var1: View)

   @JvmStatic
   fun `onCreate$lambda-0`(var0: CheckBoxActivity, var1: TextView, var2: View)

   @JvmStatic
   fun `onCreate$lambda-1`(var0: CheckBoxActivity, var1: View)

   private fun removeLike() {
   }

   @JvmStatic
   fun `removeLike$lambda-7`(var0: ArrayList, var1: CheckBoxActivity, var2: Int)

   private fun removeLocalMusic() {
   }

   @JvmStatic
   fun `removeLocalMusic$lambda-5`(var0: ArrayList, var1: CheckBoxActivity, var2: Int)

   private fun removeLocalMusicAndFile() {
   }

   @JvmStatic
   fun `removeLocalMusicAndFile$lambda-3`(var0: ArrayList, var1: CheckBoxActivity, var2: Int)

   private fun upDataList() {
   }

   public fun addAction(actionName: String, resId: Int, l: OnClickListener): View {
   }

   protected override fun onCreate(savedInstanceState: Bundle?) {
   }

   protected override fun onDestroy() {
   }

   public open fun onMenuItemClick(item: MenuItem?): Boolean {
   }

   interface CheckBoxActionListener {
      public abstract fun onNewList(musicList: ArrayList<Music>) {
      }
   }

   companion object Companion private constructor() {
      public const val TYPE_CUSTOM_SONG_LIST: Int
      public const val TYPE_LIKE: Int
      public const val TYPE_LOCAL: Int
      public const val TYPE_SONG_LIST: Int
      public final var listener: com.listendown.music.ui.activity.CheckBoxActivity.CheckBoxActionListener?
         internal set
      public final var musicList: ArrayList<Music>
         internal set

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(504);
      }


      public fun startCheckBoxAction(context: Context, songListType: Int, musicList: ArrayList<Music>) {
      }
   }
}
