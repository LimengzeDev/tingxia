package com.listendown.music.widget;

import android.content.Context;
import androidx.recyclerview.widget.LinearSmoothScroller;
import com.nmmedit.protect.NativeUtil;

public class TopSmoothScroller extends LinearSmoothScroller {
   static {
      NativeUtil.classes2Init0(254);
   }

   public TopSmoothScroller(Context var1) {
      super(var1);
   }

   protected native int getHorizontalSnapPreference();

   protected native int getVerticalSnapPreference();
}
