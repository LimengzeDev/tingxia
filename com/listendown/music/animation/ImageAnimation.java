package com.listendown.music.animation;

import android.view.View;
import com.nmmedit.protect.NativeUtil;

public class ImageAnimation {
   static {
      NativeUtil.classes2Init0(651);
   }

   public native void setHideAnimation(View var1, int var2);

   public native void setShowAnimation(View var1, int var2);
}
