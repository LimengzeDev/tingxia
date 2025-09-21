package com.lxj.xpopup.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

public class HackyViewPager extends ViewPager {
   public HackyViewPager(Context var1) {
      super(var1);
   }

   public HackyViewPager(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public boolean onInterceptTouchEvent(MotionEvent var1) {
      try {
         return super.onInterceptTouchEvent(var1);
      } catch (IllegalArgumentException var3) {
         return false;
      }
   }
}
