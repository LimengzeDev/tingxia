package com.listendown.music.widget;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils.TruncateAt;
import android.util.AttributeSet;
import android.widget.TextView;
import com.nmmedit.protect.NativeUtil;

public class MarqueeTextView extends TextView {
   static {
      NativeUtil.classes2Init0(731);
   }

   public MarqueeTextView(Context var1) {
      this(var1, null);
   }

   public MarqueeTextView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.setSingleLine();
      this.setEllipsize(TruncateAt.MARQUEE);
      this.setFocusable(true);
      this.setMarqueeRepeatLimit(-1);
      this.setFocusableInTouchMode(true);
   }

   public native boolean isFocused();

   protected native void onFocusChanged(boolean var1, int var2, Rect var3);

   public native void onWindowFocusChanged(boolean var1);
}
