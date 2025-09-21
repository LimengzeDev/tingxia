package com.listendown.music.ui.activity

import android.content.Context
import android.view.View
import com.listendown.music.ui.SlideBackLayout
import com.listendown.music.ui.base.MusicBaseActivity
import com.nmmedit.protect.NativeUtil

abstract class SlideBackActivity : MusicBaseActivity {
   public final var slideBackEnabled: Boolean = true
      internal final set(value) {
      }

   private final lateinit var slideBackLayout: SlideBackLayout

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(767);
   }

   public fun bindSlide(context: Context, view: View) {
   }
}
