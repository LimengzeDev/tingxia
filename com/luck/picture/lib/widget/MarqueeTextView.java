package com.luck.picture.lib.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;

public class MarqueeTextView extends MediumBoldTextView {
   public MarqueeTextView(Context var1) {
      super(var1);
   }

   public MarqueeTextView(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public boolean isFocused() {
      return true;
   }

   public boolean isSelected() {
      return true;
   }

   protected void onFocusChanged(boolean var1, int var2, Rect var3) {
      if (var1) {
         super.onFocusChanged(true, var2, var3);
      }
   }

   public void onWindowFocusChanged(boolean var1) {
      if (var1) {
         super.onWindowFocusChanged(true);
      }
   }
}
