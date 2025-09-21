package com.listendown.music.ui.ai_music

import android.animation.ObjectAnimator
import android.view.View
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import com.listendown.music.service.MusicBinder
import com.listendown.music.service.MusicService
import com.listendown.music.service.SimplerPlayCallback
import com.listendown.music.ui.base.BaseActivity
import com.listendown.music.ui.base.MusicBaseActivity.PlayerConnection
import com.nmmedit.protect.NativeUtil

abstract class AiCreateMusicBaseActivity : BaseActivity {
   private final var callback: SimplerPlayCallback?
   private final var isShowBar: Boolean
   public open var mBottomPlayBarHigh: Int
      internal final set
   private final var mCircleAnimator: ObjectAnimator?
   private final var musicBinder: MusicBinder?
   private final var musicService: MusicService?
   private final var playerConnection: PlayerConnection?

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(62);
   }

   @JvmStatic
   fun `showBottomPlayBar$lambda-0`(var0: AiCreateMusicBaseActivity, var1: ConstraintLayout)

   @JvmStatic
   fun `showBottomPlayBar$lambda-1`(var0: AiCreateMusicBaseActivity, var1: View)

   @JvmStatic
   fun `showBottomPlayBar$lambda-2`(var0: View)

   @JvmStatic
   fun `showBottomPlayBar$lambda-3`(var0: AiCreateMusicBaseActivity, var1: View)

   protected fun continueAnimator() {
   }

   public open fun getBottomPlayBarHigh(): Int {
   }

   protected override fun onDestroy() {
   }

   protected fun pauseAnimator() {
   }

   protected fun setAnimator(time: Int, imageView: ImageView) {
   }

   protected open fun showBottomPlayBar() {
   }

   protected fun startAnimator() {
   }

   protected fun stopAnimator() {
   }
}
