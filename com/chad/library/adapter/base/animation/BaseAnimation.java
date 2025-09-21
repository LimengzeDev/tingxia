package com.chad.library.adapter.base.animation

import android.animation.Animator
import android.view.View

interface BaseAnimation {
   public abstract fun animators(view: View): Array<Animator> {
   }
}
