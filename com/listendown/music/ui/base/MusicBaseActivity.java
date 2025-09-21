package com.listendown.music.ui.base

import android.animation.ObjectAnimator
import android.content.ComponentName
import android.content.ServiceConnection
import android.os.Bundle
import android.os.IBinder
import android.view.View
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import com.listendown.music.service.MusicBinder
import com.listendown.music.service.MusicService
import com.listendown.music.service.PlayCallBack
import com.listendown.music.service.SimplerPlayCallback
import com.nmmedit.protect.NativeUtil

abstract class MusicBaseActivity : BaseActivity {
   private final var bottomPlayBarView: ConstraintLayout?
   private final var callback: SimplerPlayCallback?
   private final val colors: List<Int> =
      CollectionsKt.listOf(new Integer[]{-65536, -16711936, -16776961, -16711681, -12303292, -7829368, -3355444, -65281, 0, -256})
      private final var isShowBar: Boolean
   protected open var mBottomPlayBarBottomMargin: Int
      internal final set
   private final var mCircleAnimator: ObjectAnimator?
   private final var musicBinder: MusicBinder?
   private final var musicService: MusicService?
   private final var playerConnection: com.listendown.music.ui.base.MusicBaseActivity.PlayerConnection?

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(384);
   }

   @JvmStatic
   fun `showBottomPlayBar$lambda-1`(var0: MusicBaseActivity, var1: View)

   @JvmStatic
   fun `showBottomPlayBar$lambda-2`(var0: View)

   @JvmStatic
   fun `showBottomPlayBar$lambda-3`(var0: MusicBaseActivity, var1: View)

   protected open fun bindService(p: com.listendown.music.ui.base.MusicBaseActivity.PlayerConnection) {
   }

   protected fun continueAnimator() {
   }

   protected open fun getBottomPlayBarHigh(): Int {
   }

   public fun getRandomColor1(): Int {
   }

   protected open fun initService() {
   }

   protected override fun onCreate(savedInstanceState: Bundle?) {
   }

   protected override fun onDestroy() {
   }

   protected fun pauseAnimator() {
   }

   protected fun setAnimator(time: Int, imageView: ImageView) {
   }

   protected open fun showBottomPlayBar(bottomMargin: Int) {
   }

   protected fun startAnimator() {
   }

   protected fun stopAnimator() {
   }

   open inner class PlayerConnection(playCallBack: PlayCallBack) : ServiceConnection {
      MusicBaseActivity this$0;

      public final var mPlayCallBack: PlayCallBack?
         internal set

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(740);
      }

      init {
         this.this$0 = var1;
         this.mPlayCallBack = var2;
      }

      public open fun onServiceConnected(name: ComponentName, binder: IBinder) {
      }

      public open fun onServiceDisconnected(name: ComponentName) {
      }
   }
}
