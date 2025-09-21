package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.nmmedit.protect.NativeUtil;

public final class ItemsPlayQueueBinding implements ViewBinding {
   public final ImageView ivCover;
   public final ImageButton ivDrag;
   public final ImageView ivShadow;
   public final LottieAnimationView lottie;
   public final LinearLayout root;
   private final LinearLayout rootView;
   public final TextView tvSingerName;
   public final TextView tvSongName;

   static {
      NativeUtil.classes2Init0(420);
   }

   private ItemsPlayQueueBinding(
      LinearLayout var1, ImageView var2, ImageButton var3, ImageView var4, LottieAnimationView var5, LinearLayout var6, TextView var7, TextView var8
   ) {
      this.rootView = var1;
      this.ivCover = var2;
      this.ivDrag = var3;
      this.ivShadow = var4;
      this.lottie = var5;
      this.root = var6;
      this.tvSingerName = var7;
      this.tvSongName = var8;
   }

   public static native ItemsPlayQueueBinding bind(View var0);

   public static native ItemsPlayQueueBinding inflate(LayoutInflater var0);

   public static native ItemsPlayQueueBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
