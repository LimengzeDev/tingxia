package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.button.MaterialButton;
import com.nmmedit.protect.NativeUtil;
import com.youth.banner.Banner;

public final class ActivityMainBinding implements ViewBinding {
   public final TextView Textview;
   public final TextView TvSearch;
   public final Banner banner;
   public final MaterialButton btnNewUI;
   public final ImageButton buttonBizhi;
   public final ImageButton buttonZyds;
   public final CardView cardView;
   public final ImageButton fenxiang;
   public final FrameLayout flAppPromotion;
   public final ImageView hongdian;
   public final ImageView imageView;
   public final ImageView ivAppPromotionClose;
   public final ImageButton ivNotification;
   private final FrameLayout rootView;
   public final ImageButton textEq;
   public final ImageButton textQQ;
   public final ImageButton textShezi;
   public final ImageButton textXiazai;
   public final MaterialButton tuijian;
   public final MaterialButton tuijianButton;
   public final TextView tvAppPromotionTitle;

   static {
      NativeUtil.classes2Init0(91);
   }

   private ActivityMainBinding(
      FrameLayout var1,
      TextView var2,
      TextView var3,
      Banner var4,
      MaterialButton var5,
      ImageButton var6,
      ImageButton var7,
      CardView var8,
      ImageButton var9,
      FrameLayout var10,
      ImageView var11,
      ImageView var12,
      ImageView var13,
      ImageButton var14,
      ImageButton var15,
      ImageButton var16,
      ImageButton var17,
      ImageButton var18,
      MaterialButton var19,
      MaterialButton var20,
      TextView var21
   ) {
      this.rootView = var1;
      this.Textview = var2;
      this.TvSearch = var3;
      this.banner = var4;
      this.btnNewUI = var5;
      this.buttonBizhi = var6;
      this.buttonZyds = var7;
      this.cardView = var8;
      this.fenxiang = var9;
      this.flAppPromotion = var10;
      this.hongdian = var11;
      this.imageView = var12;
      this.ivAppPromotionClose = var13;
      this.ivNotification = var14;
      this.textEq = var15;
      this.textQQ = var16;
      this.textShezi = var17;
      this.textXiazai = var18;
      this.tuijian = var19;
      this.tuijianButton = var20;
      this.tvAppPromotionTitle = var21;
   }

   public static native ActivityMainBinding bind(View var0);

   public static native ActivityMainBinding inflate(LayoutInflater var0);

   public static native ActivityMainBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native FrameLayout getRoot();
}
