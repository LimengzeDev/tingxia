package com.listendown.music.widget.flowLayout;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import com.nmmedit.protect.NativeUtil;

public class CornerUtils {
   static {
      NativeUtil.classes2Init0(754);
   }

   public static native StateListDrawable btnSelector(float var0, int var1, int var2, int var3);

   public static native Drawable cornerDrawable(int var0, float var1);

   public static native Drawable cornerDrawable(int var0, float[] var1);

   public static native Drawable cornerDrawable(int var0, float[] var1, int var2, int var3);

   public static native StateListDrawable listItemSelector(float var0, int var1, int var2, int var3, int var4);

   public static native StateListDrawable listItemSelector(float var0, int var1, int var2, boolean var3);
}
