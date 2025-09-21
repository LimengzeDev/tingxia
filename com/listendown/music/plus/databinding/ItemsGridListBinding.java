package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ItemsGridListBinding implements ViewBinding {
   public final ConstraintLayout clPlaylist;
   public final ImageView imgCover;
   public final ImageView ivPlayIcon;
   public final RelativeLayout rl;
   private final ConstraintLayout rootView;
   public final TextView tvTitle;

   static {
      NativeUtil.classes2Init0(633);
   }

   private ItemsGridListBinding(ConstraintLayout var1, ConstraintLayout var2, ImageView var3, ImageView var4, RelativeLayout var5, TextView var6) {
      this.rootView = var1;
      this.clPlaylist = var2;
      this.imgCover = var3;
      this.ivPlayIcon = var4;
      this.rl = var5;
      this.tvTitle = var6;
   }

   public static native ItemsGridListBinding bind(View var0);

   public static native ItemsGridListBinding inflate(LayoutInflater var0);

   public static native ItemsGridListBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ConstraintLayout getRoot();
}
