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
import com.hjq.shape.layout.ShapeFrameLayout;
import com.nmmedit.protect.NativeUtil;

public final class ActivityAiCreateMusicBinding implements ViewBinding {
   public final FrameLayout fl;
   public final FrameLayout flAd;
   public final ImageView ivCloseAd;
   public final SlidingTabLayout mSlidingTabLayout;
   public final LinearLayout mainLayout;
   private final ShapeFrameLayout rootView;
   public final AppCompatTextView square;
   public final FrameLayout squareLayout;
   public final LinearLayout titleBar;
   public final CardView titleBarCardView;
   public final ViewPager viewPager;

   static {
      NativeUtil.classes2Init0(381);
   }

   private ActivityAiCreateMusicBinding(
      ShapeFrameLayout var1,
      FrameLayout var2,
      FrameLayout var3,
      ImageView var4,
      SlidingTabLayout var5,
      LinearLayout var6,
      AppCompatTextView var7,
      FrameLayout var8,
      LinearLayout var9,
      CardView var10,
      ViewPager var11
   ) {
      this.rootView = var1;
      this.fl = var2;
      this.flAd = var3;
      this.ivCloseAd = var4;
      this.mSlidingTabLayout = var5;
      this.mainLayout = var6;
      this.square = var7;
      this.squareLayout = var8;
      this.titleBar = var9;
      this.titleBarCardView = var10;
      this.viewPager = var11;
   }

   public static native ActivityAiCreateMusicBinding bind(View var0);

   public static native ActivityAiCreateMusicBinding inflate(LayoutInflater var0);

   public static native ActivityAiCreateMusicBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ShapeFrameLayout getRoot();
}
