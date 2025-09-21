package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.listendown.music.widget.MarqueeTextView;
import com.nmmedit.protect.NativeUtil;

public final class ActivityCustomSongListBinding implements ViewBinding {
   public final AppBarLayout appBarLayout;
   public final CoordinatorLayout homeFragment;
   public final ImageButton ivBack;
   public final ImageButton ivLike;
   public final ImageButton ivMultiSelect;
   public final ImageButton ivPlay;
   public final ImageButton ivShare;
   public final LinearLayout linearLayout5;
   public final LottieAnimationView lottie;
   public final RecyclerView recyclerView;
   private final CoordinatorLayout rootView;
   public final Toolbar toolbar;
   public final CollapsingToolbarLayout toolbarLayout;
   public final TextView tvCount;
   public final MarqueeTextView tvTitle2;

   static {
      NativeUtil.classes2Init0(290);
   }

   private ActivityCustomSongListBinding(
      CoordinatorLayout var1,
      AppBarLayout var2,
      CoordinatorLayout var3,
      ImageButton var4,
      ImageButton var5,
      ImageButton var6,
      ImageButton var7,
      ImageButton var8,
      LinearLayout var9,
      LottieAnimationView var10,
      RecyclerView var11,
      Toolbar var12,
      CollapsingToolbarLayout var13,
      TextView var14,
      MarqueeTextView var15
   ) {
      this.rootView = var1;
      this.appBarLayout = var2;
      this.homeFragment = var3;
      this.ivBack = var4;
      this.ivLike = var5;
      this.ivMultiSelect = var6;
      this.ivPlay = var7;
      this.ivShare = var8;
      this.linearLayout5 = var9;
      this.lottie = var10;
      this.recyclerView = var11;
      this.toolbar = var12;
      this.toolbarLayout = var13;
      this.tvCount = var14;
      this.tvTitle2 = var15;
   }

   public static native ActivityCustomSongListBinding bind(View var0);

   public static native ActivityCustomSongListBinding inflate(LayoutInflater var0);

   public static native ActivityCustomSongListBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native CoordinatorLayout getRoot();
}
