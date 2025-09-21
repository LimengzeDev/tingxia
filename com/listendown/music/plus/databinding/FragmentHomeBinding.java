package com.listendown.music.plus.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.nmmedit.protect.NativeUtil;
import com.youth.banner.Banner;

public final class FragmentHomeBinding implements ViewBinding {
   public final Banner banner;
   public final CardView cvApp;
   public final CardView cvBackOld;
   public final CardView cvDownload;
   public final CardView cvLike;
   public final CardView cvLiwu;
   public final CardView cvNotif;
   public final CardView cvSettings;
   public final FrameLayout frameLayout;
   public final ImageView ivRedPoint;
   public final ImageView ivRedPoint2;
   private final ConstraintLayout rootView;
   public final TextView tvSearch;

   static {
      NativeUtil.classes2Init0(419);
   }

   private FragmentHomeBinding(
      ConstraintLayout var1,
      Banner var2,
      CardView var3,
      CardView var4,
      CardView var5,
      CardView var6,
      CardView var7,
      CardView var8,
      CardView var9,
      FrameLayout var10,
      ImageView var11,
      ImageView var12,
      TextView var13
   ) {
      this.rootView = var1;
      this.banner = var2;
      this.cvApp = var3;
      this.cvBackOld = var4;
      this.cvDownload = var5;
      this.cvLike = var6;
      this.cvLiwu = var7;
      this.cvNotif = var8;
      this.cvSettings = var9;
      this.frameLayout = var10;
      this.ivRedPoint = var11;
      this.ivRedPoint2 = var12;
      this.tvSearch = var13;
   }

   public static native FragmentHomeBinding bind(View var0);

   public static native FragmentHomeBinding inflate(LayoutInflater var0);

   public static native FragmentHomeBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2);

   public native ConstraintLayout getRoot();
}
