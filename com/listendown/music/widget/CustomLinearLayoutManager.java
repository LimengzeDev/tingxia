package com.listendown.music.widget;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.nmmedit.protect.NativeUtil;

public class CustomLinearLayoutManager extends LinearLayoutManager {
   private boolean isScrollEnabled = true;

   static {
      NativeUtil.classes2Init0(985);
   }

   public CustomLinearLayoutManager(Context var1) {
      super(var1);
   }

   public native boolean canScrollVertically();

   public native void setScrollEnabled(boolean var1);
}
