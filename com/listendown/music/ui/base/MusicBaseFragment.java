package com.listendown.music.ui.base

import android.animation.ObjectAnimator
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import com.nmmedit.protect.NativeUtil

abstract class MusicBaseFragment : BaseFragment {
   private final var isShowBar: Boolean
   private final var mCircleAnimator: ObjectAnimator?

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(473);
   }

   @JvmStatic
   fun `setTopPadding$lambda-2`(var0: View, var1: MusicBaseFragment, var2: ViewGroup)

   @JvmStatic
   fun `setTopPadding$lambda-2$lambda-1`(var0: View, var1: MusicBaseFragment, var2: ViewGroup)

   public fun continueAnimator() {
   }

   public fun pauseAnimator() {
   }

   protected fun setAnimator(time: Int, imageView: ImageView) {
   }

   public fun setTopPadding(viewGroup: ViewGroup, topView: View) {
   }

   public fun startAnimator() {
   }

   public fun stopAnimator() {
   }
}
