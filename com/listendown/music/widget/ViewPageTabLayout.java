package com.listendown.music.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.flyco.tablayout.CommonTabLayout;
import com.flyco.tablayout.listener.OnTabSelectListener;
import com.nmmedit.protect.NativeUtil;

public class ViewPageTabLayout extends CommonTabLayout implements OnTabSelectListener, OnPageChangeListener {
   private ViewPager viewPage;

   static {
      NativeUtil.classes2Init0(378);
   }

   public ViewPageTabLayout(Context var1) {
      super(var1);
      this.setOnTabSelectListener(this);
   }

   public ViewPageTabLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.setOnTabSelectListener(this);
   }

   public ViewPageTabLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.setOnTabSelectListener(this);
   }

   public native void onPageScrollStateChanged(int var1);

   public native void onPageScrolled(int var1, float var2, int var3);

   public native void onPageSelected(int var1);

   public native void onTabReselect(int var1);

   public native void onTabSelect(int var1);

   public native void setViewPage(ViewPager var1);
}
