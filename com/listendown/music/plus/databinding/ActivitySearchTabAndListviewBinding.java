package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewpager.widget.ViewPager;
import com.flyco.tablayout.SlidingTabLayout;
import com.nmmedit.protect.NativeUtil;

public final class ActivitySearchTabAndListviewBinding implements ViewBinding {
   public final SlidingTabLayout mSlidingTabLayout;
   private final LinearLayout rootView;
   public final ViewPager viewPager;

   static {
      NativeUtil.classes2Init0(309);
   }

   private ActivitySearchTabAndListviewBinding(LinearLayout var1, SlidingTabLayout var2, ViewPager var3) {
      this.rootView = var1;
      this.mSlidingTabLayout = var2;
      this.viewPager = var3;
   }

   public static native ActivitySearchTabAndListviewBinding bind(View var0);

   public static native ActivitySearchTabAndListviewBinding inflate(LayoutInflater var0);

   public static native ActivitySearchTabAndListviewBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
