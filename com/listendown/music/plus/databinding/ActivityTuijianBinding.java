package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;

public final class ActivityTuijianBinding implements ViewBinding {
   public final Button buttonweixinghao;
   public final Button fanhui;
   public final ImageView imageputian;
   public final ImageView imageviewerweima;
   public final LinearLayout linearlayout;
   private final RelativeLayout rootView;
   public final ImageView roundImageView;
   public final TextView textviewjieshao;
   public final TextView textviewweixinghao;

   static {
      NativeUtil.classes2Init0(705);
   }

   private ActivityTuijianBinding(
      RelativeLayout var1, Button var2, Button var3, ImageView var4, ImageView var5, LinearLayout var6, ImageView var7, TextView var8, TextView var9
   ) {
      this.rootView = var1;
      this.buttonweixinghao = var2;
      this.fanhui = var3;
      this.imageputian = var4;
      this.imageviewerweima = var5;
      this.linearlayout = var6;
      this.roundImageView = var7;
      this.textviewjieshao = var8;
      this.textviewweixinghao = var9;
   }

   public static native ActivityTuijianBinding bind(View var0);

   public static native ActivityTuijianBinding inflate(LayoutInflater var0);

   public static native ActivityTuijianBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native RelativeLayout getRoot();
}
