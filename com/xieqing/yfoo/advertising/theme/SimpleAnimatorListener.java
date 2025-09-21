package com.xieqing.yfoo.advertising.theme;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import com.nmmedit.protect.NativeUtil;

public class SimpleAnimatorListener implements AnimatorListener {
   static {
      NativeUtil.classes2Init0(675);
   }

   public native void onAnimationCancel(Animator var1);

   public native void onAnimationEnd(Animator var1);

   public native void onAnimationRepeat(Animator var1);

   public native void onAnimationStart(Animator var1);
}
