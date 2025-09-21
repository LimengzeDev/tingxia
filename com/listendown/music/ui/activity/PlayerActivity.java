package com.listendown.music.ui.activity

import android.os.Bundle
import android.view.MenuItem
import android.view.MotionEvent
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.SeekBar
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import com.listendown.music.dialog.PlayQueueDialog
import com.listendown.music.entity.music.Music
import com.listendown.music.service.MusicBinder
import com.listendown.music.service.SimplerPlayCallback
import com.listendown.music.ui.timerView.TimerDialog
import com.listendown.music.widget.MarqueeTextView
import com.listendown.music.widget.PlayPauseView
import com.listendown.music.widget.lyricView.LrcView
import com.nmmedit.protect.NativeUtil

class PlayerActivity : SlideBackActivity {
   private final var callback: SimplerPlayCallback?
   private final lateinit var clPlayView: ConstraintLayout
   private final var currentIndex: Int = MusicBinder.Companion.getInstance().getCurrentPlayIndex()
   private final var dialog: PlayQueueDialog?
   private final lateinit var fullLrcView: ConstraintLayout
   private final var img_like: ImageView?
   private final var ivBack: ImageButton?
   private final var ivBg: ImageView?
   private final lateinit var ivCover2: ImageView
   private final lateinit var ivEq: ImageButton
   private final var ivStartOrPause: PlayPauseView?
   private final lateinit var ivStartOrPause2: PlayPauseView
   private final var ivTime: ImageButton?
   private final var lastIndex: Int
   private final var lrcView: LrcView?
   private final lateinit var lrcViewFull: LrcView
   public final var lyricText: String?
      internal set
   private final var mIvPlayMode: ImageButton?
   private final var mtvSinger: MarqueeTextView?
   private final lateinit var mtvSinger2: TextView
   private final var mtvSongName: MarqueeTextView?
   private final lateinit var mtvSongName2: TextView
   private final var playerFanhui: ImageButton?
   private final var seekBar: SeekBar?
   private final var seekBarIsTouch: Boolean
   private final var start_next: ImageButton?
   private final var start_prev: ImageButton?
   private final var timerdialog: TimerDialog?
   private final var tvCurrentTime: TextView?
   private final var tvDuration: TextView?

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(833);
   }


   private fun initCallback() {
   }

   private fun initData() {
   }

   private fun initView() {
   }

   @JvmStatic
   fun `initView$lambda-10`(var0: View)

   @JvmStatic
   fun `initView$lambda-11`(var0: View)

   @JvmStatic
   fun `initView$lambda-12`(var0: PlayerActivity, var1: View, var2: MotionEvent): Boolean

   @JvmStatic
   fun `initView$lambda-13`(var0: PlayerActivity, var1: LrcView, var2: Float, var3: Float)

   @JvmStatic
   fun `initView$lambda-14`(var0: PlayerActivity, var1: LrcView, var2: Float, var3: Float)

   @JvmStatic
   fun `initView$lambda-15`(var0: PlayerActivity, var1: View, var2: MotionEvent): Boolean

   @JvmStatic
   fun `initView$lambda-16`(var0: PlayerActivity, var1: View)

   @JvmStatic
   fun `initView$lambda-17`(var0: PlayerActivity, var1: View)

   @JvmStatic
   fun `initView$lambda-20`(var0: Music, var1: PlayerActivity, var2: View)

   @JvmStatic
   fun `initView$lambda-21`(var0: PlayerActivity, var1: View)

   @JvmStatic
   fun `initView$lambda-22`(var0: View)

   @JvmStatic
   fun `initView$lambda-23`(var0: View)

   @JvmStatic
   fun `initView$lambda-9`(var0: PlayerActivity, var1: View)

   @JvmStatic
   fun `onCreate$lambda-0`(var0: PlayerActivity, var1: View)

   @JvmStatic
   fun `onCreate$lambda-1`(var0: PlayerActivity)

   private fun playMode() {
   }

   private fun updateUi() {
   }

   @JvmStatic
   fun `updateUi$lambda-2`(var0: PlayerActivity, var1: View)

   @JvmStatic
   fun `updateUi$lambda-3`(var0: PlayerActivity, var1: Music, var2: View)

   @JvmStatic
   fun `updateUi$lambda-4`(var0: PlayerActivity, var1: View)

   @JvmStatic
   fun `updateUi$lambda-7`(var0: LrcView, var1: Long): Boolean

   @JvmStatic
   fun `updateUi$lambda-8`(var0: LrcView, var1: Long): Boolean

   public open fun finish() {
   }

   public open fun onBackPressed() {
   }

   protected override fun onCreate(savedInstanceState: Bundle?) {
   }

   protected override fun onDestroy() {
   }

   public open fun onMenuItemClick(item: MenuItem?): Boolean {
   }
}
