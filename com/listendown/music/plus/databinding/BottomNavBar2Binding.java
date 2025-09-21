package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.listendown.music.widget.MarqueeTextView;
import com.listendown.music.widget.PlayPauseView;
import com.nmmedit.protect.NativeUtil;
import eightbitlab.com.blurview.BlurView;

public final class BottomNavBar2Binding implements ViewBinding {
   public final BlurView blurView;
   public final CardView cvCover;
   public final ImageView ivCover;
   public final ImageView ivPlayList;
   public final PlayPauseView ivStartOrPause;
   public final ConstraintLayout playBar;
   private final ConstraintLayout rootView;
   public final MarqueeTextView tvTitle;

   static {
      NativeUtil.classes2Init0(189);
   }

   private BottomNavBar2Binding(
      ConstraintLayout var1, BlurView var2, CardView var3, ImageView var4, ImageView var5, PlayPauseView var6, ConstraintLayout var7, MarqueeTextView var8
   ) {
      this.rootView = var1;
      this.blurView = var2;
      this.cvCover = var3;
      this.ivCover = var4;
      this.ivPlayList = var5;
      this.ivStartOrPause = var6;
      this.playBar = var7;
      this.tvTitle = var8;
   }

   public static native BottomNavBar2Binding bind(View var0);

   public static native BottomNavBar2Binding inflate(LayoutInflater var0);

   public static native BottomNavBar2Binding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ConstraintLayout getRoot();
}
