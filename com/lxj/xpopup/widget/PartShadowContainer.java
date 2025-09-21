package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.lxj.xpopup.interfaces.OnClickOutsideListener;
import com.lxj.xpopup.util.XPopupUtils;

public class PartShadowContainer extends FrameLayout {
   public boolean isDismissOnTouchOutside = true;
   private OnClickOutsideListener listener;
   private float x;
   private float y;

   public PartShadowContainer(Context var1) {
      super(var1);
   }

   public PartShadowContainer(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public PartShadowContainer(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   public boolean onTouchEvent(MotionEvent var1) {
      View var8 = this.getChildAt(0);
      int[] var7 = new int[2];
      var8.getLocationInWindow(var7);
      Rect var10 = new Rect(var7[0], var7[1], var7[0] + var8.getMeasuredWidth(), var7[1] + var8.getMeasuredHeight());
      if (!XPopupUtils.isInRect(var1.getRawX(), var1.getRawY(), var10)) {
         int var6 = var1.getAction();
         if (var6 != 0) {
            if (var6 == 1 || var6 == 2 || var6 == 3) {
               float var2 = var1.getX();
               float var4 = this.x;
               float var3 = var1.getY();
               float var5 = this.y;
               if ((float)Math.sqrt(Math.pow((double)(var2 - var4), 2.0) + Math.pow((double)(var3 - var5), 2.0))
                     < (float)ViewConfiguration.get(this.getContext()).getScaledTouchSlop()
                  && this.isDismissOnTouchOutside) {
                  OnClickOutsideListener var9 = this.listener;
                  if (var9 != null) {
                     var9.onClickOutside();
                  }
               }

               this.x = 0.0F;
               this.y = 0.0F;
            }
         } else {
            this.x = var1.getX();
            this.y = var1.getY();
         }
      }

      return true;
   }

   public void setOnClickOutsideListener(OnClickOutsideListener var1) {
      this.listener = var1;
   }
}
