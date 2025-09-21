package com.luck.picture.lib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

public class SquareRelativeLayout extends RelativeLayout {
   public SquareRelativeLayout(Context var1) {
      super(var1);
   }

   public SquareRelativeLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public SquareRelativeLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   public SquareRelativeLayout(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var1);
   }
}
