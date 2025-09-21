package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.makeramen.roundedimageview.RoundedImageView;
import com.nmmedit.protect.NativeUtil;

public final class ItemHomeBannerBinding implements ViewBinding {
   public final TextView down;
   public final RoundedImageView icon;
   public final ImageView ivCover;
   private final ConstraintLayout rootView;
   public final TextView subTitle;
   public final TextView title;
   public final TextView tvAd;

   static {
      NativeUtil.classes2Init0(914);
   }

   private ItemHomeBannerBinding(ConstraintLayout var1, TextView var2, RoundedImageView var3, ImageView var4, TextView var5, TextView var6, TextView var7) {
      this.rootView = var1;
      this.down = var2;
      this.icon = var3;
      this.ivCover = var4;
      this.subTitle = var5;
      this.title = var6;
      this.tvAd = var7;
   }

   public static native ItemHomeBannerBinding bind(View var0);

   public static native ItemHomeBannerBinding inflate(LayoutInflater var0);

   public static native ItemHomeBannerBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ConstraintLayout getRoot();
}
