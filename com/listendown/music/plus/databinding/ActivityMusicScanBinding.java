package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.viewbinding.ViewBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.nmmedit.protect.NativeUtil;

public final class ActivityMusicScanBinding implements ViewBinding {
   public final LinearLayout line1;
   public final LinearLayout line2;
   public final LinearLayout line3;
   public final LinearLayout linearInfo;
   public final LottieAnimationView lottie;
   private final LinearLayout rootView;
   public final SwitchCompat switch1;
   public final SwitchCompat switch2;
   public final TextView tvNumber;
   public final TextView tvScanInfo;
   public final TextView tvStartScan;
   public final TextView tvTitle;
   public final TextView tvUserScan;

   static {
      NativeUtil.classes2Init0(188);
   }

   private ActivityMusicScanBinding(
      LinearLayout var1,
      LinearLayout var2,
      LinearLayout var3,
      LinearLayout var4,
      LinearLayout var5,
      LottieAnimationView var6,
      SwitchCompat var7,
      SwitchCompat var8,
      TextView var9,
      TextView var10,
      TextView var11,
      TextView var12,
      TextView var13
   ) {
      this.rootView = var1;
      this.line1 = var2;
      this.line2 = var3;
      this.line3 = var4;
      this.linearInfo = var5;
      this.lottie = var6;
      this.switch1 = var7;
      this.switch2 = var8;
      this.tvNumber = var9;
      this.tvScanInfo = var10;
      this.tvStartScan = var11;
      this.tvTitle = var12;
      this.tvUserScan = var13;
   }

   public static native ActivityMusicScanBinding bind(View var0);

   public static native ActivityMusicScanBinding inflate(LayoutInflater var0);

   public static native ActivityMusicScanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native LinearLayout getRoot();
}
