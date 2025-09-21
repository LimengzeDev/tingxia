package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewpager.widget.ViewPager;
import com.nmmedit.protect.NativeUtil;

public final class PopupAiCreateMusicTagBinding implements ViewBinding {
   private final LinearLayout rootView;
   public final LinearLayout tabLayout;
   public final ViewPager viewPager;

   static {
      NativeUtil.classes2Init0(2);
   }

   private PopupAiCreateMusicTagBinding(LinearLayout var1, LinearLayout var2, ViewPager var3) {
      this.rootView = var1;
      this.tabLayout = var2;
      this.viewPager = var3;
   }

   public static native PopupAiCreateMusicTagBinding bind(View var0);

   public static native PopupAiCreateMusicTagBinding inflate(LayoutInflater var0);

   public static native PopupAiCreateMusicTagBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
