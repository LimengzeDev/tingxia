package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.circularreveal.cardview.CircularRevealCardView;
import com.listendown.music.widget.MarqueeTextView;
import com.listendown.music.widget.PlayPauseView;
import com.nmmedit.protect.NativeUtil;
import eightbitlab.com.blurview.BlurView;

public final class BottomNavBar3Binding implements ViewBinding {
   public final BlurView blurView;
   public final FrameLayout bottomView;
   public final CircularRevealCardView cvCover;
   public final ImageView ivCover;
   public final ImageView ivPlayList;
   public final PlayPauseView ivStartOrPause;
   public final ConstraintLayout playBar;
   private final ConstraintLayout rootView;
   public final MarqueeTextView tvTitle;

   static {
      NativeUtil.classes2Init0(692);
   }

   private BottomNavBar3Binding(
      ConstraintLayout var1,
      BlurView var2,
      FrameLayout var3,
      CircularRevealCardView var4,
      ImageView var5,
      ImageView var6,
      PlayPauseView var7,
      ConstraintLayout var8,
      MarqueeTextView var9
   ) {
      this.rootView = var1;
      this.blurView = var2;
      this.bottomView = var3;
      this.cvCover = var4;
      this.ivCover = var5;
      this.ivPlayList = var6;
      this.ivStartOrPause = var7;
      this.playBar = var8;
      this.tvTitle = var9;
   }

   public static native BottomNavBar3Binding bind(View var0);

   public static native BottomNavBar3Binding inflate(LayoutInflater var0);

   public static native BottomNavBar3Binding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ConstraintLayout getRoot();
}
