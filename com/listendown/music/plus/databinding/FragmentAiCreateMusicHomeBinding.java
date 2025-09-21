package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewpager.widget.ViewPager;
import com.flyco.tablayout.SlidingTabLayout;
import com.nmmedit.protect.NativeUtil;

public final class FragmentAiCreateMusicHomeBinding implements ViewBinding {
   public final FrameLayout fl;
   public final FrameLayout flAd;
   public final ImageView ivAdIcon;
   public final ImageView ivCloseAd;
   public final LinearLayout llToolbar;
   public final SlidingTabLayout mSlidingTabLayout;
   public final LinearLayout mainLayout;
   private final FrameLayout rootView;
   public final AppCompatTextView square;
   public final FrameLayout squareLayout;
   public final LinearLayout titleBar;
   public final CardView titleBarCardView;
   public final ViewPager viewPager;

   static {
      NativeUtil.classes2Init0(200);
   }

   private FragmentAiCreateMusicHomeBinding(
      FrameLayout var1,
      FrameLayout var2,
      FrameLayout var3,
      ImageView var4,
      ImageView var5,
      LinearLayout var6,
      SlidingTabLayout var7,
      LinearLayout var8,
      AppCompatTextView var9,
      FrameLayout var10,
      LinearLayout var11,
      CardView var12,
      ViewPager var13
   ) {
      this.rootView = var1;
      this.fl = var2;
      this.flAd = var3;
      this.ivAdIcon = var4;
      this.ivCloseAd = var5;
      this.llToolbar = var6;
      this.mSlidingTabLayout = var7;
      this.mainLayout = var8;
      this.square = var9;
      this.squareLayout = var10;
      this.titleBar = var11;
      this.titleBarCardView = var12;
      this.viewPager = var13;
   }

   public static native FragmentAiCreateMusicHomeBinding bind(View var0);

   public static native FragmentAiCreateMusicHomeBinding inflate(LayoutInflater var0);

   public static native FragmentAiCreateMusicHomeBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native FrameLayout getRoot();
}
