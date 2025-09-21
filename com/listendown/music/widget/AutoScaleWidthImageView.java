package com.listendown.music.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.nmmedit.protect.NativeUtil;

public class AutoScaleWidthImageView extends AppCompatImageView {
   static {
      NativeUtil.classes2Init0(750);
   }

   public AutoScaleWidthImageView(Context var1) {
      super(var1, null);
   }

   public AutoScaleWidthImageView(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   protected native void onMeasure(int var1, int var2);
}
